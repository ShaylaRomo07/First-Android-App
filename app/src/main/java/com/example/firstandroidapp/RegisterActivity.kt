package com.example.firstandroidapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Devices.PIXEL_8
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstandroidapp.ui.theme.FirstAndroidAppTheme

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstAndroidAppTheme {
                Register(
                )

            }
        }
    }
}

@Composable
fun Register() {
    var user by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var password2 by remember { mutableStateOf("") }
    var passwordVisible2 by remember { mutableStateOf(false) }
    var isChecked1 by remember { mutableStateOf(false) }
    var isChecked2 by remember { mutableStateOf(false) }
    var correctPasword by remember { mutableStateOf("") }
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFF404040))
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo de PPP Production Plaza",
                modifier = Modifier
                    .height(150.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                "REGISTER",
                style = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
            )
            Spacer(modifier = Modifier.height(20.dp))
            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 0.dp),
                value = user,
                onValueChange = { newUserText -> user = newUserText },
                label = {
                    Row() {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Icono de Persona",
                        )
                        Spacer(modifier = Modifier.width(20.dp))
                        Text("Introduce un usuario")
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 0.dp),
                value = email,
                onValueChange = { newEmailText -> email = newEmailText },
                label = {
                    Row() {
                        Icon(
                            imageVector = Icons.Default.Mail,
                            contentDescription = "Icono de Carta",
                        )
                        Spacer(modifier = Modifier.width(20.dp))
                        Text("Introduce tu email")
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 0.dp),
                value = password,
                onValueChange = { newPasswordrText -> password = newPasswordrText },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                label = {
                    Row() {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Icono de Candado",
                        )
                        Spacer(modifier = Modifier.width(20.dp))
                        Text("Introduce una contraseña")
                    }
                },
                trailingIcon = {
                    val image =
                        if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, contentDescription = null)
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp, 0.dp),
                value = password2,
                onValueChange = { newPasswordrText -> password2 = newPasswordrText },
                visualTransformation = if (passwordVisible2) VisualTransformation.None else PasswordVisualTransformation(),
                label = {
                    Row() {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Icono de Candado",
                        )
                        Spacer(modifier = Modifier.width(20.dp))
                        Text("Comprueba tu contraseña")
                    }
                },
                trailingIcon = {
                    val image =
                        if (passwordVisible2) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    IconButton(onClick = { passwordVisible2 = !passwordVisible2 }) {
                        Icon(imageVector = image, contentDescription = null)
                    }
                }
            )
            Text(text = correctPasword, color = Color.Red)
            if (password != password2 && password != "" && password2 != "") {
                correctPasword = "Las contraseñas no coinciden"
            } else if (password == password2) {
                correctPasword = ""
            }
            Spacer(modifier = Modifier.height(10.dp))
            Column(
                modifier = Modifier.padding(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isChecked1,
                        onCheckedChange = { isChecked1 = it }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Acepto los terminos y condiciones")
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isChecked2,
                        onCheckedChange = { isChecked2 = it }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Deseo recibir notificaciones sobre novedades y publicidad")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = {},
                shape = RectangleShape,
                colors = ButtonColors(
                    containerColor = Color(0xFFcb6392),
                    contentColor = Color.White,
                    disabledContentColor = Color.Gray,
                    disabledContainerColor = Color.Black
                )
            ) {
                Text(
                    "REGISTRARSE",
                    style = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text("@PPPProduction", style = TextStyle(fontSize = 10.sp))

        }
    }
}

@Preview(showBackground = true, device = PIXEL_8, showSystemUi = true)
@Composable
fun RegisterPreview() {
    FirstAndroidAppTheme {
        Register()
    }
}
