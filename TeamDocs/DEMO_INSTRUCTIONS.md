# Digital Owls — Teaching & Demo Guide

## Goals
- Teach subsystem architecture (Drive, Intake, Sorter, Shooter, Turret, Deflector)
- Explain Pedro Pathing + Pinpoint localization
- Demonstrate Feature Flags, Dashboard, Color Tuning, HardwareMap Checker

## Demo Sequence (30–40 min)

### 0) Safety & Setup (5 min)
- Battery connected; wheels off ground for first tests
- Run **DO HardwareMap Checker**; fix ❌ items before moving on

### 1) Feature Flags (5 min)
- Run **DO Feature Toggle Panel**
- Disable all except `drive`, save
- Show only drive works in **DO TeleOp Drive+**

### 2) Dashboard Pose (5 min)
- Enable `dashboard`
- Run **DO TeleOp Drive (Dashboard Pose View)** (12" grid + pose arrow)

### 3) Color Tuning (P/G) (5–10 min)
- Place purple & green balls under sensor
- Run **DO Color Tuning (P/G)**, adjust HSV until correct, **A** to save

### 4) Sorter Pattern Logic (5 min)
- GPP / PGP / PPG motifs → `SorterSubsystem.detectMotif()`

### 5) Pedro + Pinpoint (5–10 min)
- **Localization Walk Test** and **Pinpoint Direction Wizard**
- Discuss path constraints & starting pose

### 6) Wrap-up (5 min)
- Logs in `/sdcard/Download/`
- Next: tuning drive constants, RPM targets, endgame module
