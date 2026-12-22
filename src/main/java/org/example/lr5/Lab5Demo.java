package org.example.lr5;

import java.util.ArrayList;
import java.util.List;
import org.example.lr123.BulkProduct;

//демонстрационная программа, в которой мы показываем работу всех пяти заданий лабораторной работы
public class Lab5Demo {
    public static void main(String[] args) {
        PriceSource prices = new SupplierPriceSourceAdapter(() -> "A;Чай;12,50;2");
        System.out.println("Прайс: " + prices.loadPrices());

        List<String> log = new ArrayList<>();
        ProductStore store = ProductStoreAssembly.create(log);
        store.save(new BulkProduct("A", "Чай", 10, 3, 0, 1));
        System.out.println("Цена: " + store.find("A").getPrice());
        System.out.println("Журнал: " + log);

        Category warehouse = new Category();
        Category food = new Category();
        Category tea = new Category();
        tea.add(new StockItem("A", 10, 3));
        food.add(tea);
        warehouse.add(food);
        System.out.println("Стоимость дерева: " + warehouse.total());

        ReceiptStore receipts = new ReceiptStore();
        DeliveryReceptionFacade facade = new DeliveryReceptionFacade(
                new DeliveryValidator(), receipts, new StockCalculator(receipts),
                delivery -> System.out.println("Уведомление о " + delivery.articul()));
        System.out.println("Принято: " + facade.receiveDelivery(new Delivery("A", 3)));

        ProductCard card = new LazyProductCard("A",
                id -> new CardData("Чай", List.of("tea.jpg")));
        System.out.println("Артикул: " + card.articul());
        System.out.println("Описание: " + card.description());
        StockSource stock = new CachingStockSource(id -> 3,
                new TtlCache<>(60_000, 100, System::currentTimeMillis));
        System.out.println("Остаток: " + stock.quantity("A"));
    }
}
