package com.example.counterapp.ui.theme

data class CounterModel(var count:Int) //model is a data class basically therefore it should hve parameters

class CounterRespository{
    private var _counter = CounterModel(0)
    fun getCounter() = _counter
    fun incrementCounter(){
        _counter.count++
    }
    fun decrementcounter(){
        _counter.count--
    }

}//we can really separate the logic //this is M in MVVM taking care of the logic