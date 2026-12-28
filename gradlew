#!/bin/sh
##############################################################################
# Gradle startup script for POSIX.
# Licensed under the Apache License, Version 2.0.
##############################################################################
APP_HOME=$(cd -P "${0%/*}" >/dev/null 2>&1 && pwd) || exit 1
CLASSPATH="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"
if [ ! -f "$CLASSPATH" ]; then
  echo "Downloading the Gradle 8.13 wrapper bootstrap..."
  mkdir -p "$APP_HOME/gradle/wrapper"
  if command -v curl >/dev/null 2>&1; then
    curl -fL --retry 3 -o "$CLASSPATH" "https://raw.githubusercontent.com/gradle/gradle/v8.13.0/gradle/wrapper/gradle-wrapper.jar" || exit 1
  else
    wget -O "$CLASSPATH" "https://raw.githubusercontent.com/gradle/gradle/v8.13.0/gradle/wrapper/gradle-wrapper.jar" || exit 1
  fi
fi
exec java -Dorg.gradle.appname=gradlew -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
