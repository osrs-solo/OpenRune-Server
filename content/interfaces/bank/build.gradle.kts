plugins {
    id("base-conventions")
    id("integration-test-suite")
}

dependencies {
    implementation(projects.content.skills.magic.runePouch)
    integrationImplementation(projects.api.combat.combatWeapon)
}
