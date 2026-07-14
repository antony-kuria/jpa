# JPA Hibernate Project

A Java enterprise application demonstrating database persistence using **Jakarta Persistence API (JPA)** and **Hibernate ORM** with a **MySQL database**. The project is packaged as a WAR file and supports deployment to a Jakarta Servlet-compatible application server.

## 🚀 Technologies Used

- **Java 21**
- **Maven**
- **Hibernate ORM 7.0.1**
- **Jakarta Persistence API 3.2**
- **MySQL Connector/J 9.4**
- **Jakarta Servlet API 6.1**
- **JUnit 5.13**
- **Google Protocol Buffers**
- **WAR Packaging**

## 📋 Prerequisites

Before running the project, install:

- Java Development Kit (JDK) 21+
- Apache Maven 3.9+
- MySQL Server 8+
- Jakarta EE compatible application server, such as:
  - Apache Tomcat 11+
  - Eclipse GlassFish
  - WildFly

Verify installations:

```bash
java -version
mvn -version
mysql --version
```

## ⚙️ Database Configuration

The project uses MySQL as the persistence database.

Create a database:

```sql
CREATE DATABASE jpa_db;
```

Configure the database connection in:

```
src/main/resources/META-INF/persistence.xml
```

Example:

```xml
<persistence-unit name="jpa-unit">
    <provider>
        org.hibernate.jpa.HibernatePersistenceProvider
    </provider>

    <properties>
        <property name="jakarta.persistence.jdbc.driver"
                  value="com.mysql.cj.jdbc.Driver"/>

        <property name="jakarta.persistence.jdbc.url"
                  value="jdbc:mysql://localhost:3306/jpa_db"/>

        <property name="jakarta.persistence.jdbc.user"
                  value="root"/>

        <property name="jakarta.persistence.jdbc.password"
                  value="password"/>

        <property name="hibernate.dialect"
                  value="org.hibernate.dialect.MySQLDialect"/>

        <property name="hibernate.hbm2ddl.auto"
                  value="update"/>

        <property name="hibernate.show_sql"
                  value="true"/>
    </properties>
</persistence-unit>
```

## 🏗️ Build the Project

Clone the repository:

```bash
git clone <repository-url>
cd jpa
```

Build the WAR file:

```bash
mvn clean package
```

The generated file will be located at:

```
target/jpa-1.0-SNAPSHOT.war
```

## 🚢 Deployment

Deploy the WAR file to your Jakarta-compatible server.

Example for Tomcat:

Copy:

```
target/jpa-1.0-SNAPSHOT.war
```

into:

```
TOMCAT_HOME/webapps/
```

Start Tomcat:

```bash
./bin/startup.sh
```

The application will be available at:

```
http://localhost:8080/jpa-1.0-SNAPSHOT
```

## 🗄️ Hibernate / JPA Features

This project supports:

- Entity mapping using Jakarta Persistence annotations
- Hibernate ORM persistence
- CRUD database operations
- MySQL integration
- Transaction management
- Automatic schema generation

Example entity:

```java
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private String email;
}
```

## 🧪 Running Tests

Execute JUnit tests:

```bash
mvn test
```

## 📦 Maven Dependencies

### Hibernate ORM

Provides the JPA implementation and database ORM functionality.

### Jakarta Persistence API

Provides standard JPA annotations and persistence interfaces.

### MySQL Connector/J

JDBC driver used for MySQL database communication.

### Jakarta Servlet API

Provides servlet support for web deployment.

### JUnit 5

Testing framework for unit and integration tests.

### Protocol Buffers

Provides serialization support using Google's protobuf format.

## 🔧 Development Notes

- The application uses Java 21 language features.
- The project produces a WAR artifact instead of an executable JAR.
- Hibernate manages database persistence through JPA.
- The Servlet API dependency is marked as `provided` because the application server supplies it.
- Database credentials should be externalized for production deployments.

## 📄 License

This project is intended for educational and demonstration purposes.
