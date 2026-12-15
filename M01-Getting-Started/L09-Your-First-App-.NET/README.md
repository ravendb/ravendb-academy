## Your First App: .NET

In this video, we build a small .NET console app that connects to RavenDB, stores a document, loads it back, changes it, deletes it, and runs a query. We use the Northwind sample database. If you don't have it yet, create it in Studio: **Tasks → Create Sample Data** (see the video *[Your First Database](../L08-Your-First-Database)*).

The complete, ready-to-run sample is in [NorthwindApp](NorthwindApp).

### Prerequisites

- **.NET SDK**: the RavenDB client works with .NET 8 or newer. We recommend a current long-term support version, such as .NET 10. Check with `dotnet --version`.
- **A running RavenDB server**: Studio should open in your browser at `http://localhost:8080`.

### Step 1: Create the project

Open a terminal, go to the folder where you want your app to live, and run:

```bash
dotnet new console -n NorthwindApp
cd NorthwindApp
```

This creates a new console app in a folder called `NorthwindApp`.

### Step 2: Add the RavenDB client

The client is the [RavenDB.Client](https://www.nuget.org/packages/RavenDB.Client) package from NuGet. Add it with one command:

```bash
dotnet add package RavenDB.Client
```

To make sure everything works, run:

```bash
dotnet run
```

You should see `Hello, World!`.

Prefer Visual Studio? Right-click the project in Solution Explorer, choose **Manage NuGet Packages**, search for `RavenDB.Client` on the **Browse** tab, and click **Install**.

### Step 3: Add the Northwind classes

You don't have to write the Northwind classes by hand: copy them from the [Northwind Classes section of the RavenDB documentation](https://docs.ravendb.net/start/about-examples#northwind-classes). Create a new file called `Northwind.cs` next to `Program.cs`, and paste the classes into it. The same file is in the [sample](NorthwindApp/Northwind.cs).

Add this line at the very top of `Northwind.cs` to avoid nullable warnings:

```csharp
#nullable disable
```

Don't paste the classes into `Program.cs`: with top-level statements, classes must come after the code, so a separate file is cleaner.

### Step 4: Create the DocumentStore

Everything starts with a **DocumentStore**. It knows the address of your server and the name of the database, and it manages connections for you. Here's the important part: **create it once and share it across your whole application**. Creating it is expensive, and it's safe to use from many threads at once. Creating a new store for every request is one of the most common mistakes. In this small console app, one variable at the top of the file is enough. In a real app, create the store once at startup and keep it in one shared place, such as a singleton.

Replace the contents of `Program.cs` with:

```csharp
using Raven.Client.Documents;

var store = new DocumentStore
{
    Urls = new[] { "http://localhost:8080" },
    Database = "Northwind"
}.Initialize();
```

We give the store the server URL and the database name, then call `Initialize`. In the next steps, add each new piece of code **below** this one.

### Step 5: Store a document

To work with documents, open a **session**. A session is the opposite of the store: it's short-lived, and you open a new one for each unit of work. Add:

```csharp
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
```

`Store` gives the order an ID right away, for example `orders/831-A`, but nothing is sent to the server yet. The session collects your changes, and `SaveChanges` sends everything in one transaction. Call it once, at the end of your work, not inside a loop.

Notice that `Company`, `Employee`, and `Product` are just document IDs. That's how documents point to each other in RavenDB.

### Step 6: Load, change, and delete

Add:

```csharp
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
```

- **Load** is the fastest way to get a document when you know its ID. Loading the same document again in the same session doesn't go back to the server, so you'll see `Requests to server: 1`.
- **Change tracking:** change a loaded document and call `SaveChanges`. There's no update method; the session sends only what changed.
- **Delete** works the same way: `Delete` with the ID or the entity, then `SaveChanges`. Here we delete the order created in Step 5.

### Step 7: Query

Add:

```csharp
using var querySession = store.OpenSession();

var germanOrders = querySession.Query<Order>()
    .Where(o => o.ShipTo.Country == "Germany")
    .ToList();

Console.WriteLine("Orders shipped to Germany: " + germanOrders.Count);
```

When you don't know the ID, you query. We query with LINQ, the way you know from .NET. RavenDB translates the expression into RQL and runs it on the server. Every query is answered by an index, and RavenDB creates one automatically if needed.

### Step 8: Run it

```bash
dotnet run
```

You should see something like this (your IDs and numbers may differ):

```
New order ID: orders/831-A
Loaded: orders/1-A, shipped to Reims
Requests to server: 1
Freight changed to 50
Deleted: orders/831-A
Orders shipped to Germany: 122
```

In Studio, open `orders/1-A` to see the new freight value, and check **Indexes** for the automatic index created by the query.

### Complete Program.cs

See [NorthwindApp/Program.cs](NorthwindApp/Program.cs) for the complete file.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L09-Your-First-App-.NET
```

### Learn more

- [Creating a Document Store](https://docs.ravendb.net/client-api/creating-document-store)
- [Northwind Classes](https://docs.ravendb.net/start/about-examples#northwind-classes)
- [Getting Started](https://docs.ravendb.net/start/getting-started)
