#!/bin/sh
# The four checks of lecture 2.2, for macOS and Linux.
# Run it with:  sh install/check-install.sh

ok=0

check() {
    echo "== $1"
    shift
    if "$@"; then ok=$((ok + 1)); else echo "   -> this check failed"; fi
    echo
}

java_home() {
    if [ -z "$JAVA_HOME" ]; then echo "JAVA_HOME is not set"; return 1; fi
    echo "JAVA_HOME=$JAVA_HOME"
    if [ ! -x "$JAVA_HOME/bin/javac" ]; then echo "There is no JDK in this folder"; return 1; fi
}

check "1. java -version : does Java run ?" java -version
check "2. javac -version : is it a JDK ?" javac -version
check "3. JAVA_HOME : does it point to a JDK ?" java_home
check "4. mvn -v : is Maven found, and which Java does it use ?" mvn -v

echo "$ok of 4 checks passed"
[ "$ok" -eq 4 ]
