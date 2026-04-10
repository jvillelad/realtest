# KNOX Premium Polyglot Lab

Monorepo de laboratorio para validar KNOX con hallazgos de múltiples ecosistemas:

- Go
- Python (Poetry)
- Java (Maven)
- Node.js (npm)
- Docker / Compose / Terraform / Kubernetes
- GitHub Actions

## Objetivo

Este repositorio **no es para producción**. Está diseñado para evaluar:

1. Detección SAST multi-lenguaje
2. Detección SCA a partir de manifests y lockfiles
3. Detección de secretos
4. Misconfiguraciones IaC / contenedores
5. Comportamiento ante patrones ambiguos o probables falsos positivos
6. Agrupación, priorización, deduplicación y scoring en KNOX

## Qué incluye

- Hallazgos de severidad variada
- Patrones controlados que suelen disparar reglas ruidosas
- Casos que deberían clasificarse como **probables falsos positivos**
- Casos que parecen vulnerables pero están sanitizados o encapsulados

## Estructura

- `go-service/` — API mínima en Go
- `python-service/` — servicio Flask simulado con Poetry
- `java-service/` — API Spring Boot simple con Maven
- `node-service/` — API Express pequeña con npm
- `infra/` — Docker, Compose, Terraform y Kubernetes
- `docs/expected-findings.md` — mapa de findings esperados
- `docs/fp-validation-matrix.md` — matriz TP/FP para validar KNOX

## Nota

Los lockfiles y manifests están incluidos para facilitar parsing, inventario y correlación. Algunos ejemplos están intencionalmente desalineados o son simplificados para laboratorio.
