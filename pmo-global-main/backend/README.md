# Backend Overview

## Observability
Metrics (Micrometer / Actuator):
- auth.login.success / auth.login.failure / auth.login.timer
- exam.start.count / exam.start.timer / exam.submit.count / exam.submit.timer / exam.expire.count / exam.expire.timer
- certifications.list.requests / certifications.list.cache.miss / certifications.list.cache.hit

## Caching
Using Caffeine (`certifications_public`) for first page of public certifications (10 min TTL, max 200 entries). Cache hit/miss metrics exposed.

## Rate Limiting
In-memory sliding window; limits configuráveis em `application.yml` (chave `rate-limit.*`). Cobertos: login, forgot password, refresh token. Fácil extender para verify-email.

## Logging
Correlation ID: `X-Correlation-Id` (gerado se ausente). Dev: pattern logs. Outros perfis: JSON (logstash). MDC: correlationId, userId.

## Tracing
OpenTelemetry em produção (OTLP → collector). Spans enriquecidos via `TracingEnrichmentFilter` com `correlation.id`, `user.id`, `http.method`, `http.route`.

## Resiliência
`MailService` protegido por Resilience4j (circuit breaker, retry, time limiter) com fallback de log.

## Security Headers
Added baseline headers (CSP, X-Frame-Options, Referrer-Policy, etc.) via `SecurityHeadersFilter`.

## Legacy Model Migration
Perguntas migradas de campos JSON (choices_json, correct_answer) para tabela relacional `question_choices`. Campos e código legados removidos (migr. V6). Criar/editar perguntas agora exige apenas lista de choices com `correct` boolean.

## Next Steps (Suggested)
1. Integration & unit tests (Auth, Exam, Cache, Mail fallback)
2. Histogram buckets customizados e dashboards
3. Sanitização adicional de logs (mascarar emails)
4. Hardening de CSP conforme frontend assets
# Certification Portal Backend (Spring Boot)

Skeleton backend with Auth endpoints (register, login) using JWT (generation only for now) and H2 in-memory DB.

## Run

mvn spring-boot:run

## Next
- Implement JWT filter & security context
- Entities: Certification, Question, ExamTemplate, Session, Attempt, Certificate
- CRUD + pagination
- Admin role restrictions
- Integration with frontend API contract
