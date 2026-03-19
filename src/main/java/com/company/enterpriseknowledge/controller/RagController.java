package com.example.ragdemo.controller;

import java.util.List;

import com.example.ragdemo.service.KnowledgeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rag")
public class RagController {

    private final KnowledgeService knowledgeService;

    public RagController(KnowledgeService knowledgeService) {
        this.knowledgeService = knowledgeService;
    }

    @PostMapping("/ingest")
    public String ingest(@RequestBody IngestRequest req) {
        knowledgeService.addTexts(req.texts, req.source);
        return "OK";
    }

    @GetMapping("/search")
    public List<String> search(@RequestParam String q) {
        return knowledgeService.search(q, 3);
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String q) {
        return knowledgeService.ask(q);
    }

    static class IngestRequest {
        public List<String> texts;
        public String source;
    }
}