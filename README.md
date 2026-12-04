


## Group Members

| CMS ID  | Name |
|---|---|
| 023-25-0182 | Shahzaib Ullah Khattak |
| 023-25-0168 | Muhammad Safdar |
|023-25-01--  |Faryal Channa |

---


# 🧪 Laboratory Equipment Management System (LEMS)

A Java Swing-based desktop application designed to manage laboratory equipment, inventory, borrowing requests, returns, maintenance, and user activities efficiently.

Developed as an academic semester project at **Sukkur IBA University, Pakistan**.

---

## 📌 Project Overview

The Laboratory Equipment Management System (LEMS) digitizes laboratory operations by replacing manual equipment records and borrowing procedures with a centralized management system.

The system supports three user roles:

- **Admin** – Manages users, laboratories, equipment, and reports.
- **Lab Assistant** – Manages inventory, borrowing requests, equipment issuance, returns, and maintenance.
- **Student** – Browses equipment, submits borrowing requests, tracks issued equipment, and views penalties.

## ✨ Features

### 🔐 Authentication & Security
- Secure login and student registration.
- Email OTP verification.
- Role-based access control.
- PBKDF2 password hashing.
- Account status management.

### 👨‍💼 Admin Dashboard
- User management (Admin, Lab Assistant, Student).
- Laboratory management.
- Equipment management.
- Laboratory assignments.
- Dashboard statistics.
- Reports with date-range filtering.
- Account activation and deactivation.

### 🧑‍🔬 Lab Assistant Dashboard
- Manage assigned laboratories.
- View equipment inventory.
- Review student borrowing requests.
- Approve or reject requests.
- Issue equipment to students.
- Process equipment returns.
- Report and manage maintenance requests.

### 🎓 Student Dashboard
- Browse available equipment.
- Submit borrowing requests.
- Select borrowing quantity and priority.
- Track request status.
- View issued equipment.
- View return history.
- View outstanding penalties.
- Receive notifications.
- Update profile information and profile photo.

### 📦 Equipment Management
Equipment conditions:
- New
- Excellent
- Good
- Fair
- Damaged
- Under Maintenance

### 💰 Automatic Penalty Management
- Standard borrowing period: 10 days.
- Automatic late-return penalty calculation.
- Late fee: PKR 50 per day.
- Track unpaid, paid, and waived penalties.

### 🛠️ Maintenance Management
- Report damaged equipment.
- Track maintenance requests.
- Update maintenance status.
- Monitor equipment under maintenance.

---

## 🧰 Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java Swing | Desktop GUI |
| MySQL 8.4 | Database |
| Railway | Cloud database hosting |
| JDBC | Database connectivity |
| Maven | Project and dependency management |
| MySQL Connector/J 9.6.0 | Database driver |
| Jakarta Mail | Email OTP verification |
| PBKDF2 | Password security |
| JDK 17+ | Java development |
| jpackage | Windows application packaging |

---

## 🏗️ System Architecture

```text
       LEMS Desktop Application
                  |
          Java Swing UI
                  |
             Service Layer
                  |
               DAO Layer
                  |
              JDBC Layer
                  |
             MySQL Database
                  |
                Railway
```

---

## 👥 User Roles

| Role | Responsibilities |
|---|---|
| ADMIN | User, laboratory, equipment, and system management |
| LAB_ASSISTANT | Inventory, borrowing, issuing, returns, and maintenance |
| STUDENT | Equipment browsing, borrowing requests, and personal records |

---

## 📋 Main Business Rules

- Students can register through the self-registration process.
- Email OTP verification is required during registration.
- Borrowing requests require approval.
- The standard borrowing period is 10 days.
- A penalty of PKR 50 is charged per overdue day.
- Damaged and under-maintenance equipment is not added back to available inventory.
- The last active administrator cannot be deactivated.
- Users can only access features permitted by their roles.

---

## 🗄️ Database

LEMS uses MySQL 8.4 as its relational database management system.

The database manages:

- User accounts and authentication.
- Laboratories.
- Equipment and inventory.
- Laboratory assignments.
- Borrowing requests.
- Issued equipment and returns.
- Maintenance records.
- Student penalties.
- Notifications.
- System settings.

The application supports a Railway-hosted MySQL database for centralized data access.

---

## 📁 Project Structure

```text
LEMS/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── lems/
│                   ├── config/
│                   ├── dao/
│                   ├── model/
│                   ├── service/
│                   ├── ui/
│                   ├── util/
│                   └── LEMSApplication.java
│
├── config/
├── installer/
├── pom.xml
├── LEMS_Railway_Database_Final.sql
└── README.md
```

---

## ⚙️ Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/Shahzaib-Ullah-Khattak/Semester-3-Project.git
```

### 2. Configure the Database

Create a MySQL database and import:

```text
LEMS_Railway_Database_Final.sql
```

Configure your database credentials in:

```text
config/db.properties
```

Example:

```properties
db.url=jdbc:mysql://HOST:PORT/DATABASE
db.username=YOUR_USERNAME
db.password=YOUR_PASSWORD
```

### 3. Configure Email

Configure SMTP credentials in:

```text
config/email.properties
```

### 4. Build the Project

Make sure Java and Maven are installed.

```bash
mvn clean package
```

### 5. Run the Application

Main class:

```text
com.lems.LEMSApplication
```

---

## 🖥️ Windows Installer

The application can be packaged as a Windows desktop application using Java `jpackage`.

Installer features:

- Windows installation wizard.
- Desktop shortcut.
- Application launcher.
- Bundled Java runtime.
- Per-user installation support.

**Note:** The target computer must have access to a correctly configured MySQL database and email service. Database configuration must also be provided securely.

---

## 🔒 Security

- PBKDF2-based password hashing.
- Salt-based password protection.
- Email OTP verification.
- Role-based authorization.
- External database configuration.
- Protected administrative operations.

---

## 🎯 Project Objectives

1. Digitize laboratory equipment management.
2. Reduce manual record-keeping.
3. Improve equipment tracking and accountability.
4. Automate borrowing and return management.
5. Implement automatic late-return penalties.
6. Improve maintenance tracking.
7. Provide secure role-based access.

---

## 🚀 Future Enhancements

- QR code-based equipment identification.
- Advanced analytics and reporting.
- Equipment usage history.
- Enhanced notification system.
- Inventory forecasting.

---

## 👨‍💻 Project Information

| Detail | Information |
|---|---|
| Project Name | Laboratory Equipment Management System (LEMS) |
| Institution | Sukkur IBA University |
| Department | Computer Science |
| Project Type | Academic Semester Project |
| Language | Java |
| Database | MySQL |
| Platform | Windows Desktop |

---

### 5. Run the Application

```
https://1drv.ms/v/c/AAE0FCADCFD87B0C/IQAloqPRWEgpQKqXPkyvfZQYAbadxp2vHXbthB-DnCxJFBM?e=8eQO4b
```

---

## 📄 License

This project was developed for academic and educational purposes.

---

⭐ If you find this project interesting, consider giving the repository a star!
