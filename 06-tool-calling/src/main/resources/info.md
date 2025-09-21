# Tool Calling
- providing dynamic data / 3rd party data by tools  or making llm to perform some actions
   - these tools are actually methods 
   - so the LLM uses these data to answer queries or performs some action
- extending the capabilities of LLM
- the LLM uses the tool description to figure out if the tool can be used for a certain task
- the LLM uses the tool method results as the art prompt(context), then gives result


# Note:-
 - the LLM model should support `Tools` feature
 - to make the result more precise we'll pass some default system message
 - we can use tools to generate files or call other apis