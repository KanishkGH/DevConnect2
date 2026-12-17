# DevConnect | Group A

Spring Boot Lab 01. This version of the [Group A starter](https://github.com/ayushsharmasst/DevConnect-2) returns summaries for directory searches and full details for individual records.

## Run locally

Use JDK 17 or later and PostgreSQL. In psql, create a database owned by the application role. Skip the first two commands if you already have this role.

```sql
CREATE ROLE devconnect_a LOGIN;
\password devconnect_a
CREATE DATABASE devconnect_copy OWNER devconnect_a;
```

Open PowerShell in this folder. The first two variables show the defaults. Set DB_PASSWORD at the prompt.

```powershell
$env:DB_URL = 'jdbc:postgresql://localhost:5432/devconnect_copy'
$env:DB_USERNAME = 'devconnect_a'
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host 'Database password' -AsSecureString)).Password
.\mvnw.cmd spring-boot:run
```

Check [health](http://localhost:8080/health). Hibernate creates the tables on first startup. Stop the application with Ctrl+C and run `.\mvnw.cmd test` in the same shell to check the Spring context.

## Try a project with two developers

1. After startup, connect with `psql -h localhost -U devconnect_a -d devconnect_copy`. Add a skill once and note the returned ID.

   ```sql
   INSERT INTO skills (name, category) VALUES ('Java', 'Language') RETURNING skill_id;
   ```

2. Import [DevConnect.postman_collection.json](DevConnect.postman_collection.json). Set `skillId` to the returned number.
3. Run the three folders in order. The first saves two developer IDs. The second creates and updates a project. The third looks it up through its owner and contributor.

## API

Base URL `http://localhost:8080/api/v1`. Send JSON for writes. GET uses only the path and query string.

| Operation | Method | Path |
| --- | --- | --- |
| List or create | GET or POST | `/developers`, `/projects` |
| Read, replace or edit | GET, PUT or PATCH | `/developers/{id}`, `/projects/{id}` |
| Find by skill | GET | `/developers/search?skill=Java`, `/projects/search?skill=Java` |
| Find owned and joined projects | GET | `/projects/developers/{id}` |

Skill searches match whole names ignoring case. Each record appears once. Lists use alphabetical order by developer name or project title. An empty result returns `[]`.

### Developer fields

- POST and PUT require `name`, `email`, `phoneNumber` and `bio`. Optional fields are `githubUrl`, `linkedInUrl`, `yearsOfExperience` and `skillIds`.
- A summary contains `id`, `name`, `yearsOfExperience` and `skillIds`.
- Details add `email`, `bio`, `githubUrl`, `linkedInUrl`, `activeProjectCount`, `createdAt` and `updatedAt`. The count covers owned projects. Phone numbers are input only.

### Project fields

- POST and PUT require `projectTitle`, `description` and `ownerId`. Optional fields are `githubUrl`, `skillIds` and `memberIds`.
- A summary contains `projectId`, `projectTitle`, `ownerId`, `ownerName` and `memberCount`. The count covers explicit memberships.
- Details contain all six request fields plus `projectId` and `createdAt`. New members join as contributors. Retained members keep their role and join date.

### Updates and responses

The server assigns IDs and timestamps. Related IDs must exist. Use numbers for IDs, arrays for skill and member IDs, strings for phone numbers and numbers for experience.

PUT clears omitted optional fields and resets omitted arrays to empty. PATCH ignores omitted fields and explicit nulls. A supplied array replaces the old one. Send `[]` to clear it.

POST returns 201. Other successes return 200. Missing required fields return 400. Unknown records and missing references return 404. Duplicate emails, phone numbers and repeated project members return 409.

## Checks

Tested both modules over HTTP with temporary PostgreSQL 17. Checked create, list, detail, replacement, partial edits, unchanged fields, skill matches, empty searches, ownership, membership, duplicate joins, missing IDs, conflicts and rollback after a failed update. Checked summary and detail fields separately.

After an application restart, the project and both developer records matched their previous responses. The Maven context test passed. An HTTP client replayed all 22 collection requests and checked their statuses. Postman scripts were not run in the Postman desktop app. No required endpoints are incomplete.
