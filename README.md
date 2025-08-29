# Bajaj Finserv Health | Qualifier 1 | JAVA – Spring Boot Auto Submitter

This project implements the exact flow described in the PDF:

1. **On startup**, POST to `.../generateWebhook/JAVA` with your details (name, regNo, email).
2. Receive a **webhook URL** and an **accessToken (JWT)**.
3. Decide which SQL question to solve based on the **last two digits of `regNo`** (odd = Q1, even = Q2).
4. **Compute** the final SQL query (replace the placeholder in `SolverService` with the real solution).
5. **Store** the final query locally in H2 (entity `FinalQueryRecord`).
6. **Submit** the final query to the **webhook URL** using the JWT in the `Authorization` header.

> No controllers are exposed. The entire flow runs automatically on application startup via `StartupRunner`.

---

## Configure

Edit `src/main/resources/application.yml`:

```yaml
app:
  name: "Kartik Kondarapu"
  regNo: "22BCE7670"
  email: "kartikkondarapu@gmail.com"
  # If the server expects 'Bearer <token>', set this:
  authPrefix: "Bearer "
```

## Where to add your real SQL

Open `src/main/java/com/example/bfh/service/SolverService.java` and **replace** the placeholder SQL in `computeFinalQuery(...)` with your actual solution based on your assigned question.

- **Q1** → odd last-two digits of `regNo`
- **Q2** → even last-two digits of `regNo`

If you like, you can also fetch the Google Drive file manually and paste the final SQL here.

## Build & Run

Requires JDK **17+** and Maven.

```bash
mvn -v
mvn clean package
java -jar target/bfh-java-qualifier-0.0.1-SNAPSHOT.jar
```

Logs will show each step (webhook generation, question select, DB save, submit).

## Notes / Assumptions

- Authorization header value is set to the raw token by default. If the server expects `Bearer <token>`, change `app.authPrefix` to `"Bearer "`.  
- If the webhook URL from `generateWebhook` is **missing**, the app falls back to the static `.../testWebhook/JAVA` as shown in the PDF.
- H2 is in-memory and only used to satisfy the “store the result” requirement. You can inspect via a JPA repository or log output.
- No HTTP endpoint is exposed (as required).

## Submission Checklist (as per PDF)

- Public GitHub repo including:
  - **Code**
  - **Final JAR output**
  - **RAW GitHub download link to the JAR**
- Share the repo + JAR link on the form provided in the PDF.
