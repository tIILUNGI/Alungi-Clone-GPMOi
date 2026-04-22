package com.example.portal.elearning;

/**
 * Tipos de lição suportados pelo curso de e-learning.
 * 
 * VIDEO: Suporta URL ou upload de vídeo com thumbnail e duração
 * DOCUMENT: Upload de documentos (PDF, Word, Excel, TXT, etc.)
 * IMAGE: Upload de imagens ou galerias de imagens
 */
public enum ElearningLessonType {
    VIDEO,        // URL ou upload de vídeo
    DOCUMENT,     // Upload apenas (inclui documentos de texto)
    IMAGE         // Upload apenas
}
