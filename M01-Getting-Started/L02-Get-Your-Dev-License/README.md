## Get Your Dev License

To develop a project, or just give RavenDB a try, you need a **Developer license**. It's free and lets you develop and test your application with all RavenDB features, including running a cluster. The Developer license is for development and testing only. Before you go to production, you'll need to upgrade your license.

### How to get it

1. Go to [ravendb.net/download](https://ravendb.net/download).
2. Choose your package: your platform and the RavenDB version.
3. Under **Select a free license**, pick **Developer** (marked as recommended).
4. Accept the terms and conditions and the privacy policy, fill in your details, and claim the license.
5. The license is also sent to your email address, so you don't lose it.

You'll paste the license into the setup wizard when you install RavenDB, or pass it as an environment variable when you run RavenDB in Docker.

### Validity and renewal

- The Developer license is valid for **6 months**.
- To renew it, click **Renew** in Studio. You'll get the renewed license by email; paste it back in.
- You keep the same license ID, just with a fresh expiration date.

### Other licenses

- **Community:** free, for small, less demanding production deployments. Requires a yearly renewal and staying on the latest major version. Includes vector search.
- **Professional and Enterprise:** the commercial tiers.
- **AI:** adds the rest of the AI stack: embeddings generation, GenAI, and AI agents.
- **ISV:** for shipping RavenDB inside your own product.

### Next steps

With your license ready, it's time to run RavenDB. Pick the video that fits you:

- [Run RavenDB in Docker](../L03-Run-RavenDB-in-Docker)
- [Install RavenDB on Windows](../L04-Install-RavenDB-on-Windows)
- [Install RavenDB on Linux](../L05-Install-RavenDB-on-Linux)
- [Install RavenDB on macOS](../L06-Install-RavenDB-on-macOS)
- [Set up RavenDB Cloud](../L07-Set-up-RavenDB-Cloud)

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L02-Get-Your-Dev-License
```

### Learn more

- [Download RavenDB and get a license](https://ravendb.net/download)
- [RavenDB licenses and pricing](https://ravendb.net/buy)
