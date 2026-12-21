# Contributing to Agent Fleet Console

Thanks for your interest in improving Agent Fleet Console! Whether it's a bug report, a new fleet/task-domain feature, a doc fix or a translation, contributions are welcome.

## Ways to contribute

- **Report a bug** — open an issue with reproduction steps, expected vs actual behavior, and your environment (JDK / Node / MySQL versions).
- **Suggest a feature** — describe the use case first, then the proposed solution. Orchestration, cost-governance and observability ideas are especially welcome.
- **Improve docs** — typos, unclear setup steps, better screenshots all count.
- **Submit code** — bug fixes, tests, new list-page fields, extra demo data.

## Development setup

```bash
# Backend
cd agent_fleet_console-server
mvn clean package -DskipTests
mvn spring-boot:run          # :8142

# Frontend (another terminal)
cd agent_fleet_console-web
npm install
npm run dev                  # :9042, proxy -> :8142
```

Database bootstrap steps are in [README.md](README.md#-quick-start). Demo login is automatic in the browser; for API calls use `POST /auth/demo-login` and send the returned token as `Authorization: Bearer <token>`.

## Pull request checklist

- [ ] `mvn test` passes (backend changes)
- [ ] `npm run build` passes (frontend changes)
- [ ] New tables are added to `docs/design/agentfleet_tables.json`, `db/init_tables.sql` and the matching generated layers
- [ ] Menu / route changes are reflected in both `db/init_menu.sql` and `src/router/gen-routes.js`
- [ ] Commit message follows `type: short description` (e.g. `fix: correct task dispatch checkpoint`)

## Code style

- Java: 4-space indent, no wildcard imports, keep generated layer boundaries (controller / service / mapper / entity / dto / vo).
- Vue: 2-space indent, single quotes, keep pages consistent with other generated list pages.
- SQL: lowercase keywords, explicit column lists.

## License

By contributing, you agree that your contributions will be licensed under the [MIT License](LICENSE).
