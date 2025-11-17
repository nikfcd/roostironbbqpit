package com.roostironbbqpit.arroobbq.models

data class ApiResponse(
    val meats: List<MeatData>?,
    val rubs: List<RubData>?,
    val sauces: List<SauceData>?,
    val grillModes: List<GrillModeData>?
)

data class MeatData(
    val id: String,
    val name: String,
    val recommendedTempC: Int,
    val cookTimeHoursLow: Double,
    val cookTimeHoursHigh: Double,
    val donenessInternalTempC: Int
)

data class RubData(
    val rubId: String,
    val name: String,
    val ingredients: List<String>
)

data class SauceData(
    val sauceId: String,
    val name: String,
    val style: String,
    val base: String,
    val sugarLevel: String
)

data class GrillModeData(
    val modeId: String,
    val name: String,
    val description: String,
    val temperatureRangeC: List<Int>
)

