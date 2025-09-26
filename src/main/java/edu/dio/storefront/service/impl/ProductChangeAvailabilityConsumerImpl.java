package edu.dio.storefront.service.impl;

import edu.dio.storefront.dto.StockStatuMessage;
import edu.dio.storefront.service.IProductChangeAvaliabilityConsumer;
import edu.dio.storefront.service.IProductService;
import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class ProductChangeAvailabilityConsumerImpl implements IProductChangeAvaliabilityConsumer {

    private final IProductService service;

    @RabbitListener(queues = "${spring.rabbitmq.queue.product-change-availability}")
    @Override
    public void recieve(StockStatuMessage message) {
        service.changeActivated(message.id(), message.active());
    }
}
