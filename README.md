# Projet de Test — Consommation de `FRAMEWORK_CHIU.jar`

Ce projet est un projet web autonome (sans aucune source du framework) conçu pour tester directement votre fichier **`FRAMEWORK_CHIU.jar`** sur **Apache Tomcat 10 ou 11**.

## Structure du projet
- `src/controllers/EmpController.java` : Contrôleur annoté `@Controller`
- `src/controllers/DeptController.java` : Contrôleur annoté `@Controller`
- `src/controllers/HelperClass.java` : Classe sans annotation (ignorée lors du scan)
- `webapp/WEB-INF/web.xml` : Configuration de `controller.ControllerServlet` avec `controller-package` = `controllers`
- `webapp/WEB-INF/lib/` : Dossier où déposer votre fichier **`FRAMEWORK_CHIU.jar`**
- `lib/servlet-api.jar` : API Jakarta Servlet nécessaire uniquement pour compiler (`javac`)
- `deploy.sh` / `deploy.bat` : Scripts pour compiler le projet de test et générer `TestFramework.war`

## Étapes d'utilisation
1. **Générer le JAR depuis votre projet framework** :
   Dans `FRAMEWORK_ETU003914`, exécutez `./run.sh` (assurez-vous que les 3 packages `annotation`, `controller` et `utils` sont bien compilés dans `FRAMEWORK_CHIU.jar`).
2. **Copier le JAR dans ce projet de test** :
   Placez `FRAMEWORK_CHIU.jar` dans `webapp/WEB-INF/lib/FRAMEWORK_CHIU.jar`.
3. **Compiler le projet de test et créer le `.war`** :
   - Linux / macOS : `./deploy.sh`
   - Windows : `deploy.bat`
4. **Déployer sur Tomcat 10/11** :
   - Copiez `TestFramework.war` dans le dossier `webapps/` de Tomcat.
   - Démarrez Tomcat et ouvrez : `http://localhost:8080/TestFramework/test`
