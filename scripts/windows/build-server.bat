@echo off
setlocal
if not exist build\server mkdir build\server
javac -encoding UTF-8 -d build\server server\src\MonModl\*.java server\src\metier\*.java server\src\test\*.java
copy server\src\jndi.properties build\server\jndi.properties >nul
