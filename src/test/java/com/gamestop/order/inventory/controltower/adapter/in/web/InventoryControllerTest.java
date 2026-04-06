package com.gamestop.order.inventory.controltower.adapter.in.web;

import com.gamestop.order.inventory.controltower.application.inventory.InventoryReconciliationService;
import com.gamestop.order.inventory.controltower.application.sync.SyncService;
import com.gamestop.order.inventory.controltower.domain.inventory.InventoryLocation;
import com.gamestop.order.inventory.controltower.domain.inventory.InventoryStatus;
import com.gamestop.order.inventory.controltower.domain.inventory.ReconciliationResult;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InventoryController.class)
@Import(com.gamestop.order.inventory.controltower.config.SecurityConfig.class)
class InventoryControllerTest {

    @Autowired
    MockMvc mvc;

    @MockBean
    InventoryReconciliationService reconciliationService;

    @MockBean
    SyncService syncService;

    @Test
    @WithMockUser(roles = "VIEWER")
    void listsLocations() throws Exception {
        Mockito.when(reconciliationService.listLocations())
                .thenReturn(List.of(new InventoryLocation("LOC-1", "Dallas", Instant.now())));

        mvc.perform(get("/api/inventory/locations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].locationId").value("LOC-1"));
    }

    @Test
    @WithMockUser(roles = "VIEWER")
    void checksOneLocation() throws Exception {
        Mockito.when(reconciliationService.reconcileByLocation("LOC-1"))
                .thenReturn(Optional.of(new ReconciliationResult("LOC-1", false, 0, Instant.now(), Instant.now(), InventoryStatus.SYNCED)));

        mvc.perform(post("/api/inventory/reconciliation/check")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"locationId\":\"LOC-1\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.locationId").value("LOC-1"));
    }
}
