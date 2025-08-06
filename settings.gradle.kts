rootProject.name = "DivideAi"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

include(":composeApp")
include(":core:data")
include(":core:database")
include(":core:domain")
include(":core:model")
include(":core:ui")
include(":feature:editsplit")
include(":feature:login")
include(":feature:split")
include(":feature:splitlist")
include(":feature:people")
include(":feature:items")
include(":feature:details")
include(":custom-ktlint-rules")