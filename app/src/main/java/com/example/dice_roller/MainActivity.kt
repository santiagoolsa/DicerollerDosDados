package com.example.dice_roller

import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.dice_roller.ui.theme.Dice_RollerTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.height

import androidx.compose.foundation.layout.Spacer

import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember

import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
          Dice_RollerTheme { DiceRollerApp() }
        }
    }
}

@Preview
@Composable
fun DiceRollerApp() {
    DiceWithButtonAndImage()

}

@Composable
fun DiceWithButtonAndImage(modifier: Modifier= Modifier.fillMaxSize()
    .wrapContentSize(Alignment.Center)) {
        var dado1 by remember { mutableStateOf(false)}
        var dado2 by remember { mutableStateOf(false)}
        var numeropuntos=0;

        var result by remember { mutableStateOf(1) }
        var result2 by remember { mutableStateOf(1) }
    val context = LocalContext.current
    val imageResource = when(result) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }

    val imageResource1 = when(result2) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
if(dado1 && dado2){
    Image(
        painter = painterResource(imageResource),
        contentDescription = result.toString()
    )
    Spacer(modifier = Modifier.height(16.dp))
    Image(
        painter = painterResource(imageResource1),
        contentDescription = result2.toString()
    )
}
        else if(dado1 ) {

        Image(
            painter = painterResource(imageResource),
            contentDescription = result.toString()
        )
}
        Button(onClick = {
            dado1=true;
            dado2=false;
            result = (1..6).random()
            numeropuntos=result;


            Toast.makeText(
                context,
                "Has sacado un total de ${numeropuntos} puntos",
                Toast.LENGTH_SHORT
            ).show()
        }

        ) {
            Text("Tirar 1 dado ")
        }
        Button(onClick = {
            dado1=true;
            dado2=true;
            result = (1..6).random()
            do{
                result2=    (1..6).random()
            }
            while (result==result2)
            numeropuntos=result+result2;
            Toast.makeText(
                context,
                "Has sacado un total de ${numeropuntos} puntos",
                Toast.LENGTH_SHORT
            ).show()
        }

        ) {
            Text("Tirar 2 dados")
        }
    }
}

