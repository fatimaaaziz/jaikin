#!/usr/bin/env bash
set -euo pipefail

# Build and run the Java project
mkdir -p out
javac -d out Main.java helpers/*.java
java -cp out Main
