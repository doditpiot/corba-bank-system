#!/usr/bin/env sh
set -e
mkdir -p build/server
javac -encoding UTF-8 -d build/server server/src/MonModl/*.java server/src/metier/*.java server/src/test/*.java
cp server/src/jndi.properties build/server/jndi.properties
