package com.example.exams

class FinanceManager (private val model: Financemodel){

    fun getSavings():Double{
        return (model.salary - (model.food + model.rent))*(1 + ("cherkezishvili".length+2)/100)
    }
    fun savingsColor() : Boolean{
        return getSavings()>=0
    }

}