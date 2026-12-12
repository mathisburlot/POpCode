plugins {
    id("java")
}

group = "fr.burlot.mathis.popcode"
version = "0.0.1"

java {
    sourceCompatibility = JavaVersion.VERSION_27
    targetCompatibility = JavaVersion.VERSION_27
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains:annotations:26.1.0")

    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "fr.burlot.mathis.popcode.POpCode",
            "Build-By" to "Burlot Mathis",
            "Created-By" to "Burlot Mathis"
        )
    }
    destinationDirectory.set(file("/jars"))
}

tasks.test {
    useJUnitPlatform()
}