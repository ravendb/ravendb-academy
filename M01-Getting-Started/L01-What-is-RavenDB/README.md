## What is RavenDB

RavenDB is a multi-model database built for high performance and high availability. Beyond standard document database capabilities, it offers built-in time series, binary attachments, powerful indexing and querying, ETL and queue integrations, data subscriptions, its own clustering, and built-in AI features such as AI agents, vector search, and generative AI. You can run it on-premises or use RavenDB Cloud, a managed service.

### Why RavenDB?

Modern applications often combine a separate database, search engine, cache, message queue, and vector store. Each brings its own setup, failure modes, and synchronization issues. RavenDB consolidates these capabilities into a single, fully transactional database. That makes it a great fit for business applications with complex domains, or for adding AI capabilities without managing extra infrastructure.

### Document database

- **Flexible schema:** a document is an arbitrary JSON object, including nested objects.
- **Unique ID:** every document has one, such as `orders/19-A`, and can be loaded directly by it.
- **ACID transactions** out of the box.

When designing documents, think in aggregates. For example, an order and all of its order lines live in one document and are updated as a single unit, instead of being split across tables.

### Indexing and querying

- Every query is backed by an index: one RavenDB creates automatically, or one you define yourself.
- Indexes can select, combine, or compute fields. Map-reduce indexes keep aggregations, such as order totals per customer, always up to date.
- Indexing runs asynchronously in the background, so writes stay fast no matter how many indexes you have.
- Query with **RQL** (Raven Query Language, similar to SQL) or with your language's native API, such as LINQ in C#. The same engine powers full-text search, spatial queries, and vector search.

### Attachments

Attachments are binary files (images, PDFs, media) stored separately from the JSON document, with server-side deduplication. The document keeps only a lightweight reference. In the cloud, you can offload attachments to Azure Blob Storage or AWS S3 using remote attachment policies.

### Data in, data out

- **ETL (data out):** every created or modified document passes through a JavaScript transformation and is sent to SQL databases, OLAP, Snowflake, or message queues (Kafka, RabbitMQ, Azure Queue Storage, Amazon SQS).
- **Sinks (data in):** Queue Sinks consume messages from Kafka, RabbitMQ, or Azure Service Bus. CDC Sinks stream changes from PostgreSQL, SQL Server, or MySQL/MariaDB and map tables into documents.
- **Data subscriptions:** persistent streams processed by workers in your language of choice.
- **Changes API:** lightweight, real-time notifications.

### Clustering

A single node is a single point of failure. RavenDB has clustering built in: data is replicated across nodes (typically three or more), so if one goes down, clients switch to another. You can also deploy it on Kubernetes with the RavenDB Kubernetes operator.

### AI in RavenDB

- **AI Agents:** defined and hosted inside the database, with a system prompt and the model of your choice. They run in a secure environment with read-only access to selected data, and support human-in-the-loop workflows.
- **Embeddings and vector search:** RavenDB generates embeddings automatically as data changes, and native vector search finds documents by meaning, for example "Italian cuisine".
- **Generative AI tasks:** target a collection, choose what data to send, write a prompt, and define the expected response. RavenDB handles the rest, including processing attachments. Great for summarizing, tagging, and enriching data.

### Next steps

To start building locally, all you need is a free Developer license. Continue with the next video: **[Get Your Dev License](../L02-Get-Your-Dev-License)**.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L01-What-is-RavenDB
```

### Learn more

- [ravendb.net](https://ravendb.net)
- [RavenDB documentation](https://docs.ravendb.net)
