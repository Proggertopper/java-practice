//package com.darkset.MappingCollections;
//
//import com.darkset.AdvanceMappingTypes.CustomerEntity;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.cfg.Configuration;
//
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Path;
//
//public class PracticeWithCollectionsAndAnnotations {
//    private final static SessionFactory factory = new Configuration()
//            .setProperty("hibernate.connection.username" , System.getenv("DB_USER"))
//            .setProperty("hibernate.connection.password" , System.getenv("DB_PASSWORD")).
//            setProperty("hibernate.timezone.default_storage", "COLUMN")
//            .addAnnotatedClass(Product.class)
//            .addAnnotatedClass(Category.class)
//            .addAnnotatedClass(ProductDetails.class)
//            .addAnnotatedClass(Supplier.class).
//            buildSessionFactory();
//
//    public static void main(String[] args) throws IOException {
//        int productId = 1;
//        int supplierId = 1;
//
//        // Сохраняем OneToOne и ManyToMany.
//        factory.inTransaction(session -> {
//            Product product = session.find(Product.class, productId);
//            Supplier supplier = session.find(Supplier.class, supplierId);
//
//            if (product == null || supplier == null) {
//                throw new IllegalArgumentException(
//                        "Проверь productId и supplierId"
//                );
//            }
//
//            if (product.getDetails() == null) {
//                product.setDetails(
//                        new ProductDetails("Учебное описание", 12)
//                );
//            }
//
//            product.addSupplier(supplier);
//        });
//
//        // Проверяем чтение из новой сессии.
//        factory.inTransaction(session -> {
//            Product product = session.find(Product.class, productId);
//
//            System.out.println("Товар: " + product.getName());
//            System.out.println(
//                    "Описание: " + product.getDetails().getDescription()
//            );
//            System.out.println(
//                    "Гарантия: "
//                            + product.getDetails().getWarrantyMonths()
//            );
//
//            System.out.println("Поставщики товара:");
//
//            for (Supplier supplier : product.getSuppliers()) {
//                System.out.println(supplier.getName());
//            }
//
//            Supplier supplier =
//                    session.find(Supplier.class, supplierId);
//
//            System.out.println("Товары поставщика:");
//
//            for (Product item : supplier.getProducts()) {
//                System.out.println(item.getName());
//            }
//        });
//    }
//}
