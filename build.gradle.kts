plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.kabanfootball.manager"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.kabanfootball.manager"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "5.0.0-alpha.1"
    }
}
dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
    implementation("androidx.activity:activity-ktx:1.9.3")
}
