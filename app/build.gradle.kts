plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.cppgame"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.cppgame"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        externalNativeBuild {
            cmake {
                cppFlags("")
            }
        }
    }

    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
        }
    }
}

dependencies {
}
