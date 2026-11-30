#!/bin/bash
set -e

if [ ! -f "webapp/WEB-INF/lib/FRAMEWORK_CHIU.jar" ]; then
    echo "Erreur : Placez d'abord votre fichier FRAMEWORK_CHIU.jar dans webapp/WEB-INF/lib/"
    exit 1
fi

echo "Compilation du projet de test avec FRAMEWORK_CHIU.jar..."
rm -rf webapp/WEB-INF/classes/*
mkdir -p webapp/WEB-INF/classes
javac -parameters -cp "lib/*:webapp/WEB-INF/lib/*" -d webapp/WEB-INF/classes $(find src -name "*.java")

echo "Création de TestFramework.war..."
jar cf TestFramework.war -C webapp .

echo "Terminé ! Copiez TestFramework.war dans le dossier webapps/ de Tomcat (10 ou 11)."

mv TestFramework.war /opt/Tomcat/webapps/