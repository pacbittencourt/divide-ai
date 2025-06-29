plugins {
    kotlin("jvm")
    `java-library`
}

dependencies {
    implementation(libs.ktlint.rule.engine)
    implementation(libs.ktlint.ruleset.standard)
}
