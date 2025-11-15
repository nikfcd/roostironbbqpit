package com.roostironbbqpit.arroobbq.models

data class GameState(
    var money: Int = 500,
    var reputation: Int = 0,
    var smokers: Int = 1,
    var employees: Int = 0,
    var restaurantLevel: Int = 1,
    var customersServed: Int = 0,
    var totalEarnings: Int = 0,
    var upgrades: MutableMap<String, Boolean> = mutableMapOf()
)

data class Upgrade(
    val id: String,
    val name: String,
    val description: String,
    val cost: Int,
    val emoji: String,
    val reputationBonus: Int = 0,
    val incomeBonus: Int = 0
)

data class Employee(
    val name: String,
    val cost: Int,
    val incomePerHour: Int,
    val emoji: String
)

