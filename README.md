# Property Management System

![Java](https://img.shields.io/badge/Java-11-ED8B00?logo=openjdk&logoColor=white)
![Servlet](https://img.shields.io/badge/Servlet-4.0-007396)
![JSP and JSTL](https://img.shields.io/badge/JSP-JSTL%201.2-007396)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3-C71A36?logo=apachemaven&logoColor=white)
![Originally built](https://img.shields.io/badge/Originally%20built-2021-6A5ACD)
![Module](https://img.shields.io/badge/SLIIT-Y2S1%20OOP-blue)

A Java web application for a property company. Admins register, log in and manage
their own profile, and visitors search properties for sale by type.

> **Originally built in May 2021** as a group project for the Object Oriented
> Programming (OOP) module at SLIIT, Year 2 Semester 1. Cleaned up and moved to
> Maven in December 2026.

This repository combines two of the project's modules, admin accounts and property
search. The rest of the group's work is not included.

![Home page](docs/screenshots/home.png)

## Features

- Admin registration, login and logout
- View, update and delete your own admin profile
- Search properties for sale by type

## Screenshots

| Admin login | Property search |
|---|---|
| ![Admin login page](docs/screenshots/login.png) | ![Property search results](docs/screenshots/search.png) |

| Registration | Admin profile |
|---|---|
| ![Registration form](docs/screenshots/register.png) | ![Admin profile page](docs/screenshots/profile.png) |

The screenshots show the current version with fictional data.

## Tech stack

Java 11, Servlets 4.0, JSP with JSTL, JDBC, MySQL 8, Maven, JUnit 4

## Setup

You need JDK 11 or later, Maven and MySQL 8.

1. Create the database:

   ```
   mysql -u root -p < database/schema.sql
   mysql -u root -p < database/sample_data.sql
   ```

2. Copy `src/main/resources/db.properties.example` to `db.properties` in the same
   folder and enter your MySQL user and password. The `DB_URL`, `DB_USER` and
   `DB_PASSWORD` environment variables override the file.

3. Start the application:

   ```
   mvn jetty:run-war
   ```

4. Open <http://localhost:8080/property-management/>.

To use Tomcat 9 instead, run `mvn package` and deploy `target/property-management.war`.
Tomcat 10 and later will not work, because they replaced `javax.servlet` with
`jakarta.servlet`.

## Project structure

```
database/                 Schema and fictional sample data
docs/architecture.md      Class, request and database diagrams
src/main/java/com/pms/
  admin/                  Admin accounts: servlets, login filter, data access
  property/               Property search
  util/                   Database connection and password hashing
src/main/webapp/          JSP pages, styles and images
src/test/java/            Unit tests
```

See [docs/architecture.md](docs/architecture.md) for the diagrams.

## History

| Date | Milestone |
|---|---|
| May 2021 | Original admin and property search modules written |
| June 2022 | This GitHub repository created |
| December 2026 | Modules merged, secured, tested and documented |

The 2022 upload held only course sample applications. They have been replaced by the
project's own code.

## Changes from the 2021 version

- Merged two Eclipse projects into one Maven project with a single database
- Moved database credentials out of the source code
- Replaced SQL built from strings with prepared statements
- Hashed passwords, which were stored as plain text
- Added sessions, so admins can change only their own account
- Fixed the update form, which filled the password field with the text "null"
- Rebuilt the lost database script from the queries in the code

## Known limitations

- Anyone can register as an admin; there is no approval step
- Forms have no CSRF tokens
- Properties can only be added with SQL
- Rentals, client accounts, and the About and Contact pages are not included
- The layout is designed for desktop screens
- Icons and fonts load from public CDNs

## Credits

The original 2021 system was a SLIIT group project. This repository holds two of its modules, admin accounts and property search, cleaned up and maintained by [Pulasthi Tharaka](https://github.com/PulasthiTharaka).
