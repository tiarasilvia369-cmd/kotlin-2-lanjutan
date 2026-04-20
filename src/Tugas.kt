import kotlin.math.*

fun main() {

    println("=== PRAKTIKUM KOTLIN LANJUTAN ===")

    // ================= ARRAY =================
    println("\n1. ARRAY")
    val angka = arrayOf(1, 2, 3, 4, 5)
    for (i in angka) {
        print("$i ")
    }

    // ================= ARRAY 2 DIMENSI =================
    println("\n\n2. ARRAY 2 DIMENSI")
    val matrix = Array(3) { Array(3) { 0 } }

    matrix[1][1] = 5

    for (i in matrix) {
        for (j in i) {
            print("$j ")
        }
        println()
    }

    // ================= COLLECTION =================
    println("\n3. COLLECTION")

    // List
    val list = mutableListOf(1, 2, 3)
    list.add(4)
    println("List: $list")

    // Set
    val set = setOf(1, 2, 2, 3)
    println("Set (unik): $set")

    // Map
    val map = mapOf("A" to 1, "B" to 2)
    println("Map: $map")

    // ================= RANGES =================
    println("\n4. RANGES")
    for (i in 1..5) {
        print("$i ")
    }

    // ================= PERCABANGAN =================
    println("\n\n5. PERCABANGAN")
    val nilai = 80

    if (nilai >= 75) {
        println("Lulus")
    } else {
        println("Tidak Lulus")
    }

    // When
    val pilihan = 2
    when (pilihan) {
        1 -> println("Menu 1 dipilih")
        2 -> println("Menu 2 dipilih")
        else -> println("Menu tidak ada")
    }

    // ================= PERULANGAN =================
    println("\n6. PERULANGAN")

    var i = 1
    while (i <= 3) {
        println("While ke-$i")
        i++
    }

    // ================= NULL SAFETY =================
    println("\n7. NULL SAFETY")
    var data: String? = "Kotlin"
    println(data?.length)

    data = null
    println(data?.length ?: 0)

    // ================= EXCEPTION =================
    println("\n8. EXCEPTION HANDLING")
    try {
        val hasil = 10 / 0
        println(hasil)
    } catch (e: Exception) {
        println("Terjadi error: ${e.message}")
    }

    // ================= FUNGSI =================
    println("\n9. FUNGSI")
    println("Hasil penjumlahan: ${tambah(5, 3)}")

    // ================= LAMBDA =================
    println("\n10. LAMBDA")
    val kali: (Int, Int) -> Int = { a, b -> a * b }
    println("Hasil perkalian: ${kali(4, 2)}")

    // ================= MATH =================
    println("\n11. FUNGSI MATH")
    val angkaAkar = 25.0
    println("Akar dari $angkaAkar = ${sqrt(angkaAkar)}")
}

// Fungsi biasa
fun tambah(a: Int, b: Int): Int {
    return a + b
}