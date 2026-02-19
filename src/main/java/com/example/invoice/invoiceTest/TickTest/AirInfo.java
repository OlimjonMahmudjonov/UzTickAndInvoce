package com.example.invoice.invoiceTest.TickTest;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class AirInfo {
    private  String airlineName ;
    private String position ;
    private String gate;
    private  String seat ;
    private  String terminal ;
}
