package com.example.invoice.invoiceTest;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class User {
    private String username ;
    private  String phoneNumber;
    private double price ;
    private  String qrUrl ;
    private double totalPrice ;
    private int qty ;
    private String tranId ;
    private LocalDate time ;

}
