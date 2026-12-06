// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
}

val checkFast = tasks.register("checkFast") {
    group = "verification"
    description = "Fast gate: ktlint, detekt, and Debug Kotlin compilation across all modules."
}

val checkTask = tasks.register("checkTask") {
    group = "verification"
    description = "Per-task gate: checkFast + Debug unit tests across all modules."
    dependsOn(checkFast)
}

val checkFull = tasks.register("checkFull") {
    group = "verification"
    description = "Pre-ship gate: checkTask + Android lintDebug across all modules."
    dependsOn(checkTask)
}

gradle.projectsEvaluated {
    subprojects.forEach { sub ->
        listOf("ktlintCheck", "detekt", "compileDebugKotlin", "compileKotlin").forEach { name ->
            sub.tasks.findByName(name)?.let { checkFast.configure { dependsOn(it) } }
        }
        listOf("testDebugUnitTest", "test").forEach { name ->
            sub.tasks.findByName(name)?.let { checkTask.configure { dependsOn(it) } }
        }
        listOf("lintDebug").forEach { name ->
            sub.tasks.findByName(name)?.let { checkFull.configure { dependsOn(it) } }
        }
    }
}
