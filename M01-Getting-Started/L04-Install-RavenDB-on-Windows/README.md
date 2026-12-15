## Install RavenDB on Windows

RavenDB doesn't need an installer on Windows. It ships as a ZIP package that you extract and run, either in a console window or as a Windows service.

### Prerequisites

- **Microsoft Visual C++ Redistributable 2015 or later**: the only prerequisite on Windows.
- A **Developer license** (see the video *[Get Your Dev License](../L02-Get-Your-Dev-License)*), or generate one in the setup wizard.

### Step 1: Download and extract

1. Go to [ravendb.net/download](https://ravendb.net/download).
2. Choose **Windows**, your architecture, the release channel, and the version.
3. If you already have a license, choose **I already have a license**. Then download the package.
4. Extract the ZIP wherever you like.

### Step 2: Choose how to run it

Inside the folder, you'll find two PowerShell scripts:

- `run.ps1` starts the server in a console window. Perfect for trying things out: close the window, and the server stops.
- `setup-as-service.ps1` installs RavenDB as a Windows service, so it starts with the system and runs in the background. Run it from PowerShell **as Administrator**.

### Step 3: Go through the setup wizard

Run `run.ps1`. When the server starts, the setup wizard opens in your browser.

1. Accept the license agreement and click **Continue**.
2. Choose **Set up new cluster**.
3. Paste your Developer license. Don't have one? Click **Generate license**, fill in the form, and enter the license you get by email.
4. Choose the setup mode. For local development on your own machine, the unsecured setup (**Don't use certificate**) is enough. For anything else, use a secured setup with certificates.
5. Create your node and click **Save**.
6. **Additional settings** are optional. Leave *Experimental features* (such as PostgreSQL integration) and *Configure advanced options* (data and logs directories, indexing engine) off, and click **Continue**. If you're not sure what to pick, it's safe to keep the defaults.
7. Check the **summary** (security mode, license, node and ports) and click **Finish**.
8. Click **Restart server**. After a few seconds, RavenDB restarts and opens Studio.

### Troubleshooting

- **PowerShell says the script is not digitally signed:** allow scripts for the current PowerShell window only, then run `run.ps1` again:

  ```powershell
  Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass
  .\run.ps1
  ```

  This setting applies only to this window. When you close it, the policy goes back to normal.
- **Port 8080 is already in use:** choose a different port in the setup wizard.
- **Can't connect from another machine:** unsecured mode is for local use only. Use the secured setup and make sure Windows Firewall allows the connection.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L04-Install-RavenDB-on-Windows
```

### Learn more

- [Download RavenDB](https://ravendb.net/download)
- [RavenDB documentation: Setup Wizard](https://docs.ravendb.net/start/installation/setup-wizard)
