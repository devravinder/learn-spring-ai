# MCP Servers ( Model Context Protocol )

1. What is MCP
   - a open-source standard protocol using which AI applications can communicate with external system
      - it is like REST for AI apps
   
   - the external systems can be 
     -  data sources (e.g. local files, databases)
     -  tools (e.g. search engines, calculators) 
     - workflows (e.g. specialized prompts)
     
   - AI apps get key information using MCP and perform tasks.
   - eg: Claude Code generates files
   
2. What is MCP Server
   - is an app, that implements MCP protocol, so that other apps can communicate with it
   - it performs certain tasks & gives results
   - these act as bridges, letting AI agents interact with external systems securely and efficiently
      - MCP server exposes tools (i.e tool calling)
   - using natural language we can perform specific tasks
      - eg: using postgresql mcp server we can fetch data with natural languages
   - Note:- MCP server may not use other AI tools, but it exposes tools...that AI clients can communicate

3. How to use MCP servers
   - all open source MCP server list [Ref](https://github.com/modelcontextprotocol/servers)
   - using MCP client
      - eg: Claude Desktop, Cursor, Cline (VSC extension), modelcontextprotocol-inspector

4. How to create Own MCP server
   - we can create MCP servers in different ways
     - stdio ( standard io)
     - SSE webflux ( Server Sent Event )
     - SSE webmvc

5. How to create Own MCP client
   - we can create client for
     - stdio
     - sse webflux & webmvc
   

## Note:-
  - MCP server may not depend on LLMs, MCP servers depends on LLMs
     - to understand the user question & to give response in user expected format

  - MCP server can be
     - AI app
     - continuously running app (SSE webflux)
     - or an instant executable program
   