## Your First Database

With RavenDB running, let's put some data in it. In this video, we create a database, fill it with sample data, and run our first query, all in Studio, without writing a single line of code.

### Step 1: Create a database

1. Open Studio and go to the **Databases** view.
2. Click **New database** and give it a name, for example `Northwind`.
3. Click **Quick Create**. It uses the default settings.

Need more control? Go through the setup step by step instead. In the sharding step, you can set the **replication factor** (how many nodes keep a copy of the database), and in the next step, the **data directory**.

### Step 2: Load sample data

1. Go to **Tasks → Create Sample Data** and click **Create sample data**.
2. RavenDB fills the database with Northwind, a classic dataset of orders, products, companies, and employees.
3. Click **Documents**. On the left, you'll see the collections: Categories, Companies, Employees, Orders, Products, Regions, Shippers, and Suppliers.

### Step 3: Explore documents and collections

- **Each document is JSON.** Open a product: it has a name, a price per unit, units in stock and on order, and whether it's discontinued.
- **Documents point to each other by ID.** The product's `Supplier` and `Category` fields hold only IDs, such as `suppliers/1-A`, not the whole supplier.
- **Each document has a unique ID**, such as `orders/1-A`: the collection name, a number, and a node tag.
- **Collections** group documents of the same kind, such as Orders or Products.
- **Data that belongs together lives together.** Open an order: its order lines live inside the order itself, with no separate table.
- **Metadata** keeps information about the document, such as its collection.
- **No schema to define first.** Documents in the same collection don't have to share the same structure.

### Step 4: Run your first query

1. Go to **Indexes → Query**.
2. Type this RQL (Raven Query Language) query:

   ```
   from Orders where ShipTo.Country = "Germany"
   ```

3. Click the run button. You get all orders shipped to Germany.

### Step 5: See the auto-index

In RavenDB, every query uses an index. We didn't create one, so RavenDB created it for us. Right above the results, Studio shows which index answered the query. Go to the list of indexes, and you'll find:

```
Auto/Orders/ByShipTo.Country
```

The next time you run a similar query, RavenDB uses this index straight away.

### Recap

We created a database with Quick Create, loaded the Northwind sample data, explored collections and JSON documents, ran our first RQL query, and saw the auto-index RavenDB created for it. Your first database is ready.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L08-Your-First-Database
```

### Learn more

- [RavenDB documentation: Create Sample Data](https://docs.ravendb.net/studio/database/tasks/create-sample-data)
- [Northwind sample data and classes](https://docs.ravendb.net/start/about-examples#northwind-classes)
