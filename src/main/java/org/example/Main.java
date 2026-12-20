package org.example;

import org.example.lr2.BulkProduct;
import org.example.lr2.FragileProduct;
import org.example.lr2.PerishableProduct;
import org.example.lr2.Product;
import org.example.lr2.Perishable;
import org.example.lr4.DefaultProductFactory;
import org.example.lr2.FrozenProduct;
import org.example.lr4.IncomingInvoice;
import org.example.lr4.InMemoryPriceCatalog;
import org.example.lr4.InvoiceItem;
import org.example.lr4.MovementReport;
import org.example.lr4.MovementReportPool;
import org.example.lr4.PriceService;
import org.example.lr4.ProductSpec;
import org.example.lr4.TypicalSupplyTemplate;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("========== ЛР4: ПОРОЖДАЮЩИЕ ПАТТЕРНЫ ==========");

        // 1. DEPENDENCY INJECTION вместо Singleton
        System.out.println("\n1. PRICE CATALOG + DEPENDENCY INJECTION");

        InMemoryPriceCatalog catalog = new InMemoryPriceCatalog();
        catalog.put("ml-001", 80.0);
        catalog.put("vs-001", 3000.0);

        PriceService priceService = new PriceService(catalog);

        System.out.println("Молоко с НДС: " + priceService.priceWithVat("ml-001"));
        System.out.println("Ваза с НДС: " + priceService.priceWithVat("vs-001"));


        // 2. FACTORY
        System.out.println("\n2. FACTORY");

        DefaultProductFactory factory = new DefaultProductFactory();

        factory.register("perishable", spec ->
                new PerishableProduct(
                        spec.articul(), spec.name(), spec.price(),
                        spec.quantity(), spec.minStock(), spec.weight(),
                        spec.volume(), (int) spec.extra()
                )
        );

        factory.register("fragile", spec ->
                new FragileProduct(
                        spec.articul(), spec.name(), spec.price(),
                        spec.quantity(), spec.minStock(), spec.weight(),
                        spec.volume(), spec.extra()
                )
        );

        factory.register("bulk", spec ->
                new BulkProduct(
                        spec.articul(), spec.name(), spec.price(),
                        spec.quantity(), spec.minStock(), spec.volume()
                )
        );

        factory.register("frozen", spec ->
                new FrozenProduct(
                        spec.articul(), spec.name(), spec.price(),
                        spec.quantity(), spec.minStock(), spec.weight(),
                        spec.volume()
                )
        );

        Product milk = factory.create(
                "perishable",
                new ProductSpec("ml-001", "Молоко", 80, 100, 20, 1.0, 1.0, 7)
        );

        Product vase = factory.create(
                "fragile",
                new ProductSpec("vs-001", "Ваза", 3000, 5, 1, 2.0, 10.0, 150)
        );

        Product rice = factory.create(
                "bulk",
                new ProductSpec("rc-001", "Рис", 90, 200, 50, 1.0, 1.5, 0)
        );

        Product frozenFish = factory.create(
                "frozen",
                new ProductSpec("fs-001", "Рыба замороженная", 450, 30, 5, 1.0, 2.0, 0)
        );

        System.out.println(milk);
        System.out.println(vase);
        System.out.println(rice);
        System.out.println(frozenFish);


        // 3. BUILDER
        System.out.println("\n3. BUILDER");

        IncomingInvoice invoice = new IncomingInvoice.Builder()
                .supplier("ООО Поставщик")
                .addItem(vase, 5)
                .addItem(rice, 20)
                .date(LocalDate.now())
                .paymentTerms("Оплата в течение 10 дней")
                .discountPercent(10)
                .build();

        System.out.println("Поставщик: " + invoice.getSupplier());
        System.out.println("Позиций в накладной: " + invoice.getItems().size());
        System.out.println("Сумма со скидкой: " + invoice.totalPrice());


        // 4. PROTOTYPE
        System.out.println("\n4. PROTOTYPE");

        TypicalSupplyTemplate template = new TypicalSupplyTemplate(
                "ООО Поставщик",
                List.of(
                        new InvoiceItem("vs-001", "Ваза", 5, 3000),
                        new InvoiceItem("rc-001", "Рис", 10, 90)
                ),
                LocalDate.now(),
                "Предоплата",
                5
        );

        TypicalSupplyTemplate copiedTemplate =
                template.copyWithQuantities(List.of(15, 30));

        System.out.println("Количество ваз в образце: "
                + template.getItems().get(0).quantity());

        System.out.println("Количество ваз в копии: "
                + copiedTemplate.getItems().get(0).quantity());


        // 5. OBJECT POOL
        System.out.println("\n5. OBJECT POOL");

        MovementReportPool pool = new MovementReportPool();

        MovementReport report = pool.acquire();

        report.fill("ml-001", "Молоко", "Отгрузка", 10);

        System.out.println("Отчёт: "
                + report.getProductName()
                + ", операция: " + report.getOperation()
                + ", количество: " + report.getQuantity());

        pool.release(report);

        System.out.println("Количество свободных отчётов в пуле: "
                + pool.getAvailableCount());

        MovementReport reusedReport = pool.acquire();

        System.out.println("Повторно получен тот же объект: "
                + (report == reusedReport));

        System.out.println("Данные после очистки: "
                + reusedReport.getProductName());

        pool.release(reusedReport);


        System.out.println("\n========== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ==========");
    }
}
