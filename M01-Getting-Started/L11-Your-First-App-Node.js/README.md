## Your First App: Node.js

In this video, we build a small Node.js app that connects to RavenDB, stores a document, loads it back, changes it, deletes it, and runs a query. We use the Northwind sample database. If you don't have it yet, create it in Studio: **Tasks → Create Sample Data** (see the video *[Your First Database](../L08-Your-First-Database)*).

The complete, ready-to-run sample is in [NorthwindNodeApp](NorthwindNodeApp).

### Prerequisites

- **Node.js**: use a current long-term support (LTS) version. It comes with npm. Check with `node -v`.
- **A running RavenDB server**: Studio should open in your browser at `http://localhost:8080`.

### Step 1: Create the project

Open a terminal, go to the folder where you want your app to live, and run:

```bash
mkdir NorthwindNodeApp
cd NorthwindNodeApp
npm init -y
```

`npm init -y` creates a `package.json` file, which describes the project and lists everything it needs. The `-y` flag accepts the default answers.

### Step 2: Add the RavenDB client

The client is the [ravendb](https://www.npmjs.com/package/ravendb) package from npm. Add it with one command:

```bash
npm install ravendb
```

npm downloads the client and adds it to `package.json`.

Now open the project in VS Code (the dot means the current folder):

```bash
code .
```

Using a different editor? Just open the `NorthwindNodeApp` folder in it.

### Step 3: Create the DocumentStore

Create a new file called `app.mjs` in the project folder. The `.mjs` extension tells Node.js to treat the file as a modern JavaScript module, so we can use `import` and top-level `await`.

Everything starts with a **DocumentStore**. It knows the address of your server and the name of the database, and it manages connections for you. Here's the important part: **create it once and share it across your whole application**. Creating it is expensive, and it's safe to use from many parts of your app at once. Creating a new store for every request is one of the most common mistakes. In this small app, one constant at the top of the file is enough. In a real app, create the store once at startup and keep it in one shared module.

Add this to `app.mjs`:

```javascript
import { DocumentStore } from "ravendb";

class Order {
    constructor(fields) {
        Object.assign(this, fields);
    }
}

const store = new DocumentStore("http://localhost:8080", "Northwind");
store.initialize();
console.log("Store ready for database: " + store.database);
```

- **No full classes needed.** In JavaScript, documents can be plain objects. We keep the field names exactly as they are in the Northwind documents, like `ShipTo` and `Company`, and the client reads and writes them as they are. Loaded documents keep all their fields, so saving them doesn't lose any data.
- **The tiny Order class** has no logic. It only copies the fields we give it. RavenDB uses the class name to decide which collection a new document goes to: an `Order` goes to the `Orders` collection.

In the next steps, add each new piece of code **below** the previous one.

### Step 4: Store a document

To work with documents, open a **session**. A session is the opposite of the store: it's short-lived, and you open a new one for each unit of work. Add:

```javascript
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
```

Every call that may talk to the server returns a promise, so we use `await`. `store` gives the order an ID right away, for example `orders/831-A`, but nothing is sent to the server yet. The session collects your changes, and `saveChanges` sends everything in one transaction. Call it once, at the end of your work, not inside a loop.

Notice that `Company`, `Employee`, and `Product` are just document IDs. That's how documents point to each other. And the order lines live inside the order, in the same document. In a relational database, these would be separate tables.

### Step 5: Load, change, and delete

Add:

```javascript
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
```

- **load** is the fastest way to get a document when you know its ID. Loading the same document again in the same session doesn't go back to the server.
- **Change tracking:** change a loaded document and call `saveChanges`. There's no update method; the session sends only what changed.
- **delete** works the same way: `delete` with the ID or the entity, then `saveChanges`. Here we delete the order created in Step 4.

### Step 6: Query

Add:

```javascript
const querySession = store.openSession();

const germanOrders = await querySession.query({ collection: "Orders" })
    .whereEquals("ShipTo.Country", "Germany")
    .all();

console.log("Orders shipped to Germany: " + germanOrders.length);

store.dispose();
```

When you don't know the ID, you query. We tell the session which collection to search, add a condition with `whereEquals`, and call `all` to get the results. RavenDB translates the query into RQL and runs it on the server. Every query is answered by an index, and RavenDB creates one automatically if needed.

At the end, `store.dispose()` shuts the store down so the app can exit. In a real app, you'd do that once, when the application shuts down.

### Step 7: Run it

```bash
node app.mjs
```

You should see something like this (your IDs and numbers may differ):

```
Store ready for database: Northwind
New order ID: orders/831-A
Loaded: orders/1-A, shipped to Reims
Freight changed to 50
Deleted: orders/831-A
Orders shipped to Germany: 122
```

In Studio, open `orders/1-A` to see the new freight value, and check **Indexes** for the automatic index that answered the query, `Auto/Orders/ByShipTo.Country`. Thanks to this index, RavenDB doesn't have to scan every order. It jumps straight to the ones shipped to Germany, so the query stays fast even with millions of documents.

### Complete app.mjs

See [NorthwindNodeApp/app.mjs](NorthwindNodeApp/app.mjs) for the complete file.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L11-Your-First-App-Node.js
```

### Learn more

- [Creating a Document Store](https://docs.ravendb.net/client-api/creating-document-store)
- [Getting Started](https://docs.ravendb.net/start/getting-started)
- [ravendb on npm](https://www.npmjs.com/package/ravendb)
