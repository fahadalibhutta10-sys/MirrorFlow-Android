plugins {
    id("com.android.application")
}

android {
    namespace = "com.zahid.mirrorflow"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.zahid.mirrorflow"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}

dependencies {
    implementation("com.google.android.gms:play-services-cast-framework:21.5.0")
}
