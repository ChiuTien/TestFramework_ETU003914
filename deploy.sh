#!/bin/bash
set -e

if [ ! -f "webapp/WEB-INF/lib/FRAMEWORK_CHIU.jar" ]; then
    echo "Erreur : Placez d'abord votre fichier FRAMEWORK_CHIU.jar dans webapp/WEB-INF/lib/"
    exit 1
fi

echo "Copie du driver PostgreSQL dans webapp/WEB-INF/lib/..."
cp lib/postgresql-42.7.15.jar webapp/WEB-INF/lib/

echo "Compilation du projet de test avec FRAMEWORK_CHIU.jar..."
rm -rf webapp/WEB-INF/classes/*
mkdir -p webapp/WEB-INF/classes
javac -parameters -cp "lib/*:webapp/WEB-INF/lib/*" -d webapp/WEB-INF/classes $(find src -name "*.java")

cp application.properties webapp/WEB-INF/classes

echo "Création de TestFramework.war..."
jar cf TestFramework.war -C webapp .

echo "Déploiement dans Tomcat..."
mv TestFramework.war /opt/Tomcat/webapps/