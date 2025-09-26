package edu.dio.storefront.service;

import edu.dio.storefront.dto.StockStatuMessage;

public interface IProductChangeAvaliabilityConsumer {

    void recieve(final StockStatuMessage message);
}
