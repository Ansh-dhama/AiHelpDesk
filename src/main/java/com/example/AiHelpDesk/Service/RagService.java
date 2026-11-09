package com.example.AiHelpDesk.Service;

import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;

public interface RagService {

    RetrievalAugmentationAdvisor getAugmentationAdvisor();
}
