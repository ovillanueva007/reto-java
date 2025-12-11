dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("org.springframework:spring-context")
    implementation(project(":model"))
    implementation(project(":usecase"))
}

tasks.test {
    useJUnitPlatform()
}