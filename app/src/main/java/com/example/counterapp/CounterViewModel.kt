package com.example.counterapp

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel//package
import com.example.counterapp.ui.theme.CounterRespository

class CounterViewModel: ViewModel() {//here our class be of that type viewmodel

    private val _repository = CounterRespository()

    //here viewmodel class defines how a viewmodel is supposed to behave
    //this time we dont use remember
    //when a variable is private we underscore _to tht variable
    private val _count = mutableStateOf(_repository.getCounter().count)//we could it is a model even though its not really, model is a separate class
    //want to expose counter variable we need to expose it as an immutable state
    val count: MutableState<Int> = _count   //storing //here only value is exposed not the variable
    fun increment(){
       // _count.value++ //here i am not editing exposed count variable rather than i am editnig private one count variable..
      _repository.incrementCounter()//just fetch the data
        _count.value = _repository.getCounter().count //hey state is changed now means data is changed
        //wout this upper line compose thinks nothing changed no need to build UI but internally inc or dec happening, this result UI will show our
        //old data/old count (out of sync w our repository)
    }
    fun decrement(){
        _repository.decrementcounter()
        _count.value = _repository.getCounter().count
    }



}//this counter view model is now taking care of the communication using a
//repository of our type counter repository