package com.example.spring_ai_rag_001.model;

public record UploadResponse(boolean success, String message, String fileName, int chunksStored) {
}

