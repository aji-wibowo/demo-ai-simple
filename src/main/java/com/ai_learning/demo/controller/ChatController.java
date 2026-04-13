package com.ai_learning.demo.controller;

import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.core.io.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ai.document.Document;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ChatController {

//    private final ChatClient chatClient;
//    private final VectorStore vectorStore;
//
//    public ChatController(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
//        this.chatClient = chatClientBuilder.build();
//        this.vectorStore = vectorStore;
//    }
//
//    @Value("classpath:data_lu.md")
//    private Resource markdownFile;
//
//    // Langkah 1: BACA FILE
//    @GetMapping("/api/ingest")
//    public String ingestFile() {
//        TextReader textReader = new TextReader(markdownFile);
//        TokenTextSplitter splitter = new TokenTextSplitter();
//
//        List<Document> chunks = splitter.apply(textReader.get());
//        vectorStore.accept(chunks); // Disimpen pake embedding lokal
//
//        return "Berhasil coy! " + chunks.size() + " potongan data MD lu udah masuk ke memori.";
//    }
//
//    @GetMapping("/api/chat")
//    public String chatDirect(@RequestParam(defaultValue = "Coba sapa gue dong") String pesan) {
//        // Cari data yang relevan dari RAM
//        List<Document> result = vectorStore.similaritySearch(
//                SearchRequest.builder().query(pesan).topK(2).build()
//        );
//
//        String konteks = result.stream()
//                .map(Document::getFormattedContent)
//                .collect(Collectors.joining("\n\n"));
//
//        return chatClient.prompt()
//                .system(s -> s.text("Lu asisten handal. Jawab pertanyaan HANYA berdasarkan konteks ini: {context}")
//                        .param("context", konteks))
//                .user(pesan)
//                .call()
//                .content();
//    }
}