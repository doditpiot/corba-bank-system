#!/usr/bin/env sh
set -e
mkdir -p build/client
javac -encoding UTF-8 -d build/client client/src/MonModl/*.java client/src/service/*.java
cp client/src/jndi.properties build/client/jndi.properties
