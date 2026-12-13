# Windows packaging

The installer bundles the application, its runtime dependencies, Java 25, and
the native JavaFX runtime. End users do not need to install Java, Maven, or
JavaFX separately. The app keeps its database and history files under
`%APPDATA%\MicrosoftRewardsCalculator`, outside the installation directory.

## Build an installer

On Windows x64, install a JDK 25 or newer and Maven. To create an MSI installer,
also install WiX Toolset v3.14.1 and make sure `candle.exe` and `light.exe` are
available on `PATH`. These are packaging-time requirements only; users only
need the generated installer.

From the repository root, run:

```powershell
.\packaging\package.ps1
```

The default output is an MSI in `target\installer`. To create an EXE installer
instead, run `.\packaging\package.ps1 -Type exe`. To build and test a standalone
app image without WiX, run `.\packaging\package.ps1 -Type app-image`; that
produces a folder containing the launcher and bundled runtime, not a single-file
installer.

The MSI is a per-user installation with Start menu and desktop shortcuts.
Build a separate package on each target operating system; Windows packages
contain Windows-specific JavaFX binaries.
