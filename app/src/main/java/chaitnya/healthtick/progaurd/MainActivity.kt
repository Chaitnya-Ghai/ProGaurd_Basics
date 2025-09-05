package chaitnya.healthtick.progaurd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import chaitnya.healthtick.progaurd.interfaceImpl.FirstImpl
import chaitnya.healthtick.progaurd.interfaceImpl.SecondImpl
import chaitnya.healthtick.progaurd.model.ModelFirstClass
import chaitnya.healthtick.progaurd.model.ModelSecondClass
import chaitnya.healthtick.progaurd.ui.theme.ProGaurdTheme

class MainActivity : ComponentActivity() {
    private val fake = Fake(name = "Chaitnya Ghai")
    private val firstImpl = FirstImpl()
    private val secondImpl = SecondImpl()

    private val first = ModelFirstClass("hklsadfjlkajsfa")
    private val second = ModelSecondClass()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProGaurdTheme {
                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) { innerPadding ->
                    myCustomFunction()
                    Greeting(
                        name = fake.name.plus(
                            firstImpl.getCustomMessage()
                        ).plus(
                            secondImpl.getCustomMessage()
                        ).plus(first),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
    fun myCustomFunction(){
        val public_Function_Variable_In_MainActivity = "flkajflkajsfasfklj"
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProGaurdTheme {
        Greeting("Android")
    }
}