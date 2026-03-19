# Enterprise AI Knowledge Platform

Enterprise AI Knowledge Platform is a backend system designed to index and retrieve enterprise knowledge using semantic search and Retrieval Augmented Generation (RAG).

## Features

- Document ingestion API
- Vector embeddings
- PostgreSQL + pgvector
- Semantic search
- RAG-based question answering

## Tech Stack

- Java
- Spring Boot
- Spring AI
- PostgreSQL
- pgvector
- OpenAI

## Architecture

documents → embeddings → pgvector → vector search → RAG → answer

## Roadmap

- Document parsing (PDF / DOCX)
- Hybrid search
- Conversation memory
- Multi-tenant support