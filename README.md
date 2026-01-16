# Policy Rules Engine API

Data-driven, auditable policy eligibility service for insurance-style workflows. API-first Spring Boot (Java 21) with rules stored as data and evaluated via a deterministic engine.

## What it does
- POST `/api/policies/evaluate` evaluates an applicant for a given policy type (AUTO, HOME, RENTERS).
- Returns a decision `ELIGIBLE | INELIGIBLE | REVIEW` plus the triggered rules and human-readable messages.
- Rules are externalized in the database (`policy_rules` table) so decisions are auditable and changeable without redeploys.

## Quickstart
1. Ensure Java 21 and Maven are installed.
2. From the project root, run:
   ```bash
   mvn spring-boot:run
   ```
3. Open Swagger UI at `http://localhost:8080/swagger-ui.html`.

## API Contract
Request:
```json
{
  "policyType": "AUTO",
  "applicant": {
    "age": 22,
    "creditScore": 590,
    "accidents": 2,
    "zipCode": "78701"
  }
}
```

Response:
```json
{
  "decision": "REVIEW",
  "triggeredRules": [
    {
      "ruleId": "AUTO_AGE_UNDER_25",
      "severity": "MEDIUM",
      "message": "Drivers under 25 require manual review"
    }
  ]
}
```

## Conflict resolution
- Any `INELIGIBLE` → final `INELIGIBLE`
- Else any `REVIEW` → final `REVIEW`
- Else `ELIGIBLE`

## Dev profile
- Uses in-memory H2 with `data.sql` seeds. H2 console: `/h2-console` (JDBC URL `jdbc:h2:mem:rulesdb`).
- Springdoc OpenAPI at `/api/docs` and Swagger UI at `/swagger-ui.html`.

## Testing
```bash
mvn test
```

## Next steps
- Persist rules in PostgreSQL and add audit columns (createdBy, createdAt, updatedAt).
- Add rule versioning and effective dates.
- Harden expression evaluation and introduce rule publishing workflow.
