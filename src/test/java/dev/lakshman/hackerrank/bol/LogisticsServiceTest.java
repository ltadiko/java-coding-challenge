package dev.lakshman.hackerrank.bol;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LogisticsServiceTest {

    private LogisticsService logisticsService;

    @BeforeEach
    void setUp() {
        logisticsService = new LogisticsService();
    }

    @Test
    @DisplayName("Should transfer full delivery when replacement truck has sufficient capacity")
    void transferFullDelivery_SufficientCapacity() {
        // Arrange
        Item item1 = new Item("12-12", "Box1", 10,false);
        Truck replacementTruck = new Truck("T-100", 5); // Capacity for 5 items
        Delivery brokenDelivery = new Delivery("D1", "London-Route", null, List.of(item1));

        // Act
        Delivery result = logisticsService.transferFullDelivery(brokenDelivery, replacementTruck);

        // Assert
        assertNotNull(result);
        assertEquals(replacementTruck, result.truck());
        assertEquals(1, result.items().size());
    }

    @Test
    @DisplayName("Should throw NotEnoughCapacityException when replacement truck does not have sufficient capacity")
    void transferFullDelivery_InsufficientCapacity() {
        // Arrange
        Item item1 = new Item("12-12", "Box1", 10,false);
        Item item2 = new Item("12-13", "Box2", 15,false);
        Truck replacementTruck = new Truck("T-100", 1); // Capacity for only 1 item
        Delivery brokenDelivery = new Delivery("D1", "London-Route", null, List.of(item1, item2));

        // Act & Assert
        try {
            logisticsService.transferFullDelivery(brokenDelivery, replacementTruck);
        } catch (NotEnoughCapacityException e) {
            assertEquals("Replacement truck does not have enough capacity to carry the delivery.", e.getMessage());
        }
    }

//    @Test
//    @DisplayName("Should split items into leftover list when capacity is exceeded")
//    void transferDeliveryWithLeftOver_SplitsCorrectly() {
//        // Arrange
//        List<Item> items = List.of(new Item("I1", 1, false), new Item("I2", 1, false), new Item("I3", 1, false));
//        Truck mediumTruck = new Truck("T-Med", 2); // Fits 2 items
//        Delivery brokenDelivery = new Delivery("D1", "Test", null, items);
//
//        // Act
//        TransferResult result = logisticsService.transferDeliveryWithLeftOver(brokenDelivery, mediumTruck);
//
//        // Assert
//        assertEquals(2, result.successfulDelivery().items().size(), "Should have 2 successful items");
//        assertEquals(1, result.leftoverItems().size(), "Should have 1 leftover item");
//        assertEquals("I3", result.leftoverItems().get(0).name());
//    }
//
//    @Test
//    @DisplayName("Should prioritize express items regardless of original order")
//    void transferDelivery_PrioritizesExpress() {
//        // Arrange
//        Item normalItem = new Item("Normal", 5, false);
//        Item expressItem = new Item("Urgent", 5, true);
//
//        // Truck can only take 1 item (weight capacity 5)
//        Truck replacementTruck = new Truck("T-Express", 5);
//        Delivery brokenDelivery = new Delivery("D1", "Mixed", null, List.of(normalItem, expressItem));
//
//        // Act
//        TransferResult result = logisticsService.transferDelivery(brokenDelivery, replacementTruck);
//
//        // Assert
//        assertEquals(1, result.successfulDelivery().items().size());
//        assertTrue(result.successfulDelivery().items().get(0).isExpress(), "The express item should have been picked first");
//        assertEquals("Normal", result.leftoverItems().get(0).name());
//    }
}
