# Football League Application

## Overview
This is a Spring Boot application that manages a football league with teams, players, and their statistics. The application provides REST endpoints to retrieve top players based on goals, assists, tackles, and overall performance.

## Features
- List of all teams and players.
- Retrieve top goal scorers.
- Retrieve top assist providers.
- Retrieve top defenders (by tackles).
- Retrieve top overall players (goals + assists + tackles).

## Technologies Used
- Java 21
- Spring Boot 3.5.7
- Maven
- MySQL
- JDBC

## Database Setup
1. Make sure you have MySQL running (default port 3306).
2. Open `phpMyAdmin` or MySQL CLI.
3. Run the SQL script located at `db/football_league.sql` to create the database, tables, and insert sample data.
4. Update `src/main/resources/application.properties` with your MySQL username and password if needed.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/football_league_db
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver