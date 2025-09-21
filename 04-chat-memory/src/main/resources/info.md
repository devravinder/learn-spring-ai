# Chat Memory
- LLMs are stateless
- chat memory is making llm to remember chat history(context)
    - for that we'll send the previous responses under the hood
       - we use `MessageChatMemoryAdvisor`
       - default chat memory is `20` in MessageChatMemoryAdvisor(ChatMemory -> MessageWindowChatMemory)


## Chat Memory
 - in memory repository
 - jdbc memory repository

## Note:-
  - per session, we are using separate chat history(memory)
     - to differentiate, we are passing(setting) cookie as conversationId