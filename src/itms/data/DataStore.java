package itms.data;

import itms.entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * In-memory store for all sample records. Controllers read and write through here.
 * (No database: the brief says in-memory or CSV is enough.)
 */
public class DataStore {
    private final List<User> users = new ArrayList<>();
    private final List<Company> companies = new ArrayList<>();
    private final List<Opportunity> opportunities = new ArrayList<>();
    private final List<Application> applications = new ArrayList<>();
    private final List<Placement> placements = new ArrayList<>();

    private int nextApplicationNo = 1;
    private int nextPlacementNo = 1;
    private int nextReportNo = 1;

    // ---- users ----
    public void addUser(User u) { users.add(u); }
    public List<User> getUsers() { return users; }

    public <T extends User> List<T> getUsersOfType(Class<T> type) {
        return users.stream().filter(type::isInstance).map(type::cast).collect(Collectors.toList());
    }

    public User findUser(String id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }

    // ---- companies ----
    public void addCompany(Company c) { companies.add(c); }
    public List<Company> getCompanies() { return companies; }

    public Company findCompany(String id) {
        return companies.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    // ---- opportunities ----
    public void addOpportunity(Opportunity o) { opportunities.add(o); }
    public List<Opportunity> getOpportunities() { return opportunities; }

    public Opportunity findOpportunity(String id) {
        return opportunities.stream().filter(o -> o.getId().equals(id)).findFirst().orElse(null);
    }

    // ---- applications ----
    public void addApplication(Application a) { applications.add(a); }
    public List<Application> getApplications() { return applications; }

    // ---- placements ----
    public void addPlacement(Placement p) { placements.add(p); }
    public List<Placement> getPlacements() { return placements; }

    // ---- id generators ----
    public String nextApplicationId() { return String.format("APP%03d", nextApplicationNo++); }
    public String nextPlacementId() { return String.format("PL%03d", nextPlacementNo++); }
    public String nextReportId() { return String.format("WR%03d", nextReportNo++); }
}
