# MCP client

## Postgres Sql MCP
1. install Cursor
2. settings > MCP > add MCP
3. then add postgres sql mcp server
   ```js
     {
        "mcpServers": {
        "postgres": {
        "disabled": false,
        "timeout": 60,
        "type": "stdio",
        "command": "npx",
        "args": [
                  "-y",
                  "@modelcontextprotocol/server-postgres",
                   "postgresql://postgres:postgres@localhost:5432"
                 ]
            }
       }
     }
   ```
   
4. now we can ask
   - like 
     - `Run a query to select all rows from users;`
     - `is there any persone with name Ravinder Reddy in users table`
     - `is there any post about linux in local postges db`
   - then the MCP client uses postgres MCP server to fetch records
      - we need to allow if popup comes
   - Note:- Postgres should be in running state
        - run a docker container form ./postgres folder

## Playwright
1. add this to cursor MCP
   ```js
       "playwright": {
      "command": "npx",
      "args": [
        "@playwright/mcp@latest",
        "--output-dir",
        "/home/ravinder/Drive/work-spaces/_temp"
      ]
    }
    ```
2. ask take a screenshot of `https://paravartech.com/`