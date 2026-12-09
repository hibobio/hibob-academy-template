rootProject.name = "academy"

pluginManagement {
    val dependencyManagementPluginVersion: String = settings.providers.gradleProperty("com.hibob.plugins.dependency-management.version").get()

    plugins {
        id("com.hibob.plugins.dependency-management") version dependencyManagementPluginVersion
    }

    repositories {
        maven {
            url = uri("https://hibob.jfrog.io/artifactory/gradle-plugins-virtual/")
            credentials {
                username = providers.gradleProperty("bob.artifactory.readonly.username").orNull
                    ?: System.getenv("ARTIFACTORY_USER")
                password = providers.gradleProperty("bob.artifactory.readonly.password").orNull
                    ?: System.getenv("ARTIFACTORY_PASSWORD")
            }
        }
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        maven {
            url = uri("https://hibob.jfrog.io/artifactory/bob-maven/")
            credentials {
                username = providers.gradleProperty("bob.artifactory.readonly.username").orNull
                    ?: System.getenv("ARTIFACTORY_USER")
                password = providers.gradleProperty("bob.artifactory.readonly.password").orNull
                    ?: System.getenv("ARTIFACTORY_PASSWORD")
            }
        }
        mavenCentral()
    }
}
