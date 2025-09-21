# RAG (Retrieval Augmented Generation)
- Learn: Embedding & Embedding Model, Similarity Search, Vector Store


1. Vector/Embedding
   - data that is mapped to number, which further mapped to a meaning
   - eg:- Man:0.6, Cow:0.5 Road:0.1
      - Man(0.6) & Cow(0.5) are close
      - so, if we search living beings -> that result is Man & Cow

2. Vector Model
   - Software that maps normal data to Vector (produces vector)
   - these convert a text to array of floats 
     - The length of the embedding array is called the vector’s dimensionality. 

3. Vector Store
   - DB to store Vectors 
     - eg: 
        - Apache Cassandra, Azure Vector Search, Chroma, Milvus, MongoDB Atlas, Neo4j
        - Oracle, PostgreSQL/PGVector, PineCone, Qdrant, Redis, and Weaviate, ElasticSearch

4. Similarity Search
   - finding close vectors
     - like above example
        - we will search in vector store
          - `Redis Stack`
   
   - How it works
     1. first data is fetched from vector store using `Similarity Search` 
     2. then the result is passed to llm using `ChatClient`
     3. llm generates the result

5. RAG
   - feeding/giving LLM a specific data, so the LLM uses that data & gives information from that feeded-data 
   - eg: Employee details of specific organization
      - so the LLM can give search results of that organization
   
   - for RAG we use `ChatClient` &  `QuestionAnswerAdvisor`
   - i.e in RAG we pass `Similarity Search` results as context to the prompt
     
### Usage

1. ```bash
   curl -X GET 'http://localhost:8080/api/embedding'
   ```
2. ```bash
   curl -X GET "http://localhost:8080/api/search?query=How%20to%20contact%20Ravinder"
   ```

3.  ```bash
      curl -X POST "http://localhost:8080/api/chat" \
      -H "Content-Type: application/json" \
      -d '{"prompt": "How to contact Ravinder"}'
    ```