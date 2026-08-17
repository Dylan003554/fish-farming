@echo off
set "TOMCAT_WEBAPPS=E:\xampp\tomcat\webapps"
set "WAR_FILE=target\trondro.war"

echo [1/3] Nettoyage et compilation du projet...
call mvn clean package

if %ERRORLEVEL% neq 0 (
    echo [ERREUR] La compilation a echoue.
    pause
    exit /b %ERRORLEVEL%
)

echo.
echo [2/3] Verification de l'existence du dossier webapps...
if not exist "%TOMCAT_WEBAPPS%" (
    echo [ERREUR] Le dossier %TOMCAT_WEBAPPS% n'existe pas.
    echo Verifiez votre installation de XAMPP Tomcat.
    pause
    exit /b 1
)

echo.
echo [3/3] Deploiement vers Tomcat...
copy /y "%WAR_FILE%" "%TOMCAT_WEBAPPS%\"

if %ERRORLEVEL% equ 0 (
    echo.
    echo [SUCCESS] Deploiement termine avec succes !
    echo Vous pouvez acceder a : http://localhost:8080/trondro/
) else (
    echo [ERREUR] Echec de la copie du fichier WAR.
)

pause
