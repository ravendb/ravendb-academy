using Raven.Client.Documents;

// Create the store once and share it across the whole application.
var store = new DocumentStore
{
    Urls = new[] { "http://localhost:8080" },
    Database = "Northwind"
}.Initialize();

Console.WriteLine("Store ready for database: " + store.Database);

// Store a document
using var session = store.OpenSession();

var order = new Order
{
    Company = "companies/1-A",
    Employee = "employees/1-A",
    OrderedAt = DateTime.UtcNow,
    Lines = new List<OrderLine>
    {
        new OrderLine
        {
            Product = "products/1-A",
            ProductName = "Chai",
            PricePerUnit = 18,
            Quantity = 2
        }
    }
};

session.Store(order);
Console.WriteLine("New order ID: " + order.Id);

session.SaveChanges();

// Load, change, delete
using var loadSession = store.OpenSession();

var loaded = loadSession.Load<Order>("orders/1-A");
Console.WriteLine("Loaded: " + loaded.Id + ", shipped to " + loaded.ShipTo.City);

var loadedAgain = loadSession.Load<Order>("orders/1-A");
Console.WriteLine("Requests to server: " + loadSession.Advanced.NumberOfRequests);

loaded.Freight = 50;
loadSession.SaveChanges();
Console.WriteLine("Freight changed to 50");

loadSession.Delete(order.Id);
loadSession.SaveChanges();
Console.WriteLine("Deleted: " + order.Id);

// Query
using var querySession = store.OpenSession();

var germanOrders = querySession.Query<Order>()
    .Where(o => o.ShipTo.Country == "Germany")
    .ToList();

Console.WriteLine("Orders shipped to Germany: " + germanOrders.Count);

foreach (var o in germanOrders.Take(5))
{
    Console.WriteLine(o.Id + " -> " + o.ShipTo.City);
}
