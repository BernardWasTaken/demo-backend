# REQUIREMENTS
java version: 21

# SETUP
- Create a local postgresql database
- Create application.properties inside src/main/resources and add the following:
  ```
  spring.datasource.url={your_local_database_connection_url}
  spring.datasource.username={your_local_database_username}
  spring.datasource.password={your_local_database_password}
  spring.datasource.driver-class-name=org.postgresql.Driver
  spring.jpa.hibernate.ddl-auto=update
  jwt.secret={your_secret}
  jwt.expiration={your_expiration}
  ```
- Go inside pom.xml and make sure all dependencies are installed

# RUNNING
After setup to inside main folder and run:
- On mac:
```./mvnw spring-boot:run```
- On windows:
```mvnw.cmd spring-boot:run```
