pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Nesterov Homework"
include(":app")
include(":feature-auth")
include(":feature-home")
include(":feature-loan-application")
include(":feature-loan-details")
include(":feature-loan-history")
include(":feature-menu")
include(":feature-onboarding")
include(":core-loans")
include(":core-auth")
include(":core-navigation")
include(":core-ui")
include(":core-network")
include(":core-di")
