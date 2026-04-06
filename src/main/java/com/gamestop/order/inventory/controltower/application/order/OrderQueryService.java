package com.gamestop.order.inventory.controltower.application.order;

import com.gamestop.order.inventory.controltower.domain.order.OrderLifecycle;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OrderQueryService {

    private final OrderQueryPort orderQueryPort;
    private final MeterRegistry meterRegistry;

    public OrderQueryService(OrderQueryPort orderQueryPort, MeterRegistry meterRegistry) {
        this.orderQueryPort = orderQueryPort;
        this.meterRegistry = meterRegistry;
    }

    public Optional<OrderLifecycle> findByOrderNumber(String orderNumber) {
        return time(() -> orderQueryPort.findByOrderNumber(orderNumber));
    }

    public Optional<OrderLifecycle> findByFulfillmentOrderNumber(String foNumber) {
        return time(() -> orderQueryPort.findByFulfillmentOrderNumber(foNumber));
    }

    private Optional<OrderLifecycle> time(TimedOperation operation) {
        Timer.Sample sample = Timer.start(meterRegistry);
        Optional<OrderLifecycle> response = operation.execute();
        sample.stop(meterRegistry.timer("controltower.sfom.query.latency"));
        return response;
    }

    @FunctionalInterface
    interface TimedOperation {
        Optional<OrderLifecycle> execute();
    }
}
