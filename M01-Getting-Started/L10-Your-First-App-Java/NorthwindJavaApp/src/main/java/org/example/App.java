package org.example;

import net.ravendb.client.documents.DocumentStore;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.session.IDocumentSession;
import net.ravendb.client.extensions.JsonExtensions;

import java.util.Date;
import java.util.List;

public class App {
    public static void main(String[] args) {
        IDocumentStore store = new DocumentStore("http://localhost:8080", "Northwind");
        // The Northwind documents use PascalCase field names (ShipTo, OrderedAt), while Java
        // properties are camelCase. This naming strategy maps one to the other.
        // Note: Order.id is marked @JsonIgnore so it is not written into the document body.
        store.getConventions().getEntityMapper()
                .setPropertyNamingStrategy(new JsonExtensions.DotNetNamingStrategy());
        store.initialize();
        System.out.println("Store ready for database: " + store.getDatabase());

        // Store a document
        String newOrderId;

        try (IDocumentSession session = store.openSession()) {
            OrderLine line = new OrderLine();
            line.setProduct("products/1-A");
            line.setProductName("Chai");
            line.setPricePerUnit(18);
            line.setQuantity(2);

            Order order = new Order();
            order.setCompany("companies/1-A");
            order.setEmployee("employees/1-A");
            order.setOrderedAt(new Date());
            order.setLines(List.of(line));

            session.store(order);
            System.out.println("New order ID: " + order.getId());

            session.saveChanges();
            newOrderId = order.getId();
        }

        // Load, change, delete
        try (IDocumentSession session = store.openSession()) {
            Order loaded = session.load(Order.class, "orders/1-A");
            System.out.println("Loaded: " + loaded.getId() + ", shipped to " + loaded.getShipTo().getCity());

            Order loadedAgain = session.load(Order.class, "orders/1-A");

            loaded.setFreight(50);
            session.saveChanges();
            System.out.println("Freight changed to 50");

            session.delete(newOrderId);
            session.saveChanges();
            System.out.println("Deleted: " + newOrderId);
        }

        // Query
        try (IDocumentSession session = store.openSession()) {
            List<Order> germanOrders = session.query(Order.class)
                    .whereEquals("ShipTo.Country", "Germany")
                    .toList();

            System.out.println("Orders shipped to Germany: " + germanOrders.size());
        }

        store.close();
    }
}
