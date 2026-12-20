package org.example.lr123;


public class SafeRule implements StorageRule{
    private static final double ROOM_TEMPERATURE = 20.0;
    private final double minPrice;

    public SafeRule(double minPrice){
        this.minPrice = minPrice;
    }

    @Override
    public String name() {
        return "Сейф";
    }

    @Override
    public boolean canStore(Product product) {
        if(product.getPrice() >= minPrice && product.maxStorageTemperature() >= ROOM_TEMPERATURE) {
            return true;
        }
        return false;
    }


}
