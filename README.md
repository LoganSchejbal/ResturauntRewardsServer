# Rewards Server
This project is intended to be the middleman between a SQL server and a the clients using the rewards system. It offers encrypted communication using HTTPS and accountability of actions.

## Setup
1. Configure Enviroment Variables
   ```
   - $env:DB_URL = "[sql_url]"
   - $env:DB_USER = "[sql login]"
   - $env:DB_PASSWORD = "[sql password]"
   ```
3. From the `rewardsserver` folder, run ```java Main.java```

## Implemented
 - Communication to SQL server
 - Class CRUD sequences for SQL server

## Needed Implementation
 - HTTPS Communication
 - Accountability Implementation
 - Business Rules
