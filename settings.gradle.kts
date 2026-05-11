pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
        // 如果某些插件需要，也可以加上 gradlePluginPortal()
    }
}

rootProject.name = "LanMusicPlayer"
include(":app")