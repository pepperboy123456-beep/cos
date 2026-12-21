param(
    [string]$Name = 'World'
)

$ErrorActionPreference = 'Stop'
$jdk = @(Get-ChildItem -LiteralPath "$PSScriptRoot\.tools\java" -Directory -Filter 'jdk-*')
if ($jdk.Count -ne 1) {
    throw 'Expected exactly one JDK in .tools\java.'
}
$maven = "$PSScriptRoot\.tools\maven\apache-maven-3.9.9\bin\mvn.cmd"
if (-not (Test-Path -LiteralPath $maven)) {
    throw 'Project-local Maven is missing.'
}

$previousJavaHome = $env:JAVA_HOME
$previousPath = $env:PATH
try {
    $env:JAVA_HOME = $jdk[0].FullName
    $env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
    & $maven -B -f "$PSScriptRoot\pom.xml" clean verify
    if ($LASTEXITCODE -ne 0) {
        throw "Maven build failed with exit code $LASTEXITCODE."
    }
    & "$env:JAVA_HOME\bin\java.exe" -jar "$PSScriptRoot\target\cos-1.0-SNAPSHOT.jar" $Name
    if ($LASTEXITCODE -ne 0) {
        throw "Application failed with exit code $LASTEXITCODE."
    }
} finally {
    $env:JAVA_HOME = $previousJavaHome
    $env:PATH = $previousPath
}
