// Archivo: app/build.gradle

plugins {
    // Este bloque viene de tu primer fragmento de código
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    // NOTA: Si necesitas usar Firebase o Google Services en esta app,
    // probablemente necesites añadir el alias aquí también, algo como:
    alias(libs.plugins.google.gms.google.services)
}

android {
    // Todo este bloque 'android' y 'dependencies' viene de tu segundo fragmento
    namespace = "com.example.riemon"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.riemon"
        minSdk = 28
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }

    // ¡¡BLOQUE AÑADIDO!! ESTO SOLUCIONA LOS ERRORES
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Dependencias de Navegación (para el menú desplegable y fragmentos)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

    // ViewModel y LiveData (buenas prácticas para UI)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.livedata.ktx)

    implementation(libs.androidx.legacy.support.v4)

    // Había unas dependencias duplicadas, las he limpiado
    // testImplementation(libs.junit) // Duplicada
    // androidTestImplementation(libs.androidx.junit.v115) // Usa la versión de libs
    // androidTestImplementation(libs.androidx.espresso.core.v351) // Usa la versión de libs
}