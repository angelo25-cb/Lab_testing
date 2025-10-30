@echo off
REM Maven Wrapper para Windows
REM Descarga y usa Maven automáticamente

set MAVEN_VERSION=3.9.6
set WRAPPER_DIR=.mvn\wrapper
set MAVEN_HOME=%WRAPPER_DIR%\maven

if not exist "%MAVEN_HOME%" (
    echo [Maven Wrapper] Descargando Maven %MAVEN_VERSION%...
    if not exist "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"
    powershell -Command "Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip' -OutFile '%WRAPPER_DIR%\maven.zip'"
    powershell -Command "Expand-Archive -Path '%WRAPPER_DIR%\maven.zip' -DestinationPath '%WRAPPER_DIR%' -Force"
    if exist "%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%" (
        ren "%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%" maven
    )
    del "%WRAPPER_DIR%\maven.zip" 2>nul
) else (
    echo [Maven Wrapper] Usando Maven local en %MAVEN_HOME%
)

"%MAVEN_HOME%\bin\mvn.cmd" %*