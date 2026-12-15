## Your First App: Java

In this video, we build a small Java console app that connects to RavenDB, stores a document, loads it back, changes it, deletes it, and runs a query. We use the Northwind sample database. If you don't have it yet, create it in Studio: **Tasks → Create Sample Data** (see the video *[Your First Database](../L08-Your-First-Database)*).

The complete, ready-to-run sample is in [NorthwindJavaApp](NorthwindJavaApp).

### Prerequisites

- **Java (JDK)**: the RavenDB client works with Java 8 or newer. We recommend a current long-term support version, such as Java 21. Check with `java -version`.
- **Maven**: check with `mvn -v`.
- **A running RavenDB server**: Studio should open in your browser at `http://localhost:8080`.

### Step 1: Create the project

Open a terminal, go to the folder where you want your app to live, and run:

```bash
mvn archetype:generate "-DgroupId=org.example" "-DartifactId=NorthwindJavaApp" "-DarchetypeArtifactId=maven-archetype-quickstart" "-DinteractiveMode=false"
cd NorthwindJavaApp
```

The quotes around each `-D` argument are needed in PowerShell on Windows. They also work on macOS and Linux.

### Step 2: Add the RavenDB client

Open `pom.xml` and add the client inside `<dependencies>`. Use the latest version from [Maven Central](https://central.sonatype.com/artifact/net.ravendb/ravendb):

```xml
<dependency>
    <groupId>net.ravendb</groupId>
    <artifactId>ravendb</artifactId>
    <version>7.2.6</version>
</dependency>
```

Also set the Java version and file encoding, and add a no-op logger so the client doesn't print logging warnings. The relevant parts of `pom.xml` should look like this:

```xml
<properties>
    <maven.compiler.release>21</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>

<dependencies>
    <dependency>
        <groupId>net.ravendb</groupId>
        <artifactId>ravendb</artifactId>
        <version>7.2.6</version>
    </dependency>
    <dependency>
        <groupId>org.slf4j</groupId>
        <artifactId>slf4j-nop</artifactId>
        <version>1.7.36</version>
    </dependency>
</dependencies>
```

Using Gradle instead? Add this line to the dependencies in `build.gradle`, again with the latest version from Maven Central:

```groovy
implementation 'net.ravendb:ravendb:7.2.6'
```

Check that everything works:

```bash
mvn compile
```

You should see **BUILD SUCCESS**.

### Step 3: Add the document classes

In Java, we need classes for our documents. Create these four files in `src/main/java/org/example/`, next to `App.java`. Each class has a field for every property of the Northwind document, with a getter and a setter. The ready-made files are in the [sample](NorthwindJavaApp/src/main/java/org/example).

**Why all the fields?** When you save a document, RavenDB stores exactly what's in your object. Any field your class doesn't have would be removed from the document. That's why these classes match the Northwind documents field by field.

**Order.java**

```java
package org.example;

import java.util.Date;
import java.util.List;

public class Order {
    private String id;
    private String company;
    private String employee;
    private Date orderedAt;
    private Date requireAt;
    private Date shippedAt;
    private Address shipTo;
    private String shipVia;
    private double freight;
    private List<OrderLine> lines;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getEmployee() { return employee; }
    public void setEmployee(String employee) { this.employee = employee; }
    public Date getOrderedAt() { return orderedAt; }
    public void setOrderedAt(Date orderedAt) { this.orderedAt = orderedAt; }
    public Date getRequireAt() { return requireAt; }
    public void setRequireAt(Date requireAt) { this.requireAt = requireAt; }
    public Date getShippedAt() { return shippedAt; }
    public void setShippedAt(Date shippedAt) { this.shippedAt = shippedAt; }
    public Address getShipTo() { return shipTo; }
    public void setShipTo(Address shipTo) { this.shipTo = shipTo; }
    public String getShipVia() { return shipVia; }
    public void setShipVia(String shipVia) { this.shipVia = shipVia; }
    public double getFreight() { return freight; }
    public void setFreight(double freight) { this.freight = freight; }
    public List<OrderLine> getLines() { return lines; }
    public void setLines(List<OrderLine> lines) { this.lines = lines; }
}
```

**OrderLine.java**

```java
package org.example;

public class OrderLine {
    private String product;
    private String productName;
    private double pricePerUnit;
    private int quantity;
    private double discount;

    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public double getPricePerUnit() { return pricePerUnit; }
    public void setPricePerUnit(double pricePerUnit) { this.pricePerUnit = pricePerUnit; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }
}
```

**Address.java**

```java
package org.example;

public class Address {
    private String line1;
    private String line2;
    private String city;
    private String region;
    private String postalCode;
    private String country;
    private Location location;

    public String getLine1() { return line1; }
    public void setLine1(String line1) { this.line1 = line1; }
    public String getLine2() { return line2; }
    public void setLine2(String line2) { this.line2 = line2; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}
```

**Location.java**

```java
package org.example;

public class Location {
    private double latitude;
    private double longitude;

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
```

Notice that `shipTo` and `lines` live inside the order, in the same document. In a relational database, these would be separate tables. In RavenDB, one order is one document. Fields like `company`, `employee`, and `product` hold IDs of other documents, like `companies/1-A`. That's how documents point to each other.

### Step 4: Write the app

Everything starts with a **DocumentStore**. It knows the address of your server and the name of the database, and it manages connections for you. Here's the important part: **create it once and share it across your whole application**. Creating it is expensive, and it's safe to use from many threads at once. Creating a new store for every request is one of the most common mistakes. In this small console app, one variable in `main` is enough. In a real app, create the store once at startup and keep it in one shared place, such as a singleton.

Replace the contents of `App.java` with:

```java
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
        store.getConventions().getEntityMapper()
                .setPropertyNamingStrategy(new JsonExtensions.DotNetNamingStrategy());
        store.initialize();
        System.out.println("Store ready for database: " + store.getDatabase());

        store.close();
    }
}
```

We give the store the server URL and the database name, then call `initialize`. The line in between matters: the Java client uses camelCase field names by default (`shipTo`), but the Northwind documents use PascalCase (`ShipTo`). `DotNetNamingStrategy` tells the client to read and write PascalCase, so our Java fields match the documents. Set it before `initialize`. At the end, `store.close()` shuts it down so the app can exit. In the next steps, add each new piece of code **above** `store.close();`.

Run it:

```bash
mvn compile exec:java "-Dexec.mainClass=org.example.App"
```

You should see `Store ready for database: Northwind`.

### Step 5: Store a document

To work with documents, open a **session**. A session is the opposite of the store: it's short-lived, and you open a new one for each unit of work. Open it in a `try` block so it's closed automatically. Add above `store.close();`:

```java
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
```

`store` gives the order an ID right away, for example `orders/831-A`, but nothing is sent to the server yet. The session collects your changes, and `saveChanges` sends everything in one transaction. Call it once, at the end of your work, not inside a loop.

### Step 6: Load, change, and delete

Add above `store.close();`:

```java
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
```

- **load** is the fastest way to get a document when you know its ID. Loading the same document again in the same session doesn't go back to the server.
- **Change tracking:** change a loaded document and call `saveChanges`. There's no update method; the session sends only what changed.
- **delete** works the same way: `delete` with the ID or the entity, then `saveChanges`. Here we delete the order created in Step 5.

### Step 7: Query

Add above `store.close();`:

```java
        try (IDocumentSession session = store.openSession()) {
            List<Order> germanOrders = session.query(Order.class)
                    .whereEquals("ShipTo.Country", "Germany")
                    .toList();

            System.out.println("Orders shipped to Germany: " + germanOrders.size());
        }
```

When you don't know the ID, you query. RavenDB translates the query into RQL and runs it on the server. Every query is answered by an index, and RavenDB creates one automatically if needed.

### Step 8: Run it

```bash
mvn compile exec:java "-Dexec.mainClass=org.example.App"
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

In Studio, open `orders/1-A` to see the new freight value, and check **Indexes** for the automatic index created by the query.

### Complete App.java

See [NorthwindJavaApp/src/main/java/org/example/App.java](NorthwindJavaApp/src/main/java/org/example/App.java) for the complete file.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L10-Your-First-App-Java
```

### Learn more

- [Creating a Document Store](https://docs.ravendb.net/client-api/creating-document-store)
- [Getting Started](https://docs.ravendb.net/start/getting-started)
