import { DocumentStore } from "ravendb";

class Order {
    constructor(fields) {
        Object.assign(this, fields);
    }
}

const store = new DocumentStore("http://localhost:8080", "Northwind");
store.initialize();
console.log("Store ready for database: " + store.database);

// Store a document
const session = store.openSession();

const order = new Order({
    Company: "companies/1-A",
    Employee: "employees/1-A",
    OrderedAt: new Date(),
    Lines: [
        { Product: "products/1-A", ProductName: "Chai", PricePerUnit: 18, Quantity: 2 }
    ]
});

await session.store(order);
console.log("New order ID: " + order.id);

await session.saveChanges();

// Load, change, delete
const loadSession = store.openSession();

const loaded = await loadSession.load("orders/1-A");
console.log("Loaded: " + loaded.id + ", shipped to " + loaded.ShipTo.City);

const loadedAgain = await loadSession.load("orders/1-A");

loaded.Freight = 50;
await loadSession.saveChanges();
console.log("Freight changed to 50");

await loadSession.delete(order.id);
await loadSession.saveChanges();
console.log("Deleted: " + order.id);

// Query
const querySession = store.openSession();

const germanOrders = await querySession.query({ collection: "Orders" })
    .whereEquals("ShipTo.Country", "Germany")
    .all();

console.log("Orders shipped to Germany: " + germanOrders.length);

store.dispose();
