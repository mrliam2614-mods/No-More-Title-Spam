#!/bin/sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
if [ -n "${JAVA_HOME:-}" ]; then JAVA="$JAVA_HOME/bin/java"; else JAVA=java; fi
if [ -f "$ROOT/gradle/wrapper/gradle-wrapper.jar" ]; then
  cd "$ROOT"; exec "$JAVA" -classpath "$ROOT/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
fi
exec "$JAVA" "$ROOT/gradle/Bootstrap.java" "$ROOT" "$@"
