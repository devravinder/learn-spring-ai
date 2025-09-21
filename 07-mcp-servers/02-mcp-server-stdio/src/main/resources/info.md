# MCP Server STDIO

Note:-
  - disable logs

## How to use

### With Cursor
1. generate jar(bootJar) using intellij gradle task (in right sidebar)

2. add the mcp configuration cursor
   ```js
      "paravarTech": {
      "command": "/home/ravinder/.sdkman/candidates/java/23.0.1-tem/bin/java",
      "args": [
        "-jar",
        "/home/ravinder/Drive/work-spaces/java/intellij-projects/learn-spring-ai/07-mcp-servers/02-mcp-server-stdio/build/libs/02-mcp-server-stdio-1.0.jar"
        
      ]
    }
    ```
   Note:-
      - change java path & jar path  if needed
      - command we can give only `java` if compatible java version is available
3. then ask questions like
   - how many videos are available in siva labs
   - what are the videos on microservices in siva labs

### with modelcontextprotocol/inspector
  - [Ref](https://github.com/modelcontextprotocol/inspector)
1. launch inspector
   ```shell
    npx @modelcontextprotocol/inspector@latest
   ```

2. open in browser by clicking on link given in cmd
3. then add MCP details
    ```
    Transport Type: STDIO
    Command: /home/ravinder/.sdkman/candidates/java/23.0.1-tem/bin/java
    Arguments: -jar /home/ravinder/Drive/work-spaces/java/intellij-projects/learn-spring-ai/07-mcp-servers/02-mcp-server-stdio/build/libs/02-mcp-server-stdio-1.0.jar
    ```
   Note:- command we can give only `java` if compatible java version is available
4. then click on connect
5. from the top menu > Tools > List Tools > `invoke tools`
