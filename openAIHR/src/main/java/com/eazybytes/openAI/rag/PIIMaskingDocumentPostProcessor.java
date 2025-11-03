package com.eazybytes.openAI.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.rag.Query;
import org.springframework.ai.rag.postretrieval.document.DocumentPostProcessor;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Custom document post-processor to mask emails and phone numbers
 */
public class PIIMaskingDocumentPostProcessor implements DocumentPostProcessor {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}"
    );

    private static final Pattern PHONE_PATTERN = Pattern.compile(
            "\\+?\\d[\\d\\s\\-()]{7,}\\d"
    );

    // Remove @Override here
    public Document maskPII(Document document) {
        if (document == null || document.getText() == null) {
            return document;
        }

        String content = document.getText();

        // Mask emails
        content = EMAIL_PATTERN.matcher(content).replaceAll("[EMAIL]");

        // Mask phone numbers
        content = PHONE_PATTERN.matcher(content).replaceAll("[PHONE]");

        return Document.builder()
                .id(document.getId())
                .text(content)
                .metadata(document.getMetadata())
                .build();
    }

    @Override
    public List<Document> process(Query query, List<Document> documents) {
        return documents.stream()
                .map(this::maskPII)
                .collect(Collectors.toList());
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        public PIIMaskingDocumentPostProcessor build() {
            return new PIIMaskingDocumentPostProcessor();
        }
    }
}
