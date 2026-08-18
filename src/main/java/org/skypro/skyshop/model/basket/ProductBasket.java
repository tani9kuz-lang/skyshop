package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;

public class ProductBasket {

    private final Map<UUID, Integer> basket;

    public ProductBasket(Map<UUID, Integer> basket) {
        this.basket = basket;
    }

    public void addProduct(UUID id){
        if (id == null){
            return;
        }
        if (basket.containsKey(id)) {
            int currentCount = basket.get(id);
            basket.put(id, currentCount + 1);
        } else{
            basket.put(id, 1);
        }

    }

    public Map<UUID, Integer> getBasket(){
        return Collections.unmodifiableMap(basket);
    }
}
