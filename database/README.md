# POS Licensing System Database Configuration

This document provides instructions for using the TiDB Cloud database with the Easy POS Licensing System.

## Database Configuration

The application is now configured to use TiDB Cloud database with the following connection details:

- **Host:** gateway01.ap-southeast-1.prod.aws.tidbcloud.com
- **Port:** 4000
- **Database:** swayam_admin
- **SSL:** Required (VERIFY_IDENTITY mode)

## Prerequisites

1. **Internet Connection** (required to access cloud database)
2. **Java MySQL Connector** (mysql-connector-java.jar)
3. **TiDB Cloud Account Access** (credentials provided)

## Database Setup Instructions

### Step 1: Install MySQL Server

1. Download and install MySQL Server from [https://dev.mysql.com/downloads/](https://dev.mysql.com/downloads/)
2. During installation, set a root password (or leave empty for development)
3. Start MySQL service

### Step 2: Initialize Database

You have two options to initialize the database:

#### Option A: Using MySQL Command Line

```bash
mysql -u root -p < database/init_database.sql
```

#### Option B: Using MySQL Workbench

1. Open MySQL Workbench
2. Connect to your local MySQL server
3. Open the file `database/init_database.sql`
4. Execute the script

### Step 3: Verify Database Creation

Run the following commands to verify:

```sql
SHOW DATABASES;
USE pos_license;
SHOW TABLES;
```

You should see these tables:

- `customers`
- `customers1`
- `call_logs`
- `license_types`
- `system_settings`

## Database Schema

### Tables Description

#### 1. call_logs (License Keys)

- `sno`: Auto-increment primary key
- `date`: Date when key was generated
- `time`: Time when key was generated
- `key1`: The license key (unique)
- `key_type`: Type of license (Basic, Professional, Enterprise, Trial)
- `validity`: Validity period in days
- `status`: Available or Activated
- `cid`: Customer ID (foreign key)
- `adate`: Activation date
- `log`: License status (Active/InActive)

#### 2. customers (Customer Information)

- `cid`: Customer ID (primary key)
- `bname`: Business name
- `mobile`: Contact number
- `category`: Business category
- `address`: Customer address
- `email`: Customer email

#### 3. customers1 (Trial Customers)

- `sno`: Auto-increment primary key
- `dat`: Date of trial request
- `category`: Business category
- `bname`: Business name
- `mobile`: Contact number
- `email`: Customer email
- `remarks`: Additional notes

#### 4. license_types (License Configuration)

- `id`: Auto-increment primary key
- `type_name`: License type name
- `description`: License description
- `default_validity`: Default validity in days
- `price`: License price
- `is_active`: Whether type is active

#### 5. system_settings (Application Settings)

- `setting_key`: Setting name
- `setting_value`: Setting value
- `description`: Setting description

## Configuration

### Database Connection Settings

Edit the file `database/db_config.properties` to match your local MySQL setup:

```properties
db.host=localhost
db.port=3306
db.name=pos_license
db.url=jdbc:mysql://localhost:3306/pos_license?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
db.username=root
db.password=your_mysql_password
```

### Java Application Integration

To use the local database in your Java application, replace the existing connection code with:

```java
// Replace the existing get_connection() method with:
void get_connection() {
    try {
        c = DatabaseUtil.getConnection();
    } catch (SQLException | ClassNotFoundException e) {
        System.out.println("Database connection error: " + e.toString());
    }
}
```

## Sample Data

The initialization script includes sample data:

- 4 license types (Basic, Professional, Enterprise, Trial)
- 3 sample customers
- 3 trial customer records
- 5 sample license keys
- System configuration settings

## Backup and Restore

### Creating Backup

```bash
mysqldump -u root -p pos_license > backup_pos_license.sql
```

### Restoring Backup

```bash
mysql -u root -p pos_license < backup_pos_license.sql
```

## Troubleshooting

### Common Issues

1. **Connection Refused**
   - Check if MySQL service is running
   - Verify host, port, username, and password

2. **Access Denied**
   - Check MySQL user privileges
   - Ensure user has access to pos_license database

3. **Table Doesn't Exist**
   - Run the init_database.sql script
   - Check if database was created successfully

4. **Driver Not Found**
   - Add mysql-connector-java.jar to classpath
   - Update driver class name if using newer connector

### Testing Connection

Use the DatabaseUtil.testConnection() method to verify connectivity:

```java
if (DatabaseUtil.testConnection()) {
    System.out.println("Database connection successful!");
} else {
    System.out.println("Database connection failed!");
}
```

## Security Notes

- Change default passwords in production
- Use proper user privileges (don't use root for application)
- Enable SSL for production databases
- Regular backup schedule recommended

## Support

For issues related to database setup, check:

1. MySQL error logs
2. Application console output
3. Database connection parameters
4. Network connectivity

---

**Easy POS Licensing System**  
_Developed by Selrom Software_
