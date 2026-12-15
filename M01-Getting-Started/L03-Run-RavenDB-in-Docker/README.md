## Run RavenDB in Docker

Docker is the fastest way to get RavenDB running on your machine. There's nothing to install and nothing to clean up afterwards, and it works the same way on Windows, Linux, and macOS.

### Prerequisites

- **Docker** installed and running.
- A **Developer license** (see the video *[Get Your Dev License](../L02-Get-Your-Dev-License)*).

### Step 1: Run the container

One command is enough to start the official `ravendb/ravendb` image:

```bash
docker run -it --rm -p 8080:8080 ravendb/ravendb
```

Port `8080` is HTTP: this is where your application connects and where you open RavenDB Studio, the web interface.

### Step 2: Keep your data

A container is disposable: remove it, and everything inside is gone, including your databases. To keep your data, mount one volume for the data directory and one for `/etc/ravendb`, where the server keeps its configuration:

```
-v ravendb-data:/var/lib/ravendb/data -v ravendb-config:/etc/ravendb
```

Docker creates both volumes the first time you run the container. You can then stop, remove, and recreate the container, and your databases will still be there.

### Step 3: Skip the setup wizard

Add a few environment variables to accept the license agreement, pass in your Developer license, and allow unsecured access on your machine:

```bash
docker run -it --rm -p 8080:8080 \
  -v ravendb-data:/var/lib/ravendb/data \
  -v ravendb-config:/etc/ravendb \
  -e RAVEN_Setup_Mode=None \
  -e RAVEN_License_Eula_Accepted=true \
  -e RAVEN_License='your-license-json' \
  -e RAVEN_Security_UnsecuredAccessAllowed=PrivateNetwork \
  ravendb/ravendb
```

Paste your license key between **single quotes**, so your terminal keeps it in one piece. In PowerShell, write the command on one line or replace the trailing `\` with a backtick (`` ` ``).

Now open [http://localhost:8080](http://localhost:8080) in your browser. Studio opens right away.

**Security note:** unsecured access is fine for local development on your own machine. For anything else, use a secured setup with certificates.

### Optional: Docker Compose

Prefer to keep your setup in a file? Use the ready-to-use [docker-compose.yml](docker-compose.yml) from this folder. Copy `.env.example` to `.env`, paste your Developer license between single quotes, and run:

```bash
docker compose up
```

### Troubleshooting

- **Port 8080 is already in use:** another app or container is using it. Stop it, or map RavenDB to a different port, for example `-p 8081:8080`, and open `http://localhost:8081`.
- **Want it to run in the background?** Replace `-it` with `-d` and add `--name ravendb`. Stop it later with `docker stop ravendb`.

### Get the files for this lesson

You can clone the whole repository the usual way:

```bash
git clone https://github.com/ravendb/ravendb-academy.git
```

Or, if you only want this lesson, use a sparse clone. It downloads just this folder instead of the whole academy (requires Git 2.25 or newer):

```bash
git clone --filter=blob:none --sparse https://github.com/ravendb/ravendb-academy.git
cd ravendb-academy
git sparse-checkout set M01-Getting-Started/L03-Run-RavenDB-in-Docker
```

### Learn more

- [RavenDB documentation: Containers](https://docs.ravendb.net/start/containers/general-guide)
- [ravendb/ravendb on Docker Hub](https://hub.docker.com/r/ravendb/ravendb)
