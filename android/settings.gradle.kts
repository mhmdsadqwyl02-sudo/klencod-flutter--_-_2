pluginManagement {
    // CI فقط: مرآة لـ Maven Central لتفادي الخطأ HTTP 429 (Too Many Requests) من repo.maven.apache.org.
    // تُكتب مرة واحدة، وتستعملها محاولة Gradle الثانية التي يجريها Flutter تلقائياً بعد فشل التنزيل.
    if (System.getenv("CI") == "true") {
        val initDir = java.io.File(System.getProperty("user.home"), ".gradle/init.d")
        val mirror = java.io.File(initDir, "slm-mirror.gradle")
        if (!mirror.exists()) {
            initDir.mkdirs()
            mirror.writeText(
                """
                beforeSettings { settings ->
                    settings.pluginManagement {
                        repositories {
                            maven { url = uri('https://maven-central.storage-download.googleapis.com/maven2/') }
                        }
                    }
                }
                """.trimIndent()
            )
        }
    }
    val flutterSdkPath = run {
        val properties = java.util.Properties()
        file("local.properties").inputStream().use { properties.load(it) }
        val flutterSdkPath = properties.getProperty("flutter.sdk")
        require(flutterSdkPath != null) { "flutter.sdk not set in local.properties" }
        flutterSdkPath
    }
    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("dev.flutter.flutter-plugin-loader") version "1.0.0"
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
}

include(":app")
