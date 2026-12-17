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

<img width="1348" height="628" alt="Screenshot 2026-12-17 113002" src="https://github.com/user-attachments/assets/80266c79-f054-415d-a607-6d48945420d8" />

<img width="1349" height="627" alt="Screenshot 2026-12-17 115637" src="https://github.com/user-attachments/assets/89088899-4b0a-477f-829c-22ff3992cf6d" />

<img width="1346" height="632" alt="Screenshot 2026-12-17 115621" src="https://github.com/user-attachments/assets/61a23a1c-2d5e-49b1-a490-0b3b4816559b" />

- **Proxy Re-Encryption Approval**  

<img width="1346" height="632" alt="Screenshot 2026-12-17 115621" src="https://github.com/user-attachments/assets/eada2d74-f9ff-411e-b0c8-97a41abc87dc" />

- **Data User Download & Decryption** 

<img width="1346" height="625" alt="Screenshot 2026-12-17 120014" src="https://github.com/user-attachments/assets/227c5af8-79eb-4c86-b3d7-fd5e75773be5" />

<img width="1349" height="634" alt="Screenshot 2026-12-17 120042" src="https://github.com/user-attachments/assets/6719deee-10d5-4221-b0b8-d4778414e1eb" />

<img width="1352" height="628" alt="Screenshot 2026-12-17 120107" src="https://github.com/user-attachments/assets/9d468631-3c28-47a9-acd7-01557b9ffb51" />

- **Trusted Authority** 

<img width="1349" height="630" alt="Screenshot 2026-12-17 113045" src="https://github.com/user-attachments/assets/34a37f95-ea62-402b-abbb-4d9740070194" />

<img width="1343" height="623" alt="image" src="https://github.com/user-attachments/assets/f1c42453-910a-4496-83a5-1345c6f772d7" />

- **Proxy Server**

<img width="1347" height="625" alt="Screenshot 2026-12-17 113108" src="https://github.com/user-attachments/assets/b0eb8bae-a8b1-4534-b499-08b8b19b6231" />

<img width="1350" height="633" alt="Screenshot 2026-12-17 121202" src="https://github.com/user-attachments/assets/5c895127-fb66-4de2-b818-b79b0de9e05a" />

<img width="1346" height="628" alt="Screenshot 2026-12-17 121217" src="https://github.com/user-attachments/assets/969344e1-0e51-49ed-afc5-42c3040ac455" />

- **Cloud Service Provider**

<img width="1350" height="626" alt="Screenshot 2026-12-17 113133" src="https://github.com/user-attachments/assets/3abc71c9-119c-4334-9d63-418829e5a883" />

<img width="1347" height="634" alt="Screenshot 2026-12-17 113242" src="https://github.com/user-attachments/assets/a44769fd-3bcc-4cc7-b99e-dbc8752a813f" />

<img width="1347" height="632" alt="Screenshot 2026-12-17 113259" src="https://github.com/user-attachments/assets/16545ac4-5ebb-443f-92b7-1001192f8e04" />


---

## 7. Author

- **Pradhap.P**  
  B.E. Computer Science and Engineering
