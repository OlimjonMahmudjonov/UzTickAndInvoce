package com.example.invoice.invoiceTest;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Address {
    private String toCity;
    private String fromCity;
}
