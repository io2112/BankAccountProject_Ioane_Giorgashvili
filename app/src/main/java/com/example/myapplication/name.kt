package com.example.myapplication

import java.time.temporal.TemporalAmount

open class Account(
    val accountNumber: String,
    val ownerName: String
){
    private var balance: Double = 0.0

    fun getBalance(): Double{
        return balance
    }
    fun deposit(amount: Double){
        if (amount > 0){
            balance += amount
            println("Deposited $amount successfully ")
        }else{
            println("Action failed, amount must be positive")
        }
    }

    open fun withdraw(amount: Double){
        if (balance >= amount && amount > 0){
            balance -= amount
            println("Withdrew $amount")
        }else {
            println("Action failed, insufficient funds or invalid amount")
        }
    }

    fun printInfo(){
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Current balance: $balance")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String)
    : Account(accountNumber, ownerName){

    override fun withdraw(amount: Double){
        if (amount > 500){
            println("Cannot withdraw more than $500")
        }else{
            super.withdraw(amount)
        }
    }
    }

class VIPAccount(accountNumber: String, ownerName: String)
    :Account(accountNumber, ownerName){

        val transactionFee: Double = 2.0

    override fun withdraw(amount:Double){
        val totalAmount = amount + transactionFee

        if (getBalance() >= totalAmount){
            super.withdraw(totalAmount)
        }else{
            println("withdrawal failed")
        }
    }

}

fun main(){

    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    savings.deposit(1000.0)
    vip.deposit(1000.0)

    savings.withdraw(501.0)
    savings.withdraw(500.0)
    vip.withdraw(500.0)

    savings.printInfo()
    vip.printInfo()


}