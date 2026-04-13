package com.ai_learning.demo.service;

import com.cohere.api.Cohere;
import com.cohere.api.requests.EmbedRequest;
import com.cohere.api.types.EmbedInputType;
import com.cohere.api.types.EmbedResponse;
import org.springframework.stereotype.Service;


import com.cohere.api.types.*;


import java.util.List;
import java.util.Optional;

@Service
public class CohereService {

    public List<List<Integer>> getEmbeddingMentah(String teks) {
        Cohere cohere = Cohere.builder().token("RhjcbZ7iThXm3mJgFlHuTZIU82CRcFIB4HhBjwFI").clientName("snippet").build();

        EmbedRequest request = EmbedRequest.builder()
                .texts(List.of(teks))
                .model("embed-multilingual-v3.0")
                .inputType(EmbedInputType.SEARCH_DOCUMENT)
                .embeddingTypes(List.of(EmbeddingType.INT_8))
                .build();

        // Tembak ke server Cohere
        EmbedResponse response = cohere.embed(request);

        // Balikin angka vektornya (Float/Double array)

        return response.getEmbeddingsByType().get().getEmbeddings().getInt8().get();

    }
}
