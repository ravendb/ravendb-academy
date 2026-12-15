## Install RavenDB on Linux

RavenDB gives you two options on Linux: a **DEB package** for Ubuntu and Debian, and a **tar.bz2 archive** for other distributions. Both can run RavenDB as a systemd service.

### Prerequisites

- A **Developer license** (see the video *[Get Your Dev License](../L02-Get-Your-Dev-License)*).

### Option A: DEB package (Ubuntu and Debian)

1. Download the DEB package from [ravendb.net/download](https://ravendb.net/download).
2. Install it with apt (use the name of the file you downloaded):

   ```bash
   sudo apt install ./ravendb_*.deb
   ```

3. The package registers RavenDB as a **systemd service**, so it starts right away and comes back after every reboot.
4. At the end of the installation, you'll see the address of the setup wizard. By default, it's `http://127.0.0.1:53700`.

**Remote server?** Create an SSH tunnel from your own machine, then open `http://localhost:8080`:

```bash
ssh -L 8080:127.0.0.1:53700 user@your-server
```

### Option B: Archive (other distributions)

1. Download the archive and extract it:

   ```bash
   tar -xjf RavenDB-*.tar.bz2
   ```

2. `run.sh` starts the server in your terminal, which is great for a first try.
3. `install-daemon.sh` installs RavenDB as a systemd service.

### Check the server and finish the setup

Check that the server is running:

```bash
sudo systemctl status ravendb
```

Look for **active (running)** in green: RavenDB is up, and because it runs as a service, it starts again after every reboot. Press **Q** to get back to the terminal.

Open the setup wizard in your browser, then:

1. Accept the license agreement.
2. Choose **Set up a new cluster**.
3. Paste your Developer license.
4. Choose the setup mode. For local development, the unsecured setup (**Don't use certificate**) is enough. If the server runs on another machine, or anyone else can reach it, choose a secured setup with certificates.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L05-Install-RavenDB-on-Linux
```

### Learn more

- [Download RavenDB](https://ravendb.net/download)
- [RavenDB documentation: Setup Wizard](https://docs.ravendb.net/start/installation/setup-wizard)
