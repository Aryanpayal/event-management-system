# Event Management System
JavaFX desktop application for event planning, service selection and booking administration. Independent educational implementation inspired by [HxnDev/Event-Management-System](https://github.com/HxnDev/Event-Management-System). Sample prices are illustrative INR package prices, not live quotes.

## Run locally (Windows)
1. Install JDK 17 or newer, Maven, MySQL 8 and optionally IntelliJ IDEA.
2. Open MySQL Workbench and execute `database/setup.sql`.
3. Open PowerShell in this project folder and set your local credentials:
```powershell
$env:EMS_DB_USER="root"
$env:EMS_DB_PASSWORD="your-local-password"
mvn clean javafx:run
```
Alternatively import `pom.xml` in IntelliJ and run the Maven `javafx:run` goal with the same environment variables. Maven downloads JavaFX and the JDBC driver automatically.
4. Register a customer account and sign in. Choose date and service packages, then submit a booking.
5. To create an admin, register a separate account first and execute the following in Workbench, substituting its email:
```sql
USE event_management;
UPDATE users SET role='ADMIN' WHERE email='admin@example.com';
```
Sign in again to see the admin dashboard. Never commit real credentials.

## Features and limitations
Customer registration, salted PBKDF2 password hashing, event booking, four service categories, price calculation, booking history and status administration. No payment, availability checking, email or mobile/web interface. Local database access is intended for academic demonstration; production deployment needs a server-side authorization boundary.

## Structure
- `src/main/java/ems/`: Java application and database helper
- `src/main/resources/`: UI stylesheet
- `database/setup.sql`: schema and sample services
- `docs/`: architecture and manual test plan

## GitHub
Extract the ZIP, create an empty repository and upload the contents of this folder, not the ZIP itself. Keep the reference attribution. GitHub Pages cannot run JavaFX desktop software.
