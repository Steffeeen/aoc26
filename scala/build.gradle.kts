plugins {
    scala
}

dependencies {
    implementation(project(":common"))
    implementation("org.scala-lang:scala3-library_3:3.3.7")
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
