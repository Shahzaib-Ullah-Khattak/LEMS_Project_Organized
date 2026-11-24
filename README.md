# Laboratory Equipment Management System (LEMS)

A Java + MySQL console application for managing students, laboratory equipment, borrowing requests, penalties, and activity history.

## Project layout

- `src/` — each Java class is stored in its own `.java` file.
- `database/lems_db_schema.sql` — database schema matching the SQL queries used by the Java source.
- `database/sample_data.sql` — optional demonstration records for a fresh database.
- `lib/` — place the MySQL Connector/J `.jar` here.
- `RUN.bat` — Windows compile-and-run helper.
- `RUN_WITH_POWERSHELL.txt` — equivalent PowerShell commands.

## Requirements

1. JDK installed (includes `javac` and `java`).
2. MySQL Server and MySQL Workbench (or another MySQL client).
3. MySQL Connector/J. Copy the connector `.jar` into `lib/` and rename it to `mysql-connector-j.jar`.

## Database setup

1. Open MySQL Workbench and open `database/lems_db_schema.sql`.
2. Execute the script. It creates `lems_db` and the six tables expected by this Java version.
3. If you need demonstration records on a fresh database, execute `database/sample_data.sql` after the schema.
4. If you already have your working `lems_db` populated, do not run the optional sample data again unless you want those demo records. The sample script uses `INSERT IGNORE` for the main ID-based tables, but optional auto-ID records are guarded by simple checks.

**Important:** The older `Laboratory_Equipment_Management_Database.sql` file in the project history describes a different schema (`users`, `labs`, `borrowing_requests`, etc.). It does not match this Java program and is intentionally not included as the setup script.

## Configure MySQL login

Open `src/DatabaseConnection.java` and confirm these values match your local MySQL setup:

- Database: `lems_db`
- Username: `root`
- Password: currently set to `12345` in the source you supplied

Change the password in `DatabaseConnection.java` if your MySQL root password is different. Avoid sharing a real password in a public submission.

## Run on Windows

1. Put the MySQL Connector/J `.jar` in `lib/` and name it `mysql-connector-j.jar`.
2. Double-click `RUN.bat`, or run it from the project folder.
3. The script compiles every `.java` file in `src/` and starts `MainLEMS`.

## Run from PowerShell

From the project root folder:

```powershell
$jar = "lib\mysql-connector-j.jar"
javac -cp ".;$jar" src\*.java
java -cp ".;src;$jar" MainLEMS
```

## Notes

- `MainLEMS` is the entry point.
- The source files are split into separate classes without intentionally changing their logic.
- Database records are loaded into the in-memory data structures when the application starts. Restart the application after making direct database changes in Workbench.
- The MySQL connector JAR is not bundled; add the connector file you already downloaded to `lib/`.
