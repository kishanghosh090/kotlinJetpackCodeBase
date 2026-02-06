package com.example.loginproject


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LoginScreen()

        }
    }


    @Preview(showBackground = true)
    @Composable
    fun LoginScreen() {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .paint(
                    painterResource(id = R.drawable.background_page),
                    contentScale = ContentScale.FillBounds
                )
        )
        Column(
            modifier = Modifier.fillMaxSize(),
        )
        {
            Spacer(modifier = Modifier.height(110.dp))
            Text(
                text = "Login Activity",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 32.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            LoginForm()

        }
    }

    @Composable
    fun LoginForm() {
        val textFieldTextColor = Color(0xFF5E5E5E)
        val borderColor = Color(0XFF4D4D4D)
        val socialTextColor = Color(0xFF2F4F86)
        val buttonColor = Color(0xFFFA951A)

        var email by rememberSaveable { mutableStateOf("") }
        var password by rememberSaveable { mutableStateOf("") }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(600.dp)
                .background(
                    color = Color(0XFFE0E0E0),
                    shape = RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)
                )
                .padding(32.dp)
        )

        {

            Text(
                text = "Email",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(top = 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            CustomTextField(
                value = email,
                onValueChange = { email = it },
                label = "example@gmail.com",
                textColor = textFieldTextColor
            )

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "password",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(top = 16.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            CustomTextField(
                value = password,
                onValueChange = { password = it },
                label = "Type your password",
                textColor = textFieldTextColor,
                keyboardType = KeyboardType.Password
            )
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Forgot Your Password? Recovery it",
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
                color = textFieldTextColor
            )
            Spacer(modifier = Modifier.height(24.dp))
            Ordivider(borderColor = borderColor)
            Spacer(modifier = Modifier.height(32.dp))
            SocialLoginButton(socialTextColor = socialTextColor)

            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = {/*TODO Login action */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(backgroundColor = buttonColor),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = "Login",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

        }


    }

    @Composable
    fun SocialLoginButton(socialTextColor: Color) {
        Row(modifier = Modifier.fillMaxWidth())
        {
            SocialButton(
                text = "Google",
                iconRes = R.drawable.google,
                onClick = {/*TO DO Google login */ },
                textColor = socialTextColor,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 4.dp)
            )
            SocialButton(
                text = "Facebook",
                iconRes = R.drawable.facebook,
                onClick = {/*TO DO Facebook login */ },
                textColor = socialTextColor,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp)
            )

        }


    }

    @Composable
    fun SocialButton(
        text: String,
        iconRes: Int,
        onClick: () -> Unit,
        textColor: Color,
        modifier: Modifier = Modifier
    ) {
        Button(
            onClick = onClick,
            modifier = modifier.height(55.dp),
            colors = ButtonDefaults.buttonColors(backgroundColor = Color.White),
            shape = RoundedCornerShape(10.dp)
        )
        {

            Row(verticalAlignment = Alignment.CenterVertically)
            {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.width(25.dp)
                )
                Spacer(modifier = Modifier.width(14.dp))
                Text(
                    text = text,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )

            }

        }
    }

    @Composable
    fun Ordivider(borderColor: Color) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Divider(
                modifier = Modifier.weight(1f),
                color = borderColor,
                thickness = 1.dp
            )
            Text(
                text = "Or Login With",
                fontSize = 14.sp,
                modifier = Modifier.padding(horizontal = 8.dp),
                color = borderColor
            )
            Divider(
                modifier = Modifier.weight(1f),
                color = borderColor,
                thickness = 1.dp
            )


        }


    }

    @Composable
    fun CustomTextField(
        value: String,
        onValueChange: (String) -> Unit,
        label: String,
        textColor: Color,
        keyboardType: KeyboardType = KeyboardType.Text
    ) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            shape = RoundedCornerShape(10.dp),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),

            colors = TextFieldDefaults.outlinedTextFieldColors(
                backgroundColor = Color.White,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                textColor = textColor,
                unfocusedLabelColor = textColor
            ),
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, CircleShape)
        )


    }
}

