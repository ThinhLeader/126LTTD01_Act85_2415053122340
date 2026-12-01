package com.example.a126lttd01_act85_2415053122340

class Extension {
    fun String.chuanHoaTen_2340(): String{
        return this.trim()
    }
    fun String.vietTatTen_2340(): String{
        return this.trim()
            .split(Regex("\\s+")).filter { it.isNotEmpty() }
            .joinToString(""){
                it.first().uppercase()
            }
    }
}