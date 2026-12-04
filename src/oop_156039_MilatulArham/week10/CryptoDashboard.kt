package oop_156039_MilatulArham.week10

fun main() {

    val coinRepo = WalletRepository<Coin>()

    coinRepo.add(Coin("BTC", 0.5))
    coinRepo.add(Coin("ETH", 2.0))
    coinRepo.add(Coin("USDT", 1000.0))


    val response = ApiResponse(
        "200 OK",
        coinRepo.getAll()
    )

    println("===== CRYPTO WALLET DASHBOARD =====")

    println("Status: ${response.status}")

    println("\nDaftar Cryptocurrency:")

    response.data.forEach { coin ->
        println("Coin: ${coin.name}")
        println("Balance: ${coin.balance}")
        println("-------------------------")
    }

    val txRepo = WalletRepository<Transaction>()

    txRepo.add(Transaction("TRX001", 500000.0))
    txRepo.add(Transaction("TRX002", 250000.0))
    txRepo.add(Transaction("TRX003", 750000.0))

    println("\n===== TRANSACTION HISTORY =====")

    txRepo.getAll().forEach { transaction ->
        println("Transaction ID: ${transaction.id}")
        println("Amount: Rp ${transaction.amount}")
        println("-------------------------")
    }

}