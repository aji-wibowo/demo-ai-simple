package com.ai_learning.demo.service;

import com.cohere.api.Cohere;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    private CohereService cohereService;

    private final ChatClient chatClient;

    public QuestionService(JdbcTemplate jdbcTemplate, ChatClient.Builder chatClientBuilder) {
        this.jdbcTemplate = jdbcTemplate;
        this.chatClient = chatClientBuilder.build();
    }

    public String askAI(String pertanyaan) {
        // 1. UBAH PERTANYAAN JADI VEKTOR
        // (Biar mesin bisa ngerti makna dari pertanyaan kita)
        List<Integer> vectorPertanyaan = cohereService.getEmbeddingMentah(pertanyaan).get(0);

        // 2. NYARI CONTEKAN DI NEON DB (Similarity Search)
        // Operator <=> itu rumus sakti PGVector buat nyari jarak terdekat (Cosine Distance)
        // LIMIT 3 artinya kita cuma ngambil 3 potongan teks yang paling mirip
        String sql = "SELECT content FROM vector_store ORDER BY embedding <=> ?::vector LIMIT 3";

        List<String> contekanList = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> rs.getString("content"),
                vectorPertanyaan.toString()
        );

        // 3. GABUNGIN JADI SATU PARAGRAF
        String konteks = String.join("\n\n---\n\n", contekanList);

        // 4. RACIK PROMPT & KIRIM KE GROQ
        String promptRacikan = """
                Lu adalah asisten handal. Jawab pertanyaan user HANYA berdasarkan informasi di bawah ini.
                Kalau jawabannya nggak ada di informasi ini, bilang aja "Gue nggak nemu datanya coy".
                
                INFORMASI:
                %s
                
                PERTANYAAN USER:
                %s
                """.formatted(konteks, pertanyaan);

        // 5. TUNGGU JAWABAN DARI GROQ
        return chatClient.prompt()
                .user(promptRacikan)
                .call()
                .content();
    }
}
