package com.example.btth.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalHandleException {
    private static final Logger log = LoggerFactory.getLogger(GlobalHandleException.class);
    private final ChatClient chatClient;

    public GlobalHandleException(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public String handleConstrainViolationException(ConstraintViolationException e) {
        List<String> errors = new ArrayList<>();
        for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
            errors.add(violation.getMessage());
        }
        String prompt = """
                Dưới đây là thông tin các lỗi mà người dùng nhập thiếu khi đặt phòng,
                bạn hãy format lại và trả lời khách nhé :
                %s
                """.formatted(errors.stream().collect(Collectors.joining("\n")));
        try {
            return chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();
        } catch (Exception ex) {
            return "Dữ liệu đặt phòng thiếu thông tin: " + String.join(", ", errors);
        }
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception e) {
        log.error("Lỗi hệ thống: ", e);
        return "Lỗi hệ thống hoặc lỗi gọi AI: " + e.getMessage();
    }
}
