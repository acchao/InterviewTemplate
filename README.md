# Interview Template

An Android starter project used as a coding-interview scaffold. It boots straight
into a Jetpack Compose UI with dependency injection and networking already wired
up, so an interview can focus on the actual problem instead of project setup.

> **Authorship.** The template was originally written by **Andrew Chao**. It was
> updated in **July 2026** by **Claude** (Anthropic's Claude Code) — dependencies
> modernized and the scaffold-tier branch structure below added — and again in
> **December 2026**, when the build moved to AGP 9 and KSP.

## Stack

- **Language / build:** Kotlin 2.4, AGP 9.5 (built-in Kotlin), Gradle 9.9, Java 17
- **SDK:** `compileSdk` 37.2 / `targetSdk` 37 (Android 17), `minSdk` 27
- **UI:** Jetpack Compose (Material 3), Navigation 3
- **DI:** Hilt, processed with KSP
- **Networking / serialization:** Retrofit 3, Jackson, kotlinx-serialization
- **Other:** DataStore, Coil 3

Kotlin is held at 2.4.x on purpose: Hilt 2.61 cannot read Kotlin 2.5 metadata
yet, so bumping Kotlin before Hilt breaks the build.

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

Each tier branch also ships an `AGENTS.md` (plus a one-line `CLAUDE.md` that
imports it) describing that tier's layout, commands, and conventions, for
interviews where an AI coding assistant is allowed. Delete both files from an
export if the interview is not AI-assisted.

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
ever existed. The script works from a fresh clone: if there is no local
`scaffold/<tier>` branch it exports `origin/scaffold/<tier>`.

## Building

```bash
./gradlew :app:assembleDebug
```

Requires JDK 17 or newer and an Android SDK with platform 37.2 (Android 17 QPR2),
found through `ANDROID_HOME` or a `local.properties` pointing at it
(`sdk.dir=...`). Gradle downloads the platform on first build if the SDK licenses
are accepted. `local.properties` is git-ignored and is not part of any export.
