# AI Chat App


## Usage
1.
```bash
 curl -X POST "http://localhost:8080/api/chat" \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Tell me a java joke"}'

```


## Note:-
1. spring openai starter many open ai compatible models
   - openai ( no free api )
   - grok
   - gemini
   - deepseek ( no free api )
   - openrouter ( just routes to another llm )
   - Docker Model Runner ( docker container llm - local )


# Spring AI - 01 - Chat with OpenAI Compatible LLMs

## Prerequisites
* Java 24
* Docker, Docker Compose
* OpenAI compatible LLMs
    * Gemini
    * Groq
    * DeepSeek
    * OpenRouter
    * Docker Model Runner

### Gemini Config
* Go to https://aistudio.google.com/app/apikey and create an API Key
* Set environment variable `GEMINI_API_KEY=YOUR_TOKEN_VALUE_HERE`

### Groq Config
* Go to https://console.groq.com/keys and create an API Key
* Set environment variable `GROQ_API_KEY=YOUR_TOKEN_VALUE_HERE`

### DeepSeek Config
* Go to https://platform.deepseek.com/api_keys and create an API Key
* Set environment variable `DEEPSEEK_API_KEY=YOUR_TOKEN_VALUE_HERE`

### OpenRouter Config
* Go to https://openrouter.ai/settings/keys and create an API Key
* Set environment variable `OPENROUTER_API_KEY=YOUR_TOKEN_VALUE_HERE`
* To view the free models, go to https://openrouter.ai/models and search for "free"

### Docker Model Runner
* Install Docker Desktop and setup Docker Model Runner by following https://docs.docker.com/ai/model-runner/  
  or install docker-model-plugin
1. install
    ```bash
        sudo apt-get update
        sudo apt-get install docker-model-plugin
    ```
    - install docker-model-plugin is plug that run llm models using docker 
       - (only uses volumes & loads to memory on demand)
    
2.  test 
     ```bash
        docker model version
     ```

3. pull model [Ref](https://hub.docker.com/u/ai)
    - `docker model pull ai/gemma3`
    - `docker model pull ai/smollm2`
      - see size before downloading
      
    - Note:-
      - if pull is failing due to memory limit.
      - increase memory to 6GB & swap memory 2GB
         - using docker desktop
4. run a model
    - `docker model run ai/gemma3`
    - `docker model run ai/smollm2`
5. useful commands
    - `https://docs.docker.com/reference/cli/docker/model/list/`     

6. (Accessing with REST)[https://docs.docker.com/ai/model-runner/api-reference/]
   - to access with REST api, it should be in running state

### Note:-
1. docker desktop won't support Ai, until logged in linux with `pass`
   - [Ref](https://docs.docker.com/desktop/setup/sign-in/#credentials-management-for-linux-users)
   - to sign in 
      - generate gpg key `gpg --generate-key`
      - get the GPG ID ( give Name, email & passphrase )
         -  copy GPG ID: Look for the pub line that contains your GPG ID,
      - initialize the pass with GPG ID
        ```bash
             pass init <GPG_ID>
         ``` 
      - then login from docker desktop 
            

               