@REM ----------------------------------------------------------------------------
@REM Maven Wrapper startup batch script
@REM ----------------------------------------------------------------------------
@IF "%__MVNW_ARG0_NAME__%"=="" (SET "MVN_CMD=mvn.cmd") ELSE (SET "MVN_CMD=%__MVNW_ARG0_NAME__%")
@SET WRAPPER_DIR=%~dp0.mvn\wrapper
@SET WRAPPER_JAR="%WRAPPER_DIR%\maven-wrapper.jar"
@SET WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain
@SET DOWNLOAD_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"

@SET JAVA_HOME_DIR=%JAVA_HOME%
@IF DEFINED JAVA_HOME (
    @SET JAVA_EXEC="%JAVA_HOME%\bin\java.exe"
) ELSE (
    @SET JAVA_EXEC=java.exe
)

%JAVA_EXEC% -cp %WRAPPER_JAR% %WRAPPER_LAUNCHER% %*
