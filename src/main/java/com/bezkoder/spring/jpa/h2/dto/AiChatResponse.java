package com.bezkoder.spring.jpa.h2.dto;

import com.bezkoder.spring.jpa.h2.model.Tutorial;
import java.util.List;

public record AiChatResponse(
        String message,
        List<Tutorial> tutorials
) {}
