# Digital Owls — User Manual

## TeleOpDrivePlus
- Field-centric mecanum drive.
- Back: zero all (if wired in), Y: zero heading, X: zero XY.
- Right Bumper: hold to log CSV to /sdcard/Download.

## Dashboard
- Run **DO TeleOp Drive (Dashboard Pose View)** for live pose on a 12" grid.
- Add dependency: `com.acmerobotics.dashboard:dashboard:0.5.0`.

## Feature Flags
- Run **DO Feature Toggle Panel** to enable/disable features and save to `/sdcard/Download/do_feature_flags.json`.

## Color Tuning (P/G)
- Run **DO Color Tuning (P/G)** and adjust HSV ranges; A=Save, Y=Reload.
- Sorter classification uses the saved JSON.

## Localization
- **DO Localization Walk Test** and **DO Pinpoint Direction Wizard** help verify odometry and encoder directions.
