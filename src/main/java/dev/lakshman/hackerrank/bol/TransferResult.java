package dev.lakshman.hackerrank.bol;

import java.util.List;

public record TransferResult(Delivery successfulDelivery, List<Item> leftoverItems) {}
