package edu.dio.storefront.dto;

import java.util.UUID;

public record StockStatuMessage(
        UUID id,
        String status
) {

    public boolean active() {
        return status.equals("AVAILABLE");
    }
}
