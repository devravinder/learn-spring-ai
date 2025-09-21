# MCP Client Web Flux SSE
   - a MCP client for webflux-sse server
   - i.e server should emit response in sse event

### How to use
1. first run the mcp webflux server
   
2. then start the application
3. [visit UI](http://localhost:8080) 
4. ask questions
   - eg: 
     - `what are the videos on microservices in siva labs`
     - `Give me the list of videos on Spring from SivaLabs?`
     - `Show all the videos from Sivalabs`

## How it is working
1. the `ToolCallbackProvider` fetches all the available tools from MCP servers that are registered under `sse.connections`
2. the tools are injected to the `chatClient`
3. so, when we ask a query...the LLM uses the tool description to call the tool from the MCP server
    - then converts the MCP server response as end response
    - see `ToolCallbackProvider`
  