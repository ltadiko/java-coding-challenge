package dev.lakshman.hackerrank.bol;

import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogisticsService {
    private static final Logger logger = LoggerFactory.getLogger(LogisticsService.class);


    /**
     * Iteration 1: The Truck is on fire!
     * We need to transfer the delivery to a replacement truck.
     */
    public Delivery transferFullDelivery(Delivery brokenDelivery, Truck replacementTruck) {
        // TODO: Implement this method
        var hasSufficientCapacity = hasSufficientCapacity(brokenDelivery, replacementTruck);
        if (!hasSufficientCapacity) {
            throw new NotEnoughCapacityException("Replacement truck does not have enough capacity to carry the delivery.");
        }
        return new Delivery(brokenDelivery.id(), brokenDelivery.name(), replacementTruck, brokenDelivery.items());
    }

    public TransferResult transferDeliveryWithLeftOver(Delivery brokenDelivery, Truck replacementTruck) {
        List<Item> allItems = brokenDelivery.items();
        int capacity = replacementTruck.capacity();
        int movableItemCount = Math.min(capacity, allItems.size());
        List<Item> movableItems = allItems.subList(0, movableItemCount);
        Delivery successfulDelivery = new Delivery(brokenDelivery.id(), brokenDelivery.name(), replacementTruck, movableItems);
        List<Item> leftoverItems = allItems.subList(movableItemCount, allItems.size());
        return new TransferResult(successfulDelivery, leftoverItems);
    }

    public TransferResult transferDeliveryBasedOnWeight(Delivery brokenDelivery, Truck replacementTruck) {
        logger.info("Starting transfer of delivery {} to replacement truck with capacity {}",
                    brokenDelivery.id(), replacementTruck.capacity());

        List<Item> allItems = brokenDelivery.items();
        long weightSum = 0;
        int movableItemCount = 0;
        for (Item item : allItems) {
            weightSum += item.weight();
            if (weightSum > replacementTruck.capacity()) {
                logger.debug("Item weight {} exceeds remaining capacity", item.weight());
                break;
            }
            movableItemCount++;
        }
        List<Item> movableItems = allItems.subList(0, movableItemCount);
        Delivery successfulDelivery = new Delivery(brokenDelivery.id(), brokenDelivery.name(), replacementTruck, movableItems);
        List<Item> leftoverItems = allItems.subList(movableItemCount, allItems.size());

        logger.info("Transfer complete: {} items moved, {} items remaining", movableItemCount, leftoverItems.size());
        logger.debug("Total weight transferred: {}", weightSum);

        return new TransferResult(successfulDelivery, leftoverItems);
    }


        public TransferResult transferDelivery(Delivery brokenDelivery, Truck replacementTruck) {
        logger.info("Starting transfer of delivery {} to replacement truck with capacity {}",
                brokenDelivery.id(), replacementTruck.capacity());

        List<Item> allItems = brokenDelivery.items().stream()
                .sorted(Comparator.comparing(Item:: isExpress).reversed()) // Sort items by weight in descending order
                .toList();
        long weightSum = 0;
        int movableItemCount = 0;
        for (Item item : allItems) {
            weightSum += item.weight();
            if (weightSum > replacementTruck.capacity()) {
                logger.debug("Item weight {} exceeds remaining capacity", item.weight());
                break;
            }
            movableItemCount++;
        }
        List<Item> movableItems = allItems.subList(0, movableItemCount);
        Delivery successfulDelivery = new Delivery(brokenDelivery.id(), brokenDelivery.name(), replacementTruck, movableItems);
        List<Item> leftoverItems = allItems.subList(movableItemCount, allItems.size());

        logger.info("Transfer complete: {} items moved, {} items remaining", movableItemCount, leftoverItems.size());
        logger.debug("Total weight transferred: {}", weightSum);

        return new TransferResult(successfulDelivery, leftoverItems);
    }


    private boolean hasSufficientCapacity(Delivery brokenDelivery, Truck replacementTruck) {
        // compare old truck capacity with new truck capacity
        return brokenDelivery.items().size() <= replacementTruck.capacity();
    }


    /**
     * Iteration 2: The delivery is delayed!
     * We need to calculate the total weight of the delivery.
     */

}