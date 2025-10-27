
# Digital Owls TeamCode (FTC-13462)

This module contains **complete Java sources** for TeleOp and Autonomous using JSON path orchestration, sorter-aware indexer, AprilTag vision, scoring logs, and driver-indicated endgame parking.

## How to Use
1. Copy the `TeamCode` folder contents into your FTC SDK Android Studio project (replace existing TeamCode).
2. On the Robot Controller, create `/FIRST/paths/` and copy tuned JSONs there (start with `paths_examples/auto_orchestrate_max_v2.json`).
3. Logs will be written to `/FIRST/logs/` (JSON and CSV).

## OpModes
- **DO — TeleOp Drive (Sorter + Shooter)** — standard driving + intake/shooter/plunger + indexer shortest-arc alignment (LB=GREEN, BACK=PURPLE).
- **DO — Path Tuner (Record JSON)** — micro-step recorder to create JSON paths.
- **DO — Autonomous Orchestrate (JSON)** — loads `auto_orchestrate_max_v2.json`, runs full vision + sorter + scoring + park.

## Tune First
- `Constants.Colors` HSV/proximity thresholds (purple/green).
- `Constants.Indexer` slot servo positions at shooter alignment.
- `Constants.Shooter` power tiers and `Constants.Deflector` range.
- `Constants.Tags` IDs and tag size; adjust camera resolution/exposure/gain/decimation in `CameraParams`.
