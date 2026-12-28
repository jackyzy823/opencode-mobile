plugins {
    id("opencode.android.feature")
}

android {
    namespace = "ai.opencode.feature.system"
}

// The graph is acyclic: media, voice, system < transcript, composer, settings < session < drawer <
// app.
dependencies {
    implementation(libs.glance.appwidget)
    implementation(libs.glance.material3)
    implementation(libs.androidx.work.runtime)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.process)
    "playImplementation"(libs.firebase.messaging)
    constraints {
        "playImplementation"(libs.androidx.fragment) {
            because("Firebase Messaging's Play services pull in fragment 1.1.0, which Google Play flags as outdated")
        }
    }
    implementation(libs.androidx.datastore.preferences)
    // Share encoder pixels, AppSearch documents, MimeTypeMap and the live inbox's Context in the ported JVM tests.
    testImplementation(libs.robolectric)
}
