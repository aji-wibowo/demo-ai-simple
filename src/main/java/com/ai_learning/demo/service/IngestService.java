package com.ai_learning.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

@Service
public class IngestService {

    @Autowired
    private CohereService cohereService;

    private final JdbcTemplate jdbcTemplate; // Bawaan Spring buat nembak SQL

    // Ngambil file MD lu dari folder resources
    @Value("classpath:data_lu.md")
    private Resource dataFile;

    public IngestService(CohereService cohereService, JdbcTemplate jdbcTemplate) {
        this.cohereService = cohereService;
        this.jdbcTemplate = jdbcTemplate;
    }

    public String ingestData() {
        // 1. BACA FILE
        TextReader textReader = new TextReader(dataFile);
        var dokumenUtuh = textReader.get(); // Dapet List<Document>

        // 2. POTONG-POTONG (Chunking)
        // Potong per 500 token
        TokenTextSplitter splitter = new TokenTextSplitter(500, 100, 10, 10000, true);
        var chunks = splitter.apply(dokumenUtuh);

        // 3. LOOPING: EMBED -> SIMPAN KE NEON
        for (var chunk : chunks) {
            String teks = chunk.getText(); // Ambil string teksnya aja

            // A. Panggil mesin Native Cohere lu
            List<List<Integer>> vectors = cohereService.getEmbeddingMentah(teks);
            List<Integer> vector = vectors.get(0); // Ambil array angka pertamanya

            // B. Ubah bentuk array [0.1, 0.2] jadi tulisan String (Ini trik jitu buat PGVector)
            String vectorString = vector.toString();

            // C. Tembak SQL INSERT ke Neon DB
            // Tanda ::vector di ujung itu ngasih tau Postgres buat ngubah string jadi tipe data Vektor beneran
            String sql = "INSERT INTO vector_store (content, embedding) VALUES (?, ?::vector)";
            jdbcTemplate.update(sql, teks, vectorString);
        }

        return "Sadeeees coy! " + chunks.size() + " potongan data sukses mendarat di awan Neon DB!";
    }

}
