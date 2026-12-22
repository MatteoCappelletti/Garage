# Garage

REST API made for the complete management of an auto repair garage.

## Quick Start

You only need [Docker Desktop](https://www.docker.com/products/docker-desktop/) installed and **running**. Local Java and PostgreSQL installations are not required.

**1. Clone the repository**

Open your terminal and download the project from the Git repository:

```bash
git clone https://github.com/MatteoCappelletti/Garage.git
cd garage
```

*(If you have already cloned the repository previously, run `git pull` to fetch the latest updates.)*

**2. Create the `.env` file**

Create a `.env` file in the project root based on the `.env.example` file:

On Linux / macOS / Git Bash:

```bash
cp .env.example .env
```

On Windows (PowerShell):

```powershell
Copy-Item .env.example .env
```

Open the newly created `.env` file and replace the example values with your own local credentials and configurations.

* `DB_PASSWORD` is **required** (Docker Compose will refuse to start if it is missing).

**3. Build and start the stack**

Run this command in the project root (where the `docker-compose.yml` file is located) to build the image and start the containers:

```bash
docker compose up -d --build
```

To verify that the containers are up and running:

```bash
docker compose ps
```

To monitor the application logs in real time:

```bash
docker compose logs -f
```

The application is ready when the logs show `Listening on: http://0.0.0.0:8080`.

**4. Stop the stack**

To stop the containers while preserving the database data:

```bash
docker compose down
```

*(Add the `-v` flag only if you also want to remove the volumes and reset the database: `docker compose down -v`)*

## Endpoints

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/owner` | Retrieve all owners |
| `GET` | `/owner/{id}` | Retrieve an owner by ID |
| `POST` | `/owner` | Create a new owner (`OwnerCreateRequest`) |
| `PUT` | `/owner/{id}` | Update an existing owner (`OwnerCreateRequest`) |
| `GET` | `/service` | Retrieve all services |
| `GET` | `/service/{id}` | Retrieve a service by ID |
| `POST` | `/service` | Register a new service (`ServiceCreateRequest`) |
| `PUT` | `/service/{id}` | Update an existing service (`ServiceUpdateRequest`) |
| `GET` | `/service/active` | Retrieve currently active services, or active services on a specific date (`?date=...`) |
| `GET` | `/service/active/export` | Download an Excel (`.xlsx`) file of currently active services |
| `PUT` | `/service/{id}/progress_status` | Advance a service to the next workflow status (`statusUpdateAt` form param) |
| `GET` | `/vehicle` | Retrieve all vehicles |
| `GET` | `/vehicle/{id}` | Retrieve a vehicle by ID |
| `POST` | `/vehicle` | Register a new vehicle (`VehicleCreateRequest`) |
| `PUT` | `/vehicle/{id}` | Update an existing vehicle (`VehicleCreateRequest`) |

## Tech Stack

* Java 21
* Quarkus (`fast-jar` packaging)
* Hibernate ORM with Panache
* PostgreSQL 16 (`postgres:16-alpine`)
* Docker & Docker Compose

## Repository Notes

* Never commit `.env` or temporary export files such as `garage_services.xlsx`.
* Commit `.env.example` with placeholder values so others know which environment variables to configure.
* Keep `pom.xml` and `src/main` included in `.dockerignore` so the Docker build context contains the Maven project.