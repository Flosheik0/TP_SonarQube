plugins {
    id("org.sonarqube") version "7.0.1.6134"
}

sonar {
    properties {
        property("sonar.projectKey", "TPSonarqube")
        property("sonar.projectName", "TPSonarqube")
        property("sonar.coverage.jacoco.xmlReportPaths", "app/build/reports/jacoco/test/jacocoTestReport.xml")
    }
}
