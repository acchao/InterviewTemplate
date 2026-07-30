# Interview Template

An Android starter project used as a coding-interview scaffold. It boots straight
into a Jetpack Compose UI with dependency injection and networking already wired
up, so an interview can focus on the actual problem instead of project setup.

> **Authorship.** The template was originally written by **Andrew Chao**. It was
> updated in **July 2026** by **Claude** (Anthropic's Claude Code) — dependencies
> modernized and the scaffold-tier branch structure below added.

## Stack

- **Language / build:** Kotlin 2.1, AGP 8.9, Gradle 8.11, Java 17
- **SDK:** `compileSdk`/`targetSdk` 36 (Android 16), `minSdk` 27
- **UI:** Jetpack Compose (Material 3), Compose Navigation
- **DI:** Hilt
- **Networking / serialization:** Retrofit, Jackson, kotlinx-serialization
- **Other:** DataStore, Coil, Compose Compiler Gradle plugin (Kotlin 2.x)

## Scaffold tiers (branches)

Different interviews allow different amounts of pre-written code. Each tier lives
on its own branch and is a **self-contained, buildable project** — pick the one
that matches what a given interviewer permits.

| Branch | What's provided | Use when the interviewer... |
| --- | --- | --- |
| `scaffold/minimal` | Bare Compose app. No DI, no networking, no repository. | ...wants you to stand up the architecture from scratch. |
| `scaffold/standard` | Hilt + repository + Retrofit/Jackson wired, but no business logic. | ...lets you skip boilerplate but write all the feature code. |
| `scaffold/full` | Everything in `standard` plus a complete example vertical slice — API + repository + `ViewModel` (StateFlow) + list screen + navigation + a unit test — to pattern-match against. | ...allows a fully worked reference in the repo. |

`main` tracks the modernized reference (equivalent to `scaffold/standard`) and
also carries the tooling below, which the tier branches deliberately omit.

## Handing a single tier to a candidate

Interviewers often want to give a candidate **only** the permitted tier, with no
way to discover the more-scaffolded branches. `scripts/export-scaffold.sh` does
exactly that: it snapshots one branch's tracked files into a brand-new repo with
a single initial commit — **no other branches, no history, and none of this
orchestration tooling** (the script and this overview README are not part of the
tier branches, so they never leak into the export).

```bash
# From inside this repo:
./scripts/export-scaffold.sh standard ~/interview-start
```

This creates `~/interview-start` as a standalone git repository containing only
the `scaffold/standard` files. The candidate cannot tell that `minimal` or `full`
ever existed.

## Building

```bash
./gradlew :app:assembleDebug
```

Requires an Android SDK with API 36 installed and a `local.properties` pointing at
it (`sdk.dir=...`). `local.properties` is git-ignored and is not part of any
export.
