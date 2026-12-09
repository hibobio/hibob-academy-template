import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.api.tasks.testing.logging.TestLogEvent

plugins {
	kotlin("jvm") version "1.9.25"
	kotlin("plugin.spring") version "1.9.25"
	id("com.hibob.plugins.dependency-management")
	id("org.springframework.boot") version "3.5.16"
}

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

dependencies {
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("org.springframework.boot:spring-boot-starter-jdbc")
	implementation("org.springframework.boot:spring-boot-starter-jersey")
	implementation("org.springframework.boot:spring-boot-starter-logging")

	implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
	implementation("com.google.guava:guava")
	implementation("org.apache.commons:commons-lang3")
	implementation("org.apache.httpcomponents:httpclient")
	implementation("org.flywaydb:flyway-core")
	implementation("org.flywaydb:flyway-database-postgresql")
	implementation("org.jetbrains.kotlin:kotlin-reflect")
	implementation("org.jooq:jooq")
	implementation("org.slf4j:slf4j-api")

	implementation("org.postgresql:postgresql")

	testImplementation("org.junit.jupiter:junit-jupiter")
	testImplementation("org.junit.jupiter:junit-jupiter-params")
	testImplementation("org.hamcrest:hamcrest-library")
	testImplementation("org.mockito.kotlin:mockito-kotlin")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
}


tasks {
	named("check") {
		dependsOn("checkVersionPolicy")
	}
	withType<Test> {
		useJUnitPlatform()
		testLogging {
			displayGranularity = 1
			showCauses = true
			showStackTraces = true
			exceptionFormat = TestExceptionFormat.FULL
			events(TestLogEvent.PASSED, TestLogEvent.SKIPPED, TestLogEvent.FAILED)
		}
		reports.junitXml
		val dbUrl = System.getenv("DB_URL")
		if (dbUrl != null && dbUrl.isNotBlank()) {
			systemProperty("DB_URL", dbUrl)
		} else {
			systemProperty("DB_URL", "jdbc:postgresql://localhost:5432/email_service?user=bob&password=dev")
		}
		systemProperty("spring.profiles.active", "development,test")
	}
}
