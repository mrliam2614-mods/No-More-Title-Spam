@echo off
setlocal
set "ROOT=%~dp0"
set "JAVA=java.exe"
if defined JAVA_HOME set "JAVA=%JAVA_HOME%\bin\java.exe"
if not exist "%ROOT%gradle\wrapper\gradle-wrapper.jar" goto bootstrap
pushd "%ROOT%"
"%JAVA%" -classpath "%ROOT%gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*
set "RESULT=%ERRORLEVEL%"
popd
exit /b %RESULT%
:bootstrap
"%JAVA%" "%ROOT%gradle\Bootstrap.java" "%ROOT%." %*
exit /b %ERRORLEVEL%
