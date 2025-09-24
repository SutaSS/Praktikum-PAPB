package com.example.paraktikumpapb
import android.content.Context
import android.widget.Space
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun PraktikumPertemuan3 (
    isFollowed : Boolean,
    context : Context,
    count : Int,
    onClickFollow: () -> Unit,
    onClickPlus: () -> Unit,
    onClickMinus: () -> Unit,
    onClickCount : () -> Unit,
    clickCount : Int,
    boxColor : Color
) {


    Column (
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            modifier = Modifier.fillMaxWidth(0.5f).background(Color.Magenta).padding(24.dp),
            contentScale = ContentScale.Fit,
            painter = painterResource(R.drawable.logo),
            contentDescription = "foto profil"
        )
        Spacer(
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "Andika Saktidana Hernadi"
        )
        Spacer(
            modifier = Modifier.padding(4.dp)
        )
        Text(
            text = "235150207111029"
        )
        Spacer(
            modifier = Modifier.padding(4.dp)
        )
        Text(
            text = if (!isFollowed) "Anda belum mengikuti akun ini" else "Anda mengikuti akun ini"
        )
        Spacer(
            modifier = Modifier.padding(4.dp)
        )
        Button(
            onClick = onClickFollow
        ) {
            Text(
                text = if (isFollowed) "Unfollow" else "Follow"
            )
        }
        Spacer(
            modifier = Modifier.padding(4.dp)
        )
        Text("$count")
        Row (
            modifier = Modifier.padding(4.dp),
        ) {
            Button(
                onClick = onClickPlus,
                modifier = Modifier.padding(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFollowed) Color.Green else Color.Red
                )
            ) {
                Text(
                    text = "Plus"
                )
            }
            Spacer(modifier = Modifier.padding(4.dp))
            Button(
                onClick = onClickMinus,
                modifier = Modifier.padding(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isFollowed) Color.Green else Color.Red
                )
            ) {
                Text(
                    text = "Minus"
                )
            }
        }
        Spacer(modifier = Modifier.padding(4.dp))
        Box (
            modifier = Modifier
                .size(200.dp)
                .background(boxColor)
                .clickable{onClickCount()},
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "$clickCount",
                color = Color.White
            )

        }
    }
}
