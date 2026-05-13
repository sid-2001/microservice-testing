package com.example.warehouse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration tests that verify the inventory REST API starts and returns data.
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:warehouse-test;DB_CLOSE_DELAY=-1;MODE=PostgreSQL",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class InventoryControllerTest {

    /** MockMvc lets tests call the controller without starting an external server. */
    @Autowired
    private MockMvc mockMvc;

    /** Verifies seeded inventory is available through the list endpoint. */
    @Test
    void listItemsReturnsSeededInventory() throws Exception {
        mockMvc.perform(get("/api/inventory"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(4)));
    }

    /** Verifies the dashboard summary endpoint returns aggregate fields. */
    @Test
    void summaryReturnsDashboardCounts() throws Exception {
        mockMvc.perform(get("/api/inventory/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalItems", greaterThanOrEqualTo(4)))
                .andExpect(jsonPath("$.totalUnits", greaterThanOrEqualTo(0)));
    }
}
