# Proxy Re-Encryption Based Secure IoT-Cloud Data Sharing System

## 1. Project Overview

The **Proxy Re-Encryption Based Secure IoT-Cloud Data Sharing System** is a Java-based web application designed to enable secure, privacy-preserving data sharing between IoT Data Owners and Data Users through an untrusted or semi-trusted Cloud Service Provider (CSP).

In traditional cloud data sharing, sharing encrypted files either requires the Data Owner to share their private key (creating a major security risk) or download, decrypt, and re-encrypt the data for every recipient. **Proxy Re-Encryption (PRE)** solves this problem:
- The Data Owner encrypts sensitive data before uploading it to the cloud.
- When a Data User requests access, a **Trusted Authority** generates a specialized **re-encryption key** based on the Data Owner's and Data User's credentials.
- The Cloud Service Provider / Proxy uses this re-encryption key to transform the ciphertext so that it can be decrypted by the authorized Data User—**without ever decrypting the underlying data or exposing the Data Owner's private key**.

---

## 2. Key Features

- **Data Owner Registration & Login:** Secure onboarding and authentication for IoT data owners managing and sharing files.
- **Data User Registration & Login:** Dedicated registration and login portal for authorized users requesting access to shared cloud data.
- **Trusted Authority & Proxy Re-Encryption Key Management:** Centralized authority that verifies access requests and generates/manages proxy re-encryption keys without compromising private keys.
- **Cloud Service Provider Verification:** Verification workflow for the Cloud Service Provider (CSP) to validate storage and access operations.
- **File Splitting:** Splits uploaded files into smaller chunks prior to encryption and cloud storage to enhance security and manageability.
- **TDES Encryption:** Applies Triple Data Encryption Standard (TDES) encryption to protect file contents before cloud transmission.
- **Secure Upload & Download:** Transfers encrypted file chunks securely to and from remote/FTP cloud storage using Apache Commons Net.
- **Decryption:** Enables authorized Data Users to reconstruct and decrypt downloaded files using their authorized decryption keys.

---

## 3. Technology Stack

| Layer / Component | Technology |
| :--- | :--- |
| **Backend Language** | Java (JDK 8) |
| **Web Framework** | JSP (JavaServer Pages) & Servlets |
| **Application Server** | Apache Tomcat 8.5 |
| **Database** | MySQL 5.5 |
| **Frontend** | HTML, CSS, JavaScript |
| **Networking / File Transfer** | Apache Commons Net (FTP) |

---

## 4. Project Structure

```text
Proxy-Re-Encryption-Project/
├── Action/                    # Java Servlets & action classes handling business logic, encryption, splitting, and requests
├── DBconnection/              # Database connection utilities configured via environment variables
├── Networks/                  # FTP & network communication modules for secure cloud file upload/download
├── web/                       # Web application root (JSP pages, HTML, CSS, JS, images, and libraries)
│   └── WEB-INF/
│       └── web.xml            # Servlet mappings and deployment descriptor
└── README.md                  # Project documentation
```

---

## 5. Local Setup & Installation on Windows

### Prerequisites

Ensure the following software and libraries are installed on your Windows machine:
- **JDK 8** (Java Development Kit 8)
- **MySQL 5.5**
- **Apache Tomcat 8.5**
- **Required JARs** placed inside `web/WEB-INF/lib/`:
  - `mysql-connector-java-5.1.x.jar`
  - `commons-net-*.jar`
  - `cos.jar`
  - `mail.jar`
  - `activation.jar`

### Database Setup

1. Open the MySQL Command Line Client or MySQL Workbench and log in with your MySQL user account.
2. Create the `prea` database:
   ```sql
   CREATE DATABASE prea;
   USE prea;
   ```
3. Import the project's `.sql` schema/dump file into the `prea` database from Command Prompt:
   ```cmd
   mysql -u <your-mysql-username> -p prea < path\to\your\database_file.sql
   ```
   *(Enter your MySQL password when prompted.)*

### Environment Variables Setup

Configure the following environment variables in Windows (**System Properties → Environment Variables**) or via Command Prompt before starting Tomcat so the application can connect to MySQL and FTP storage securely without hardcoded credentials:

| Variable | Description | Example / Placeholder |
| :--- | :--- | :--- |
| `DB_USER` | MySQL database username | `<your-db-username>` |
| `DB_PASSWORD` | MySQL database password | `<your-db-password>` |
| `FTP_HOST` | FTP server hostname or IP address | `<your-ftp-host>` |
| `FTP_USER` | FTP account username | `<your-ftp-username>` |
| `FTP_PASSWORD` | FTP account password | `<your-ftp-password>` |

Example using Windows Command Prompt (`setx`):
```cmd
setx DB_USER "<your-db-username>"
setx DB_PASSWORD "<your-db-password>"
setx FTP_HOST "<your-ftp-host>"
setx FTP_USER "<your-ftp-username>"
setx FTP_PASSWORD "<your-ftp-password>"
```
*(Restart your terminal/IDE and Tomcat service after setting environment variables.)*

### Deploying on Apache Tomcat 8.5

1. Compile the Java source files (`Action/`, `DBconnection/`, `Networks/`) into `web/WEB-INF/classes/` (or export the project as a WAR / exploded web app from your IDE such as NetBeans or Eclipse).
2. Ensure all required JAR files are present in `web/WEB-INF/lib/`.
3. Copy the `web/` contents into `<TOMCAT_HOME>\webapps\Proxy-Re-Encryption-Project\`.
4. Start Apache Tomcat 8.5 by running:
   ```cmd
   <TOMCAT_HOME>\bin\startup.bat
   ```
5. Open a web browser and navigate to:
   ```text
   http://localhost:8080/Proxy-Re-Encryption-Project/
   ```

---

## 6. Application Screenshots

*Screenshots of the live application modules will be added here:*

- **Home Page**  
 <img width="1348" height="627" alt="Screenshot 2026-12-17 112937" src="https://github.com/user-attachments/assets/2b7a02b2-d3f5-4cda-be5a-667d535f7bbd" />

- **Data Owner Upload & Encryption**  
  `[Placeholder: Add screenshot of Data Owner file upload, splitting, and TDES encryption]`

- **Proxy Re-Encryption Approval**  
  `[Placeholder: Add screenshot of Trusted Authority / Proxy Re-Encryption key generation and approval]`

- **Data User Download & Decryption**  
  `[Placeholder: Add screenshot of Data User file download and decryption]`

---

## 7. Author

- **Pradhap.P**  
  B.E. Computer Science and Engineering
