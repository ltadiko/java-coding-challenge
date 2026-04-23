package dev.lakshman.hackerrank.bol;

import java.util.List;

public record Delivery(String id, String name, Truck truck, List<Item> items) {}
