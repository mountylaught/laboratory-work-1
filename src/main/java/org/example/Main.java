package org.example;

import org.example.lr123.*;
import org.example.lr4.*;
import org.example.lr5.*;
import org.example.lr6.*;
import org.example.lr7.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        laboratory1();
        laboratory2();
        laboratory3();
        laboratory4();
        laboratory5();
        laboratory6();
        laboratory7();
        System.out.println("Все проверки Main пройдены.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new IllegalStateException(message);
    }

    private static void close(double actual, double expected) {
        check(Math.abs(actual - expected) < 0.000001,
                "Ожидалось " + expected + ", получено " + actual);
    }

    private static void rejects(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException expected) {
            return;
        }
        throw new IllegalStateException("Ожидалось исключение");
    }

    private static Product milk() {
        return new PerishableProduct("ml-001", "Молоко", 80, 10, 3, 1, 1, 7);
    }

    private static void laboratory1() {
        System.out.println("ЛР1. Класс товара и склад");
        Product product = milk();
        close(product.priceWithTax(), 80 * (1 + Product.VAT));
        close(product.priceWithTax(0.1), 88);
        check(product.getDimensions().getWeight() == 1, "Размеры товара");
        rejects(() -> product.ship(-1));
        product.ship(2);
        check(product.getQuantity() == 8, "Отгрузка");
        Warehouse warehouse = new Warehouse(3, List.of(new FridgeRule(4), new ShelfRule()));
        warehouse.addProduct(product);
        check(warehouse.findByArticul("ml-001") == product, "Поиск товара");
        close(warehouse.totalValue(), 640);
        System.out.println("  Товар, размеры, отгрузка и склад проверены.");
    }

    private static void laboratory2() {
        System.out.println("ЛР2. Связи между классами");
        Product milk = milk();
        Product vase = new FragileProduct("vs-001", "Ваза", 3000, 5, 1, 2, 10, 150);
        Product rice = new BulkProduct("rc-001", "Рис", 90, 20, 2, 1.5);
        Product frozen = new FrozenProduct("fs-001", "Рыба", 450, 3, 1, 1, 2);
        Warehouse warehouse = new Warehouse(5,
                List.of(new FridgeRule(-18), new SafeRule(1000), new ShelfRule()));
        for (Product product : List.of(milk, vase, rice, frozen)) {
            warehouse.addProduct(product);
            check(product.storageCost(2) > 0, "Стоимость хранения");
        }
        close(frozen.maxStorageTemperature(), -18);
        ComposedProduct composed = new ComposedProduct("c-1", "Товар", 10, 2, 1,
                new FragileHandling(5), new Perishable(7), new ByUnit());
        check(composed.storageCost(2) > 0, "Композиция признаков");
        System.out.println("  Наследование, правила хранения и композиция проверены.");
    }

    private static void laboratory3() {
        System.out.println("ЛР3. Проверки и подмена зависимостей");
        rejects(() -> new BulkProduct("a", "Рис", 0, 1, 0, 1));
        Product product = milk();
        rejects(() -> product.ship(11));
        CellProductRepository repository = new CellProductRepository(3);
        ReceivingService service = new ReceivingService(
                () -> LocalDate.of(2026, 11, 8), bound -> 1, repository, 3);
        int cell = service.receive(product, LocalDate.of(2026, 11, 1), 7);
        check(cell == 1 && !repository.isCellFree(1), "Приёмка в ячейку");
        rejects(() -> service.receive(product, LocalDate.of(2026, 10, 1), 7));
        System.out.println("  Границы и ручные подмены проверены. Полный набор JUnit запускается через Maven.");
    }

    private static void laboratory4() {
        System.out.println("ЛР4. Порождающие паттерны");
        InMemoryPriceCatalog catalog = new InMemoryPriceCatalog();
        catalog.put("ml-001", 80);
        close(new PriceService(catalog).priceWithVat("ml-001"), 80 * (1 + Product.VAT));
        ProductFactory factory = new DefaultProductFactory();
        Product product = factory.create("frozen",
                new ProductSpec("fs-001", "Рыба", 450, 3, 1, 1, 2, 0));
        check(product instanceof FrozenProduct, "Фабрика");
        IncomingInvoice invoice = new IncomingInvoice.Builder().supplier("Поставщик")
                .addItem(product, 2).date(LocalDate.of(2026, 12, 1))
                .paymentTerms("Предоплата").discountPercent(0).build();
        close(invoice.totalPrice(), 900);
        TypicalSupplyTemplate template = new TypicalSupplyTemplate("Поставщик",
                List.of(new InvoiceItem("fs-001", "Рыба", 2, 450)),
                LocalDate.of(2026, 12, 1), "Предоплата", 0);
        check(template.copyWithQuantities(List.of(5)).getItems().get(0).quantity() == 5,
                "Копия шаблона");
        check(template.getItems().get(0).quantity() == 2, "Исходный шаблон");
        MovementReportPool pool = new MovementReportPool();
        MovementReport report = pool.acquire();
        report.fill("fs-001", "Рыба", "Приход", 2);
        pool.release(report);
        check(pool.acquire() == report, "Повторное использование отчёта");
        pool.release(report);
        System.out.println("  Каталог, фабрика, строитель, прототип и пул проверены.");
    }

    private static void laboratory5() {
        System.out.println("ЛР5. Структурные паттерны");
        PriceSource prices = new SupplierPriceSourceAdapter(() -> "a;Чай;12,50;2");
        close(prices.loadPrices().get(0).price(), 12.5);
        List<String> log = new ArrayList<>();
        ProductStore store = ProductStoreAssembly.create(log);
        store.save(milk());
        check(store.find("ml-001") != null && log.size() == 2, "Декораторы");
        Category root = new Category();
        Category child = new Category();
        child.add(new StockItem("a", 10, 3));
        root.add(child);
        close(root.total(), 30);
        rejects(() -> child.add(root));
        ReceiptStore receipts = new ReceiptStore();
        DeliveryReceptionFacade facade = new DeliveryReceptionFacade(new DeliveryValidator(),
                receipts, new StockCalculator(receipts), delivery -> {});
        check(facade.receiveDelivery(new org.example.lr5.Delivery("a", 3)) == 3, "Фасад");
        AtomicInteger loads = new AtomicInteger();
        ProductCard card = new LazyProductCard("a", id -> {
            loads.incrementAndGet();
            return new CardData("Чай", List.of("tea.jpg"));
        });
        card.articul();
        check(loads.get() == 0, "Ленивая загрузка");
        card.description();
        card.images();
        check(loads.get() == 1, "Повторная загрузка");
        CachingStockSource cache = new CachingStockSource(id -> 3,
                new TtlCache<>(60000, 10, System::currentTimeMillis));
        check(cache.quantity("a") == 3 && cache.quantity("a") == 3, "Кеш остатков");
        System.out.println("  Адаптер, декораторы, дерево, фасад и заместитель проверены.");
    }

    private static void laboratory6() {
        System.out.println("ЛР6. Поведенческие паттерны");
        Storage storage = new Storage(new VolumeRate());
        close(storage.cost(2, 3, 3), 120);
        storage.setRate(new WeightRate());
        close(storage.cost(2, 3, 3), 18);
        storage.setRate(new ProgressiveRate());
        close(storage.cost(2, 3, 12), 130);
        org.example.lr6.Delivery delivery = new org.example.lr6.Delivery();
        rejects(delivery::post);
        delivery.advance();
        delivery.advance();
        delivery.accept();
        delivery.post();
        check(delivery.received(), "Состояние поставки");
        Stock stock = new Stock(10);
        StockHistory history = new StockHistory();
        history.execute(new ReceiptCommand(stock, 5));
        history.execute(new ShipmentCommand(stock, 3));
        history.execute(new AdjustmentCommand(stock, -2));
        history.undo();
        history.undo();
        history.undo();
        check(stock.quantity() == 10, "Отмена команд");
        check(new FullInventory(stock).run() != null, "Полная инвентаризация");
        check(new SampleInventory(stock, 8).run() != null, "Выборочная инвентаризация");
        check(new InventoryWithStrategy(new ExternalAct()).createAct(stock, 8).equals("8;-2"),
                "Формат акта");
        System.out.println("  Стратегия, состояния, команды, шаблон и формат акта проверены.");
    }

    private static void laboratory7() {
        System.out.println("ЛР7. События и связи модулей");
        EventBus bus = new EventBus();
        StockPublisher publisher = new StockPublisher();
        MovementLog log = new MovementLog();
        MinimumMonitor monitor = new MinimumMonitor(5);
        BuyerNotice buyer = new BuyerNotice(5);
        publisher.subscribe(log);
        publisher.subscribe(monitor);
        publisher.subscribe(buyer);
        StockBoard board = new StockBoard();
        bus.subscribe(StockChanged.class, board::onChange);
        WarehouseStock stock = new WarehouseStock(bus, publisher);
        stock.change("a", 3);
        check(log.count() == 1 && monitor.low() && buyer.count() == 1, "Наблюдатели");
        check(board.display().equals("a: 3"), "Событийная шина");
        publisher.unsubscribe(log);
        ReceptionButton button = new ReceptionButton();
        ReceptionMediator mediator = new ReceptionMediator(new ReceptionForm(), button, new ReceptionHint());
        mediator.supplierChanged("Поставщик");
        mediator.positionsChanged(1);
        mediator.datesChanged(true);
        check(button.enabled(), "Посредник");
        ReceptionCheck chain = new SupplierCheck(new InvoiceCheck(new DateCheck(
                new SpaceCheck(new AcceptCheck()))));
        check(chain.check(new ReceptionRequest(true, true, true, true)).accepted(), "Цепочка");
        check(!chain.check(new ReceptionRequest(true, false, true, true)).accepted(), "Отказ цепочки");
        StockBook book = new StockBook();
        book.set("a", 10);
        StockArchive archive = new StockArchive();
        archive.save(book);
        book.set("a", 2);
        archive.restore(book);
        check(book.get("a") == 10, "Восстановление снимка");
        System.out.println("  Наблюдатели, шина, посредник, цепочка и снимок проверены.");
    }
}
