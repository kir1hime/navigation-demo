pluginManagement {
    repositories {
        google()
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

rootProject.name = "Multi module navigation demo"
include(":app")
include(":feature:profile:impl")
include(":feature:profile:api")
include(":feature:contactslist:api")
include(":feature:contactslist:impl")
include(":core:base")
