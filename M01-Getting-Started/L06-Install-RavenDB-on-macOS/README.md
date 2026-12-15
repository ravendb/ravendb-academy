## Install RavenDB on macOS

macOS is supported for development, so it's a great place to build and test your application. For production, run RavenDB on Linux, Windows, or in the cloud.

### Prerequisites

- A **Developer license** (see the video *[Get Your Dev License](../L02-Get-Your-Dev-License)*), or generate one in the setup wizard.

### Step 1: Download and extract

1. Go to [ravendb.net/download](https://ravendb.net/download).
2. Choose **macOS**.
3. Pick the build that matches your Mac: **Apple Silicon** for M-series chips, or **x64** for older Intel Macs.
4. Extract the archive.

### Step 2: Remove the quarantine attribute

Files downloaded from the internet are marked as quarantined, and macOS may refuse to run them. Remove that mark with the `xattr` command.

1. Go to the folder where you extracted RavenDB and check whether it has the quarantine attribute:

   ```bash
   xattr .
   ```

   You'll see `com.apple.quarantine` in the output. This is the "downloaded from the internet" flag.
2. Remove it:

   ```bash
   xattr -dr com.apple.quarantine .
   ```

   `-d` deletes the attribute, and `-r` applies it to every file inside the folder.
3. Check the folder again. This time nothing is printed, which means the flag is gone.

### Step 3: Run RavenDB and go through the setup wizard

Run the `run.sh` script:

```bash
./run.sh
```

Once the server starts, the setup wizard opens in your browser.

1. Accept the license agreement and click **Continue**.
2. Choose **Set up new cluster**.
3. Paste your Developer license. Don't have one? Click **Generate license**, fill in the form, and enter the license you get by email.
4. Choose the setup mode. For local development on your own machine, the unsecured setup (**Don't use certificate**) is enough. For anything else, use a secured setup with certificates.
5. Create your node and click **Save**.
6. **Additional settings** are optional. Leave *Experimental features* and *Configure advanced options* (data and logs directories, indexing engine) off, and click **Continue**. If you're not sure what to pick, it's safe to keep the defaults.
7. Check the **summary** (security mode, license, node and ports, additional settings) and click **Finish**.
8. The wizard confirms that your node is configured and shows the address of your new server. Click **Restart server**. After a few seconds, RavenDB restarts and opens Studio.

**Note:** unsecured mode is for local use only. To reach RavenDB from another machine, use the secured setup and make sure your firewall allows the connection.

### Prefer Docker?

If you already use Docker on your Mac, you can skip all of this and run RavenDB in a container. See the video *[Run RavenDB in Docker](../L03-Run-RavenDB-in-Docker)*.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L06-Install-RavenDB-on-macOS
```

### Learn more

- [Download RavenDB](https://ravendb.net/download)
- [RavenDB documentation: Setup Wizard](https://docs.ravendb.net/start/installation/setup-wizard)
