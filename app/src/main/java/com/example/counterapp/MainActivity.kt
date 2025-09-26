package com.example.counterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.counterapp.ui.theme.CounterAppTheme
import androidx.lifecycle.viewmodel.compose.viewModel



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            "Hey Android, give me a CounterViewModel.
//            If you already made one for this screen, give me that same one.
//            If not, create a new one." ---👇
            val viewModel: CounterViewModel = viewModel() //this is very imp line in Compose+MVVM architecture
            //viewModel() is a helper function its a part of compose + lifecycle library
            //if i do val viewModel = CounterViewModel() its means everytime we are creating new ViewModel after every recomposition, making
            //my counter reseting to 0
            CounterAppTheme {
                CounterApp(viewModel)//now func here needs a viewmodel
                    //i pass our viewmodel in our counterapp
            }
        }
    }
}
@Composable
fun CounterApp(viewModel: CounterViewModel){
    //val count = remember { mutableStateOf(value=0) }

    Column (modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text="Count: ${viewModel.count.value}",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold)


    Spacer(modifier = Modifier.height(16.dp))
        Row{
            Button(onClick = {viewModel.increment()}){
                Text("Increment")
            }
            Spacer(modifier = Modifier.width(12.dp))
            Button(onClick = {viewModel.decrement()}){
                Text("Decrement")
            }

     }








    }

}

