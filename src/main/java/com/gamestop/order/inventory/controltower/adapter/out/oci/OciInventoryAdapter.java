package com.gamestop.order.inventory.controltower.adapter.out.oci;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryPorts;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;

@Component
public class OciInventoryAdapter implements InventoryPorts.OciInventoryPort {

    private final RestClient restClient;
    private final MeterRegistry meterRegistry;
    private final Map<String, Instant> fallbackSyncTimes;

    public OciInventoryAdapter(@Value("${controltower.adapters.oci.base-url:http://localhost:8080/mock/oci}") String baseUrl,
                               MeterRegistry meterRegistry) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
        this.meterRegistry = meterRegistry;
        this.fallbackSyncTimes = Map.of(
                "LOC-100", Instant.now().minusSeconds(3600),
                "LOC-200", Instant.now().minusSeconds(60),
                "LOC-300", Instant.now().minusSeconds(4000)
        );
    }

    @Override
    @Retryable(maxAttempts = 3, backoff = @Backoff(delay = 200, multiplier = 2.0))
    public Optional<Instant> fetchLastSyncedAt(String locationId) {
        Timer.Sample sample = Timer.start(meterRegistry);
        try {
            // Real implementation would call OCI API and map response.
            restClient.get().uri("/inventory/{locationId}", locationId).retrieve().toBodilessEntity();
            return Optional.ofNullable(fallbackSyncTimes.get(locationId));
        } catch (Exception ex) {
            return Optional.ofNullable(fallbackSyncTimes.get(locationId));
        } finally {
            sample.stop(meterRegistry.timer("controltower.oci.call.latency"));
        }
    }
}
