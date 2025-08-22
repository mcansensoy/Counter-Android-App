package com.example.empty_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.empty_app.ui.theme.Empty_AppTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
//import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    private val vm: CounterViewModel by viewModels() // ViewModel tanımlandı
    private val langLang  = mutableListOf<String>("English", "Türkçe")
    private val langReset = mutableListOf<String>("Reset", "Yenile")
    private val langLight = mutableListOf<String>("Light Theme", "Açık Tema")
    private val langDark = mutableListOf<String>("Dark Theme", "Koyu Tema")

    private val langAppName = mutableListOf<String>("Counter", "Sayaç")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val isDark by vm.isDarkTheme.collectAsState() // Tema state
            val isTurkish by vm.isTurkish.collectAsState() // Dil state
            val count by vm.count.collectAsState() // Sayaç state

            Empty_AppTheme(darkTheme = isDark) { // Tema seçimine göre uygulama görünümü
                Scaffold(
                    topBar = {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                                .padding(top = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Button(onClick = { vm.toggleTheme() }) { // Tema butonu
                                Text(text = if (isDark) langLight[isTurkish] else langDark[isTurkish])
                            }
                            Button(onClick = { vm.toggleLanguage() }) { // Dil butonu
                                Text(text = langLang[isTurkish])
                            }
                        }
                    }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = langAppName[isTurkish],
                            fontSize = 40.sp,
                            color = Color.Red,
                            modifier = Modifier.padding(bottom = 100.dp) // başlık biraz yukarıda
                        )
                        Text(
                            text = count.toString(),
                            fontSize = 35.sp
                        )
                        Row {
                            Button(onClick = { vm.increment() }) { Text(text = "+") }
                            Button(onClick = { vm.decrement() }) { Text(text = "-") }
                        }
                        Button(onClick = { vm.reset() }) {
                            Text(text = langReset[isTurkish]) // Dil ayarına göre değişen text
                        }
                    }
                }
            }
        }
    }
}

/*@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Merhaba $name!",
        modifier = modifier
            .background(Color.Red),
        color = Color.Yellow
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Empty_AppTheme {
        Greeting("Can")
    }
}*/