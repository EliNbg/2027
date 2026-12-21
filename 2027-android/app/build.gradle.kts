plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "de.level.zweitausendsiebenundzwanzig"
    compileSdk = 35
    defaultConfig {
        applicationId = "de.level.zweitausendsiebenundzwanzig"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
