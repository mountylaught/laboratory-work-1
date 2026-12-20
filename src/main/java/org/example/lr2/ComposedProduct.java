package org.example.lr2;

import org.example.lr1.Product;

//главный класс
public final class ComposedProduct {
   private final String articul;
   private final String name;
   private final double price;
   private final int quantity;
   private final double volume;
   private final Fragility fragility;
   private Perishability perishability;
   private Pricing pricing;

   public ComposedProduct(String articul, String name, double price,
                          int quantity, double volume, Fragility fragility, Perishability perishability,
                          Pricing pricing) {

       if (articul == null || articul.isBlank()) {
           //Чоэтотакое, это вызов исключения которые прерывает выполнение текущего кода и сообщает об ошибочной ситуации при передаче неправильных параметров
           throw new IllegalArgumentException("Артикул не может быть пустым");
       }
       if (price <= 0) {
           throw new IllegalArgumentException("Цена должна быть больше нуля");
       }
       if (quantity < 0) {
           throw new IllegalArgumentException("Количество не может быть отрицательным");
       }
       if(name.isEmpty()) {
           throw new IllegalArgumentException("Имя не может быть пустым");
       }
       if (fragility == null || perishability == null || pricing == null) {
           throw new IllegalArgumentException("Признаки товара не могут быть null");
       }

       this.articul = articul;
       this.name = name;
       this.price = price;
       this.quantity = quantity;
       this.fragility = fragility;
       this.perishability = perishability;
       this.pricing = pricing;
       this.volume = volume;
   }

    public double storageCost(int days) {
       if(days <= 0) {
           throw new IllegalArgumentException("Число суток должно быть больше нуля");
       }
       double base = Product.STORAGE_RATE * volume * quantity * days;
       return base + fragility.surcharge(quantity) + perishability.surcharge(base) + pricing.surcharge(quantity);
    }
}
