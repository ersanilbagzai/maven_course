#!/bin/bash
# Runs one command inside the Maven 3.10.3 (JDK 21) image, on the current folder.
# Usage, from a project folder:  ../m310.sh mvn clean package
docker run --rm -v "$PWD":/app -v maven-course-m310-repo:/root/.m2 -w /app maven:3.10.3-eclipse-temurin-21 "$@"
