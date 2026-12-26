DVP Week 11 - Jenkins + GitHub + Maven
Author: Manikanta Gururam

Java application with a JUnit test and a Jenkins pipeline.
Build: mvn clean package
Run: java -jar target/dvp-week11-java-1.0.0.jar
Pipeline: checkout, build/test, run application, archive JAR.
Jenkins tool name required: Maven-3.9.9 (Maven 3.9.9).
Java 17+ is required. The existing Jenkins JDK 21 image is suitable.

Upload the CONTENTS of this folder to the GitHub repository root.
Jenkinsfile and pom.xml must be at the repository root.
Do not upload webhook secrets or credentials.
