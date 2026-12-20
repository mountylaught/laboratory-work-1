package org.example.lr123;


public class FridgeRule implements StorageRule{
    private final double temperature;

    public FridgeRule(double temperature) {
        this.temperature = temperature;
    }

    @Override
    public String name() {
        return "Холодильник " + temperature + "°C";
    }

    @Override
    public boolean canStore(Product product) {
        return temperature <= product.maxStorageTemperature();
    }

}
