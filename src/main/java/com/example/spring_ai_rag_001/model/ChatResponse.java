package com.example.spring_ai_rag_001.model;

import java.util.List;

public record ChatResponse(String answer, List<ContextChunk> contextChunks, String question) {
}

