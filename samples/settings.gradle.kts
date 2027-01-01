pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "samples"

include(":launch-app")
include(":apk")
include(":zygote")
include(":binder")
include(":components-lifecycle")
include(":main-thread")
include(":first-frame")
include(":config-changes")
include(":process-death")
include(":dependency-injection")
include(":navigation")
include(":unidirectional-data-flow")
include(":threads-and-anr")
include(":coroutines")
include(":flow")
include(":structured-concurrency")
include(":compose-runtime")
include(":views")
include(":rendering-pipeline")
include(":compose-layout")
include(":touch-dispatch")
include(":sqlite-and-room")
include(":networking")
include(":background-work")
include(":files-and-datastore")
include(":images-and-memory")
include(":gradle-build")
include(":security-permissions")
include(":observability")
include(":tracing")
include(":memory-leaks")
include(":startup-performance")
include(":toolchain-versions")
include(":testing")
include(":ci-cd")
include(":kotlin-multiplatform")
