#!/bin/sh
# Usage:
#   ./build.sh          compile and run the app
#   ./build.sh compile  compile only
#   ./build.sh test     compile and run the functional tests
set -e
cd "$(dirname "$0")"

rm -rf out
mkdir -p out
javac -d out $(find src test -name "*.java")

case "$1" in
  compile) echo "Compiled to out/" ;;
  test)    java -cp out itms.FunctionalTests ;;
  *)       java -cp out itms.Main ;;
esac
