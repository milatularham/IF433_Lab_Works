package oop_156039_MilatulArham.week10

data class ApiResponse<T>(
    val status: String,
    val data: T
)