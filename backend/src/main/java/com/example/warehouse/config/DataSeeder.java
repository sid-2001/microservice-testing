package com.example.warehouse.config;

import com.example.warehouse.model.InventoryItem;
import com.example.warehouse.repository.InventoryItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Loads sample inventory records for learning and local demonstrations.
 */
@Configuration
public class DataSeeder {

    /** Seeds the database only when it is empty, keeping user-created data safe. */
    @Bean
    CommandLineRunner seedInventory(InventoryItemRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.saveAll(List.of(
                    new InventoryItem("BOX-001", "Corrugated Box Small", "Packing", 250, 50, "Aisle A / Bin 01"),
                    new InventoryItem("TAPE-002", "Packaging Tape", "Packing", 35, 40, "Aisle A / Bin 05"),
                    new InventoryItem("GLOVE-003", "Safety Gloves", "Safety", 0, 25, "Aisle C / Bin 11"),
                    new InventoryItem("LABEL-004", "Shipping Labels", "Office", 800, 100, "Aisle B / Bin 03")
            ));
        };
    }
}
