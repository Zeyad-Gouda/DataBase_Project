# Database Project - Phase 2

## Tech stack

- Java 17
- Maven
- Hibernate ORM 6.4 (Jakarta Persistence 3.1)
- PostgreSQL (JDBC driver 42.6)
- Flyway 13.1 (database migrations)

## Prerequisites

- JDK 17 or newer (check with `java -version`)
- Maven 3.9 or newer (check with `mvn -v`), see [Installing Maven](#installing-maven-windows)
- PostgreSQL running on the default port `5432`
- A Java IDE
- Git

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/Zeyad-Gouda/DataBase_Project.git
cd DataBase_Project
```

### 2. Create an empty database

Flyway creates the tables, but not the database itself. In pgAdmin or `psql`, run:

```sql
CREATE DATABASE project_database_phase2;
```

### 3. Set your database password

Open `src/main/resources/META-INF/persistence.xml` and put your own PostgreSQL password in this line:

```xml
<property name="jakarta.persistence.jdbc.password" value="your_password_here"/>
```

The other settings use the defaults below. If your PostgreSQL uses a different port, user or database name, change them in `persistence.xml` and in the Flyway plugin settings in `pom.xml` (`<url>` and `<user>`).

| Setting  | Value                                                      |
| -------- | ---------------------------------------------------------- |
| URL      | `jdbc:postgresql://localhost:5432/project_database_phase2` |
| User     | `postgres`                                                 |
| Password | the one you set above                                      |

**Do not commit your password.** After editing the file, run this once so Git ignores your local changes to it:

```bash
git update-index --skip-worktree src/main/resources/META-INF/persistence.xml
```

### 4. Create the tables with Flyway

Flyway builds the database structure from the SQL files in `src/main/resources/db/migration`. Run this from the project folder, using your own password:

```bash
mvn flyway:migrate "-Dflyway.password=your_password_here"
```

Keep the quotes, because PowerShell otherwise splits the argument at the dot.

The first run downloads Flyway, so it needs an internet connection. When it works you will see `BUILD SUCCESS`, and the database will contain the tables and a `flyway_schema_history` table.

If your database already has tables from an earlier run, Flyway treats them as version 1 and applies only newer migrations. Your data is not touched.

### 5. Run the project

Open `src/main/java/data_base_project_phase2/Main.java` in your IDE and click **Run**.

Or from the terminal:

```bash
mvn clean compile
mvn org.codehaus.mojo:exec-maven-plugin:3.1.0:java -Dexec.mainClass=data_base_project_phase2.Main
```

Run Flyway (step 4) before running the project, and again after every `git pull` that adds a new migration file.

## Changing the database

The database structure is managed by Flyway, not Hibernate. To change it (new table, new column, view, function):

1. Create a new file in `src/main/resources/db/migration` named `V<next number>__<description>.sql`, with two underscores. For example:

   ```
   V3__add_branch_rating.sql
   ```

2. Write the SQL in it (`ALTER TABLE ...`, `CREATE VIEW ...`).
3. Run `mvn flyway:migrate "-Dflyway.password=your_password_here"`.
4. Commit and push the file. Teammates pull and run the same command.

Rules:

- **Never edit a migration file after it has been applied.** Flyway stores a checksum for each one and fails if it changes. Add a new version instead.
- Version numbers must be unique, so pull before you create a new file.
- To see what has been applied: `mvn flyway:info "-Dflyway.password=your_password_here"`

## Adding a new entity

1. Create the class in `src/main/java/data_base_project_phase2/` and annotate it with `@Entity`.
2. Add a line for it in `persistence.xml`, or Hibernate will not know about it:

   ```xml
   <class>data_base_project_phase2.YourEntity</class>
   ```

3. Add a migration file that creates its table (see "Changing the database").
4. Run Flyway, then run the project again.

## Installing Maven (Windows)

1. Download the **Binary zip archive** (3.9.x) from https://maven.apache.org/download.cgi and unzip it, for example to `C:\Tools\apache-maven-3.9.x`.
2. Make sure `JAVA_HOME` is set to your JDK folder (not its `bin` subfolder).
3. Add `C:\Tools\apache-maven-3.9.x\bin` to your `Path` environment variable.
4. Close and reopen VS Code (or your terminal), then check with `mvn -v`.

## Troubleshooting

| Problem | Fix |
| ------- | --- |
| `mvn` is not recognized | Maven is not installed, or its `bin` folder is not in `Path`. Reopen the terminal after changing `Path`. |
| Password authentication failed | The password in your command does not match your PostgreSQL password. |
| `Found non-empty schema(s) ... without schema history table` | `baselineOnMigrate` is missing from the Flyway plugin settings in `pom.xml`. |
| A migration failed halfway | Fix the SQL and the database by hand, then run `mvn flyway:repair "-Dflyway.password=..."` and migrate again. |
| Checksum mismatch | Someone edited a migration that was already applied. Restore the original file and add a new version instead. |

## Notes

- Flyway owns the database structure. `persistence.xml` sets `schema-generation.database.action` to `none`, so Hibernate does not create or change tables. Do not set it back to `update` or `create`.
- The Hibernate password lives in `persistence.xml`, and the Flyway password is typed on the command line, so neither is stored in the repository.
- The `target/` folder is generated by Maven and is not tracked by Git.

- **Do NOT OPEN CSV FILES Using EXCEL , Open it with NotePad if needed**

## Team

> Zeyad Mohamed Mahmoud Gouda
>
> Mina Sami Kerlos AbdelMalak
>
> Mathew Milad Tawfeek Shehata
>
> Veronica Amir Refa'at Gad
>
> Lydia Ekramy Adel Ayoub
>
> Karen Milad Ibrahim Gabreal
>
> Mikhael Youssef Labeeb Youssef
>
> Mohrael Boles Kamal