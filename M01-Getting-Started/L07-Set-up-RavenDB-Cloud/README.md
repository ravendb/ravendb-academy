## Set up RavenDB Cloud

RavenDB Cloud is a fully managed service: it runs RavenDB for you on AWS, Microsoft Azure, or Google Cloud. It takes care of the servers, upgrades, and backups, and you get a database ready to use. You can start with a **free instance**, meant for experiments and evaluation: one per account, on a single node.

### Step 1: Configure your free instance

1. Go to [cloud.ravendb.net](https://cloud.ravendb.net) and click **Start for free**.
2. Pick the provider. The free instance runs on **Amazon Web Services**, so that's what we pick. Paid plans can also run on Microsoft Azure or Google Cloud.
3. Choose a region close to you or your users, so your database responds quickly.
4. Choose the **Free** tier. The summary shows what you get: 2 vCPUs, 0.5 GB of RAM, a single node, and 10 GB of storage.
5. Click **Start**.

### Step 2: Sign up

1. Enter your email address and sign up.
2. RavenDB Cloud sends you an email with a login link. Open your inbox and click it.
3. You're in the RavenDB Cloud dashboard. Your new product appears in the **Products** tab. Provisioning takes a few minutes; when it's ready, it's marked as **Active**.

### Step 3: Connect with a client certificate

Your cloud instance is **secured from the start**. There is no unsecured mode. Instead of passwords or API keys, RavenDB uses client certificates to authenticate, so that's how you access it.

1. Download the certificate package from the RavenDB Cloud portal.
2. Install the certificate on your machine, so your browser can use it.
3. Open Studio using the link in the portal.
4. When the browser asks for a certificate, choose the one you've just installed.

Your RavenDB is now running in the cloud.

If your team prefers to sign in with an identity provider it already uses, like Google, Microsoft, or GitHub, RavenDB also supports single sign-on (SSO) as a commercial feature.

### Cloud or self-hosted?

If you don't want to manage servers, RavenDB Cloud is the easiest way. If you need RavenDB on your own infrastructure, run it yourself. The database is the same either way.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L07-Set-up-RavenDB-Cloud
```

### Learn more

- [RavenDB Cloud](https://cloud.ravendb.net)
- [RavenDB Cloud documentation](https://docs.ravendb.net/cloud/cloud-overview)
