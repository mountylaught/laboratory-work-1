package org.example.lr2;

import org.example.lr1.Product;

public class ShelfRule implements StorageRule{
    private static final double TEMPERATURE = 20.0;
    private static final double MAX_WEIGHT = 50.0;

    @Override
    public String name() {
        return "Полка";
    }

    @Override
    public boolean canStore(Product product) {
        if(product.maxStorageTemperature() >= TEMPERATURE && product.getDimensions().getWeight() <= MAX_WEIGHT) {
            return true;
        }
        return false;
    }
}
