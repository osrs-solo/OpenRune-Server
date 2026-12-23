plugins {
    id("base-conventions")
    id("integration-test-suite")
}

dependencies {
    integrationImplementation(projects.content.interfaces.bank)
    integrationImplementation(projects.api.combat.combatWeapon)
}
