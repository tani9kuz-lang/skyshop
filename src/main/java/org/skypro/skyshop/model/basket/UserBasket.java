package org.skypro.skyshop.model.basket;

import java.util.List;

public class UserBasket {
    private final List<BasketItem> items;
    private final double total;

    public UserBasket(List<BasketItem> items) {
        this.items = List.copyOf(items);

        this.total = items.stream()
                .mapToDouble(item -> item.getProduct().getProductPrice() * item.getCount())
                .sum();
    }

    public double getTotal() {
        return total;
    }

    public List<BasketItem> getItems() {
        return items;
    }

}
