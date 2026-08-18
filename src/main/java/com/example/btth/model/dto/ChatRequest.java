package com.example.btth.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ChatRequest {
    @NotNull(message = "Tin nhắn không được để trống")
    private String message;
}
