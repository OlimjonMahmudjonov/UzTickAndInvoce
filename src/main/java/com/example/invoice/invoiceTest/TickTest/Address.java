package com.example.invoice.invoiceTest.TickTest;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Builder
@Data
public class Address {
    private String from;
    private String to;
    private String duration;
    private LocalDateTime toTime;
    private LocalDateTime fromTime;
    private  String qrUrl ;


}
