@echo off
rem The four checks of lecture 2.2, for Windows.
rem Run it with:  install\check-install.cmd

echo == 1. java -version : does Java run ?
java -version
echo.
echo == 2. javac -version : is it a JDK ?
javac -version
echo.
echo == 3. JAVA_HOME : does it point to a JDK ?
echo JAVA_HOME=%JAVA_HOME%
if exist "%JAVA_HOME%\bin\javac.exe" (echo There is a JDK in this folder) else (echo There is no JDK in this folder)
echo.
echo == 4. mvn -v : is Maven found, and which Java does it use ?
call mvn -v
