#!/bin/bash
# PREVIEW. Runs one command inside the Maven 4.0.0-rc-7 (JDK 21) image, on the current folder.
# Usage, from tasktrack-parent:  ../section20-code/m4.sh mvn -v
docker run --rm -v "$PWD":/app -v maven-course-m4-repo:/root/.m2 -w /app maven:4.0.0-rc-7-eclipse-temurin-21 "$@"
