# Engineering Workflow

## Branching Strategy
- `main`: stable and release-ready.
- `feature/<name>`: implementation work.
- `hotfix/<name>`: emergency fixes.

## Commit Discipline
- Keep commits small, scoped, and test-backed.
- Prefer one logical change per commit (feature/test/docs).
- Require green CI before merge.

## Pull Request Checklist
- [ ] Unit/integration tests pass locally.
- [ ] `./mvnw clean test` passes in CI.
- [ ] Route config changes include documentation updates.
- [ ] No sensitive values committed.

## Release Flow
1. Merge validated PRs into `main`.
2. Jenkins pipeline builds artifact and runs package stage.
3. Tag release in Git.
4. Deploy in staging, verify health and metrics.
5. Promote to production after sign-off.
