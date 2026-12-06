---
trigger: glob
globs:
  - "**/*.kt"
  - "**/*.kts"
---
# Android Kotlin & Compose Rules

- Keep files modular and focused (`<= 300` lines where practical); separate domain/state logic from Compose UI rendering.
- Use ViewModels and unidirectional state flow instead of burying business logic inside `LaunchedEffect`.
- Isolate high-frequency sensor, timer, or telemetry streams inside leaf Composables so root UI hosts do not recompose continuously.
- Never add `@SuppressLint`, `@Suppress`, or `TODO()` stubs to silence compiler or lint errors.
- Expose explicit diagnostic status states for USB, Bluetooth, XR, or IPC links.
