# Saakshya

**AI-powered Field Task Reality Check Copilot — Capture. Verify. Validate. Escalate.**

Saakshya is an Android-first field-work assistant prototype for guided task execution and evidence-backed review. It is designed to adapt to an organizer-provided task pack; the included equipment-check scenario is explicitly provisional demo data, not an official EY task.

## Current MVP
- Native Android app using Kotlin and Jetpack Compose.
- Dashboard, task checklist, evidence capture entry points, issue visibility, and review summary.
- Local in-memory workflow state for the first milestone.
- Configurable demo checklist in source; no fabricated inspection results.
- Hindi/Hinglish-ready interface labels and voice-capture placeholder.

## Repository layout
- `android/` — Android Studio project.
- `backend/` — FastAPI service scaffold (next milestone).

## Run the Android app
1. Install Android Studio (latest stable) and Android SDK Platform 35.
2. Open the `android` folder in Android Studio.
3. Allow Gradle sync to finish.
4. Run the `app` configuration on an emulator (API 26+) or Android device.

If Android Studio asks to install a missing SDK/build component, accept the prompt.

## Important prototype boundaries
- The sample equipment IDs and checklist are illustrative only.
- A green UI state means a worker marked a step complete; it is **not** an engineering or safety certification.
- OCR, speech recognition, backend persistence, evidence hashing, and PDF dossier generation are planned follow-up milestones and are not represented as complete in this starter.

## Next milestones
1. Device camera and speech capture with explicit user review.
2. Evidence-to-field linking, image quality checks, and deterministic validation.
3. FastAPI persistence, offline sync, supervisor review, and PDF dossier export.
4. Evaluation with noisy audio, code-mixed speech, blurred images, and contradictory evidence.
