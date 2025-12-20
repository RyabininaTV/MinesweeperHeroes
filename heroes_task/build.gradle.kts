plugins {
    `java`
}

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":heroes_task_lib"))
}

tasks.jar {
    archiveFileName.set("heroes_student_task.jar")
    from(sourceSets.main.get().output)
}