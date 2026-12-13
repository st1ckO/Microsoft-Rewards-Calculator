[CmdletBinding()]
param(
    [ValidateSet("msi", "exe", "app-image")]
    [string]$Type = "msi"
)

$ErrorActionPreference = "Stop"

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$targetDirectory = Join-Path $projectRoot "target"
$inputDirectory = Join-Path $targetDirectory "jpackage-input"
$outputDirectory = Join-Path $targetDirectory "installer"
$applicationName = "Microsoft Rewards Calculator"
$moduleName = "com.github.st1cko"
$mainClass = "com.github.st1cko.App"
$iconPath = Join-Path $PSScriptRoot "app-icon.ico"
$upgradeUuid = "b2b4a81b-c7c5-4765-a8ad-e89b2a1cf44a"

$pom = [xml](Get-Content (Join-Path $projectRoot "pom.xml"))
$applicationVersion = $pom.SelectSingleNode("/*[local-name()='project']/*[local-name()='version']").InnerText
if ($env:JAVA_HOME) {
    $jpackagePath = Join-Path $env:JAVA_HOME "bin\jpackage.exe"
    if (-not (Test-Path -LiteralPath $jpackagePath)) {
        throw "JAVA_HOME does not contain jpackage.exe: $env:JAVA_HOME"
    }
}
else {
    $jpackagePath = (Get-Command "jpackage.exe" -ErrorAction Stop).Source
}

if ($Type -ne "app-image") {
    foreach ($toolName in @("candle.exe", "light.exe")) {
        if (-not (Get-Command $toolName -ErrorAction SilentlyContinue)) {
            throw "WiX Toolset v3 is required to build an MSI or EXE. Add candle.exe and light.exe to PATH, then retry."
        }
    }
}

if (Test-Path -LiteralPath $inputDirectory) {
    Remove-Item -LiteralPath $inputDirectory -Recurse -Force
}
if (Test-Path -LiteralPath $outputDirectory) {
    Remove-Item -LiteralPath $outputDirectory -Recurse -Force
}
New-Item -ItemType Directory -Path $inputDirectory, $outputDirectory | Out-Null

Push-Location $projectRoot
try {
    & mvn -B -ntp package
    if ($LASTEXITCODE -ne 0) {
        throw "Maven package failed with exit code $LASTEXITCODE."
    }

    & mvn -B -ntp org.apache.maven.plugins:maven-dependency-plugin:3.11.0:copy-dependencies `
        "-DincludeScope=runtime" `
        "-DoutputDirectory=$inputDirectory"
    if ($LASTEXITCODE -ne 0) {
        throw "Copying runtime dependencies failed with exit code $LASTEXITCODE."
    }

    Get-ChildItem -LiteralPath $inputDirectory -Filter "javafx-*.jar" |
        Where-Object { $_.Name -notmatch "-win\.jar$" } |
        Remove-Item -Force

    $applicationJar = Join-Path $targetDirectory "$($pom.project.artifactId)-$applicationVersion.jar"
    Copy-Item -LiteralPath $applicationJar -Destination $inputDirectory

    $jpackageArguments = @(
        "--type", $Type,
        "--name", $applicationName,
        "--app-version", $applicationVersion,
        "--vendor", "st1ckO",
        "--description", $applicationName,
        "--icon", $iconPath,
        "--module-path", $inputDirectory,
        "--module", "$moduleName/$mainClass",
        "--add-modules", "org.xerial.sqlitejdbc",
        "--java-options", "--enable-native-access=javafx.graphics,org.xerial.sqlitejdbc",
        "--dest", $outputDirectory
    )

    if ($Type -ne "app-image") {
        $jpackageArguments += @(
            "--resource-dir", (Join-Path $PSScriptRoot "wix"),
            "--win-per-user-install",
            "--win-dir-chooser",
            "--win-menu",
            "--win-menu-group", $applicationName,
            "--win-shortcut",
            "--win-upgrade-uuid", $upgradeUuid
        )
    }

    & $jpackagePath @jpackageArguments
    if ($LASTEXITCODE -ne 0) {
        throw "jpackage failed with exit code $LASTEXITCODE."
    }
}
finally {
    Pop-Location
}

Write-Output "Package created in $outputDirectory"
