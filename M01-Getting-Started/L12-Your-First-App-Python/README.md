## Your First App: Python

In this video, we build a small Python app that connects to RavenDB, stores a document, loads it back, changes it, deletes it, and runs a query. We use the Northwind sample database. If you don't have it yet, create it in Studio: **Tasks → Create Sample Data** (see the video *[Your First Database](../L08-Your-First-Database)*).

The complete, ready-to-run sample is in [NorthwindPythonApp](NorthwindPythonApp).

### Prerequisites

- **Python**: the RavenDB client works with Python 3.9 or newer; we recommend a current version. It comes with pip. Check with `python --version`.
- **A running RavenDB server**: Studio should open in your browser at `http://localhost:8080`.

### Step 1: Create the project and add the client

Open a terminal, go to the folder where you want your app to live, and run:

```bash
mkdir NorthwindPythonApp
cd NorthwindPythonApp
echo "ravendb>=7.2" > requirements.txt
pip install -r requirements.txt
```

The client is the [ravendb](https://pypi.org/project/ravendb/) package from PyPI, listed in `requirements.txt`. If you use virtual environments, create and activate one before `pip install`.

> **Optional: `pip` is not recognized?** On Windows, Python is sometimes installed without its `Scripts` folder on the PATH, so the terminal can't find the `pip` command. You don't need to fix the PATH. Run pip through Python instead:
>
> ```bash
> python -m pip install -r requirements.txt
> ```
>
> `py -m pip install -r requirements.txt` works too.

Now open the project in VS Code (the dot means the current folder):

```bash
code .
```

### Step 2: Create the DocumentStore

Create a new file called `app.py`.

Everything starts with a **DocumentStore**. It knows the address of your server and the name of the database, and it manages connections for you. Here's the important part: **create it once and share it across your whole application**. Creating it is expensive, and it's safe to use from many threads at once. Creating a new store for every request is one of the most common mistakes. In this small app, one variable at the top of the file is enough. In a real app, create the store once at startup and keep it in one shared module.

Add this to `app.py`:

```python
from datetime import datetime
from ravendb import DocumentStore


class Order:
    def __init__(self, **fields):
        self.__dict__.update(fields)

    @classmethod
    def from_json(cls, json_dict):
        return cls(Id=None, **json_dict)


store = DocumentStore(urls=["http://localhost:8080"], database="Northwind")
store.initialize()
print("Store ready for database: " + store.database)
```

- **The tiny Order class** has no fields of its own. It keeps whatever fields the document has, so when we save a document, nothing gets lost. RavenDB uses the class name to decide which collection a document goes to: an `Order` goes to the `Orders` collection.
- **The `from_json` method** tells the client how to turn a document from the server into an `Order`. Without it, the Python client converts field names to snake_case (`ShipTo` would become `ship_to`) and doesn't fill in the `Id` property. With it, field names stay exactly as they are in the Northwind documents, like `ShipTo` and `Company`, and `Id` is set to the document ID when you load it.

In the next steps, add each new piece of code **below** the previous one.

### Step 3: Store a document

To work with documents, open a **session**. A session is the opposite of the store: it's short-lived, and you open a new one for each unit of work. A `with` block closes it automatically. Add:

```python
with store.open_session() as session:
    order = Order(
        Company="companies/1-A",
        Employee="employees/1-A",
        OrderedAt=datetime.now(),
        Lines=[
            {"Product": "products/1-A", "ProductName": "Chai", "PricePerUnit": 18, "Quantity": 2}
        ],
    )

    session.store(order)
    print("New order ID: " + order.Id)

    session.save_changes()
    new_order_id = order.Id
```

`store` gives the order an ID right away, for example `orders/831-A`, but nothing is sent to the server yet. The session collects your changes, and `save_changes` sends everything in one transaction. Call it once, at the end of your work, not inside a loop.

Notice that `Company`, `Employee`, and `Product` are just document IDs. That's how documents point to each other. And the order lines live inside the order, in the same document. In a relational database, these would be separate tables.

### Step 4: Load, change, and delete

Add:

```python
with store.open_session() as session:
    loaded = session.load("orders/1-A", Order)
    print("Loaded: " + loaded.Id + ", shipped to " + loaded.ShipTo["City"])

    loaded_again = session.load("orders/1-A", Order)

    loaded.Freight = 50
    session.save_changes()
    print("Freight changed to 50")

    session.delete(new_order_id)
    session.save_changes()
    print("Deleted: " + new_order_id)
```

- **load** is the fastest way to get a document when you know its ID. Loading the same document again in the same session doesn't go back to the server.
- **Change tracking:** change a loaded document and call `save_changes`. There's no update method; the session sends only what changed.
- **delete** works the same way: `delete` with the ID or the entity, then `save_changes`. Here we delete the order created in Step 3.

### Step 5: Query

Add:

```python
with store.open_session() as session:
    german_orders = list(
        session.query(object_type=Order).where_equals("ShipTo.Country", "Germany")
    )

    print("Orders shipped to Germany: " + str(len(german_orders)))

store.close()
```

When you don't know the ID, you query. We query by type, add a condition with `where_equals`, and turn the results into a list. RavenDB translates the query into RQL and runs it on the server. Every query is answered by an index, and RavenDB creates one automatically if needed.

At the end, `store.close()` shuts the store down. In a real app, you'd do that once, when the application shuts down.

### Step 6: Run it

```bash
python app.py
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

### Complete app.py

See [NorthwindPythonApp/app.py](NorthwindPythonApp/app.py) for the complete file.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L12-Your-First-App-Python
```

### Learn more

- [Creating a Document Store](https://docs.ravendb.net/client-api/creating-document-store)
- [Getting Started](https://docs.ravendb.net/start/getting-started)
- [ravendb on PyPI](https://pypi.org/project/ravendb/)
