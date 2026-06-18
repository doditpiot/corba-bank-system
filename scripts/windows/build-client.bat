@echo off
setlocal
if not exist build\client mkdir build\client
javac -encoding UTF-8 -d build\client client\src\MonModl\*.java client\src\service\*.java
copy client\src\jndi.properties build\client\jndi.properties >nul
