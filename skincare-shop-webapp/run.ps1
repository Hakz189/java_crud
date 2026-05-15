Write-Host "Reloading PATH variables..."
$env:Path = [System.Environment]::GetEnvironmentVariable('Path', 'Machine') + ';' + [System.Environment]::GetEnvironmentVariable('Path', 'User')

Write-Host "Locating JAVA_HOME..."
$env:JAVA_HOME = [System.Environment]::GetEnvironmentVariable('JAVA_HOME', 'Machine')

if (-not $env:JAVA_HOME) {
    $msJdk = Get-ChildItem 'C:\Program Files\Microsoft\jdk-17*' -Directory | Select-Object -First 1
    if ($msJdk) {
        $env:JAVA_HOME = $msJdk.FullName
        Write-Host "Found MS JDK at $env:JAVA_HOME"
    } else {
        Write-Host "Could not find JDK!"
    }
}

if ($env:JAVA_HOME) {
    $env:Path = "$env:JAVA_HOME\bin;" + $env:Path
}

Write-Host "Testing Java..."
java -version

Write-Host "Starting Gradle..."
.\gradlew.bat bootRun
