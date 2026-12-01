package com.example.a126lttd01_act85_2415053122340

object QuyTacDon_2340 {
    fun taoMaDon_2340(soThuTu: Int): String{
        return "D$soThuTu"
    }
    fun phanLoai_2340(soLuong :Int): String {
        return when (soLuong) {
            in 1..3 -> "Don nho"
            in 4..6 -> "Don vua"
            in 7..9 -> "Don lon"
            else -> "Don khong hop le"
        }
    }
}