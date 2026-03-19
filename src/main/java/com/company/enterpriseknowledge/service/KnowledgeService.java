package com.example.ragdemo.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
public class KnowledgeService {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    public KnowledgeService(VectorStore vectorStore, ChatClient chatClient) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClient;
    }

    public void addTexts(List<String> texts, String source) {

        List<Document> docs = texts.stream()
                .map(t -> new Document(UUID.randomUUID().toString(), t, Map.of("source", source)))
                .collect(Collectors.toList());

        vectorStore.add(docs);
    }

    public List<String> search(String question, int topK) {

        SearchRequest req = SearchRequest.builder()
                .query(question)
                .topK(topK)
                .build();

        return vectorStore.similaritySearch(req)
                .stream()
                .map(Document::getText)
                .collect(Collectors.toList());
    }

    public String ask(String question) {

        List<String> contextChunks = search(question, 3);

        String context = String.join("\n---\n", contextChunks);

        String prompt = "Você é um assistente técnico. Use o contexto abaixo para responder.\n\n"
                + "CONTEXTO:\n" + context + "\n\nPERGUNTA:\n" + question;

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}