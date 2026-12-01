package itms.data;

import itms.entity.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Loads sample records from the data/ folder into a DataStore.
 * Format: plain comma-separated, first line is a header, no quoted commas.
 * Load order matters: companies first, because users and opportunities refer to them.
 */
public class CsvLoader {
    private final Path dataDir;

    public CsvLoader(Path dataDir) {
        this.dataDir = dataDir;
    }

    public DataStore load() throws IOException {
        DataStore store = new DataStore();
        loadCompanies(store);
        loadUsers(store);
        loadOpportunities(store);
        return store;
    }

    // id,name,address
    private void loadCompanies(DataStore store) throws IOException {
        for (String[] r : rows("companies.csv")) {
            store.addCompany(new Company(r[0], r[1], r[2]));
        }
    }

    // role,id,name,extra   (extra = programme for STUDENT, company id for COMPANY_SUPERVISOR)
    private void loadUsers(DataStore store) throws IOException {
        for (String[] r : rows("users.csv")) {
            String role = r[0], id = r[1], name = r[2];
            String extra = r.length > 3 ? r[3] : "";
            switch (role) {
                case "STUDENT" -> store.addUser(new Student(id, name, extra));
                case "ACADEMIC_SUPERVISOR" -> store.addUser(new AcademicSupervisor(id, name));
                case "COMPANY_SUPERVISOR" -> store.addUser(new CompanySupervisor(id, name, store.findCompany(extra)));
                case "COORDINATOR" -> store.addUser(new Coordinator(id, name));
                default -> throw new IOException("Unknown role in users.csv: " + role);
            }
        }
    }

    // id,companyId,position,capacity
    private void loadOpportunities(DataStore store) throws IOException {
        for (String[] r : rows("opportunities.csv")) {
            Company c = store.findCompany(r[1]);
            store.addOpportunity(new Opportunity(r[0], c, r[2], Integer.parseInt(r[3].trim())));
        }
    }

    private List<String[]> rows(String file) throws IOException {
        List<String> lines = Files.readAllLines(dataDir.resolve(file), StandardCharsets.UTF_8);
        return lines.stream()
                .skip(1)                          // header
                .filter(l -> !l.isBlank())
                .map(l -> l.split(",", -1))
                .map(a -> { for (int i = 0; i < a.length; i++) a[i] = a[i].trim(); return a; })
                .toList();
    }
}
