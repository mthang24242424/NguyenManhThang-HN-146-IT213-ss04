package com.example.btth.service;

import com.example.btth.model.dto.ChatRequest;
import com.example.btth.model.dto.request.BookingRequestDTO;
import com.example.btth.model.entity.Booking;
import com.example.btth.repository.BookingRepository;
import jakarta.validation.Valid;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;

@Service
@Validated
public class BookingService {
    private final BookingRepository bookingRepository;
    private final ChatClient chatClient;
    private final BeanOutputConverter<BookingRequestDTO> beanOutputConverter = new BeanOutputConverter<>(BookingRequestDTO.class);

    public BookingService(BookingRepository bookingRepository, ChatClient.Builder chatClient) {
        this.bookingRepository = bookingRepository;
        this.chatClient = chatClient.build();
    }

    public String createBooking(ChatRequest chatRequest) {
        ChatOptions.Builder options = ChatOptions.builder()
                .temperature(0.1)
                .topP(0.9);

        String output = chatClient.prompt()
                .options(options)
                .system("""
                        Bạn là nhân viên lễ tân. Hôm nay là ngày %s, bạn hãy trích xuất thông tin đặt phòng từ tin nhắn người dùng gửi lên và chuyển đổi sang đối tượng BookingRequestDTO, lưu ý date dưới dạng yyyy-MM-ddTHH:mm:ss (ví dụ 2026-08-18T09:00:00) :
                        rawText: %s
                        format: {%s}
                        """.formatted(LocalDateTime.now(), chatRequest.getMessage(), beanOutputConverter.getFormat()))
                .user(chatRequest.getMessage())
                .call()
                .content();

        BookingRequestDTO bookingRequestDTO = beanOutputConverter.convert(output);
        return convertAndSaveBooking(bookingRequestDTO);
    }

    public String convertAndSaveBooking(@Valid BookingRequestDTO bookingRequestDTO) {
        try {
            Booking booking = Booking.builder()
                    .customerName(bookingRequestDTO.getCustomerName())
                    .location(bookingRequestDTO.getLocation())
                    .roomType(bookingRequestDTO.getRoomType())
                    .numberOfPeople(bookingRequestDTO.getNumberOfPeople())
                    .checkInDate(bookingRequestDTO.getCheckInDate())
                    .checkOutDate(bookingRequestDTO.getCheckOutDate())
                    .budget(bookingRequestDTO.getBudget())
                    .build();
            bookingRepository.save(booking);
            return "Booking created successfully";
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
