package com.ai_learning.demo.controller;

import com.ai_learning.demo.service.CohereService;
import com.ai_learning.demo.service.IngestService;
import com.ai_learning.demo.service.QuestionService;
import com.cohere.api.Cohere;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CohereController {

    @Autowired
    private CohereService cohereNativeService;

    @Autowired
    private IngestService ingestService;

    @Autowired
    private QuestionService questionService;

    @GetMapping("/api/native-embed")
    public List<List<Integer>> testEmbed(@RequestParam(defaultValue = "Pak Aji suka minum kopi") String teks) {
        return cohereNativeService.getEmbeddingMentah(teks);
    }

    @GetMapping("/api/ingest")
    public String ingestKeNeon() {
        return ingestService.ingestData();
    }

    @GetMapping("/api/tanya")
    public String tanyaBerdasarkanData(@RequestParam String pesan) {
        return questionService.askAI(pesan);
    }

}

