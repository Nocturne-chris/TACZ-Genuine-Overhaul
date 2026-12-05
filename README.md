# TACZ Genuine Overhaul — Core Mod for Realistic TACZ Mechanics

> Provides realistic mechanics for Minecraft TACZ (Timeless and Classics Zero).

## Project Positioning

- **Self-developed core damage pipeline**, operating independently without relying on any closed-source core mods as runtime prerequisites.
- All values, mappings, multipliers, and injury rules are driven by `config/taczGenuineOverhaul`, requiring no code modifications from users.
- Includes a custom gun pack to demonstrate how to integrate data with the core rules.

## Version Baseline

| Item        | Version |
| ----------- | ------- |
| Minecraft   | 1.20.1  |
| Loader      | Forge   |
| TACZ        | 1.2.0   |

## Documentation Index

### Developer Documentation (`docs/`)

| Document                                          | Content                                                                 |
| ------------------------------------------------- | ----------------------------------------------------------------------- |
| [01-BASELINE.md](docs/01-BASELINE.md)             | Version anchoring, licensing, dependency decisions, and "non-goals" list |
| [02-REFERENCES.md](docs/02-REFERENCES.md)         | Reference mod links, reusable components, and dependency/reference criteria |
| [03-ARCHITECTURE.md](docs/03-ARCHITECTURE.md)     | Damage pipeline design, event entry points, and project package structure |
| [04-CONFIG-SYSTEM.md](docs/04-CONFIG-SYSTEM.md)   | Configuration layering, field definitions, loader, hot-reloading, and validation |
| [05-GUNPACK.md](docs/05-GUNPACK.md)               | Custom gun pack specifications, namespaces, and integration process   |
| [06-TESTING.md](docs/06-TESTING.md)               | Unit testing, in-game test matrix, compatibility, and performance       |
| [07-RELEASE.md](docs/07-RELEASE.md)               | README/CHANGELOG requirements and release checklist                     |
| [08-RISKS-TODO.md](docs/08-RISKS-TODO.md)         | Risks, fallback plans, and actionable TODO list                         |

### User Documentation (`docs/user/`)

| Document                                               | Content                                                     |
| ------------------------------------------------------ | ----------------------------------------------------------- |
| [CONFIG-COOKBOOK.md](docs/user/CONFIG-COOKBOOK.md)     | Configuration field quick reference + common modification recipes |
| [GUNPACK-GUIDE.md](docs/user/GUNPACK-GUIDE.md)         | Adding a gun from scratch and integrating it with core rules  |

## Quick Start (Developer)

```bash
git clone https://github.com/Nocturne-chris/TACZ-Genuine-Overhaul.git
cd TACZ-Genuine-Overhaul
./gradlew build
```
