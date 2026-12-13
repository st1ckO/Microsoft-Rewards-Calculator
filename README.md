# Microsoft Rewards Calculator

A JavaFX desktop app for estimating how long it may take to reach a Microsoft
Rewards points goal. Configure your current points and rewards activities, then
simulate the expected point progress and review the result in your history.

This is an independent project and is not affiliated with or endorsed by
Microsoft. The calculator uses the values and progress you configure; its
forecasts are estimates and may not match changes to the Microsoft Rewards
program.

## Features

- Set your current points, target points, and stamp progress.
- Configure streaks, daily and recurring quests, one-time quests, and monthly
  bonuses.
- Simulate point progress through the configured activities, including weekly
  and monthly resets and the 12-stamp bonus.
- Review and delete saved simulation history.
- Store app data locally on your computer.

The simulation starts on the next day and assumes that today's points and
progress have already been recorded.

## Install on Windows

For a published release, download the Windows installer from
[GitHub Releases](https://github.com/st1ckO/Microsoft-Rewards-Calculator/releases)
and run the `.msi` file. The installer includes the Java runtime and native
JavaFX files, so you do not need to install Java separately.

The installer is for Windows x64. The app stores its database and history
outside the installation folder, under
`%APPDATA%\MicrosoftRewardsCalculator`.

## Run from source

Requirements:

- JDK 25 or newer
- Maven

Clone the repository, open a terminal in its root folder, and run:

```powershell
git clone https://github.com/st1ckO/Microsoft-Rewards-Calculator.git
cd Microsoft-Rewards-Calculator
mvn clean javafx:run
```

Maven downloads the JavaFX and other project dependencies during the build.

## Build a Windows installer

To create an MSI, the build computer needs Windows x64, JDK 25 or newer, Maven,
and WiX Toolset v3.14.1. Make sure `candle.exe` and `light.exe` are on `PATH`.
WiX is only needed to build the installer;

From the repository root, run:

```powershell
.\packaging\package.ps1
```

The MSI is created in `target\installer`. The script can also create an EXE
installer or a testable app-image folder:

```powershell
.\packaging\package.ps1 -Type exe
.\packaging\package.ps1 -Type app-image
```

See [packaging/README.md](packaging/README.md) for more packaging details.
Build a separate package on each target operating system; JavaFX packages
include platform-specific native files.

## Local data

Settings and point-source data are stored in a local SQLite database. Simulation
history is stored locally as well. On Windows, these files are under
`%APPDATA%\MicrosoftRewardsCalculator`.
