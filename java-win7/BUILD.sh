#!/bin/sh
set -eu
: "${JAVA_HOME:?Définissez JAVA_HOME vers JDK 17 or newer}"
mkdir -p target/classes
"$JAVA_HOME/bin/javac" --release 17 -encoding UTF-8 --module-path deps/linux17 --add-modules javafx.controls,javafx.fxml -cp 'deps/common/*' -d target/classes $(find src/main/java -name '*.java')
cp -a src/main/resources/. target/classes/
"$JAVA_HOME/bin/jar" --create --file target/shawarma213-java.jar --main-class dz.shawarma.Launcher -C target/classes .
