package np.ict.mad.mydemo2

import android.content.Intent
import np.ict.mad.mydemo2.R
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import np.ict.mad.mydemo2.ui.theme.MyDemo2Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                )
                {
                    LoginScreen()
                }
            }
        }
    }
}

@Composable
fun LoginScreen(){
    var username by remember { mutableStateOf("") }
    var password by remember {mutableStateOf("")}

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {

        Text(
            text = "Login Page",
            color = Color(255, 0, 0),
        )
        Spacer(modifier = Modifier.padding(16.dp))

        TextField(
            value = username,
            onValueChange = { username = it },
            label = { Text(text = "username") },
            leadingIcon = {
                Image(
                    painter = painterResource(R.drawable.outline_airline_seat_recline_extra_24),
                    contentDescription = "user Icon"
                )
            })

        Spacer(modifier = Modifier.padding(16.dp))
        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = "password") },
            leadingIcon = {
                Image(
                    painter = painterResource(R.drawable.outline_airline_seat_recline_extra_24),
                    contentDescription = "user Icon"
                )
            })
        val context = LocalContext.current
        Button(
            onClick = {
                Log.d("Submit", "Login: $username $password" )
                val result = compareLogin(username, password)
                if(result){
                    val intent = Intent(context, MainActivity2::class.java)
                    context.startActivity(intent)
                }
            }
        ) {
            Text(
                text = "Login"
            )
        }



    }
}

fun compareLogin(myUsername: String, myPassword : String): Boolean{
    val checkUsername = "admin"
    val checkPassword = "password"
    if(myUsername == checkUsername && checkPassword == myPassword){
        return true
    }
    return false
}