# MCP Client STDIO
  - a MCP client for STDIO server
     - server should be give response standard format
### How to use
1. add all the mcp server configurations in `mcp-servers.json`
   - add our mcp server
   
2. then start the application
3. [visit UI](http://localhost:8080) 
4. ask questions
   - eg: 
     - `what are the videos on microservices in siva labs`
     - `Give me the list of videos on Spring from SivaLabs?`
     - `Show all the videos from Sivalabs`

## How it is working
1. the `ToolCallbackProvider` fetches all the available tools from MCP servers using the mcp config
2. the tools are injected to the `chatClient`
3. so, when we ask a query...the LLM uses the tool description to call the tool from the MCP server
    - then converts the MCP server response as end response
    - see `ToolCallbackProvider`
  
