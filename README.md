# Tarea-EPL26

Práctica 5.4 de Git, GitHub, GitFlow y características avanzadas.

Autor: Efrem Pertusa Llopis.

## Flujo de trabajo

- `main`: versiones estables.
- `develop`: integración de características.
- `feature-*`: implementación de cada figura.
- `tests`: pruebas funcionales.

## Verificación

```bash
mvn test
```

El proyecto utiliza un hook `pre-commit` versionado en `.githooks` y un workflow de GitHub Actions en `.github/workflows/ci.yml`.

Proyecto Maven configurado con Java 21 y JUnit 5.
