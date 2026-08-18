package com.example.btth.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookingRequestDTO {
    @NotBlank(message = "Tên khách hàng không được để trống")
    private String customerName;

    private String location;

    private String roomType;

    @NotNull(message = "Số người lớn đi cùng không được để trống")
    @Min(value = 1, message = "Số người phải từ 1 người trở lên")
    private Integer numberOfPeople;

    @NotNull(message = "Ngày đặt phòng không được để trống")
    private LocalDateTime checkInDate;

    @NotNull(message = "Thời gian trả phòng không được để trống")
    private LocalDateTime checkOutDate;

    @NotNull(message = "Ngân sách không được để trống")
    @Min(value = 1000000, message = "Ngân sách tối thiểu cần 1tr")
    private Double budget;
}
