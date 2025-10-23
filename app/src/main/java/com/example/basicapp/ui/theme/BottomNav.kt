package com.example.basicapp.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basicapp.FullScreen
import com.example.basicapp.NavBottom
import com.example.basicapp.R



@Composable
fun FullScreen(modifier: Modifier = Modifier){
    Column(
        modifier = Modifier
            .fillMaxSize()
    ){
        NavTop()
        NavBottom()
    }
}

@Composable
fun NavTop(modifier: Modifier = Modifier) {
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
    ){

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .background(color = Color.Black)
                .fillMaxWidth()
                .height(65.dp)
        ){
            Image(
                painterResource(R.drawable.home),
                contentDescription = "Home Icon",
                modifier = Modifier
                    .size(54.dp)
                    .background(color = Color.White)
            )
            Text(
                "Undefined",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White


            )
            Image(
                painterResource(R.drawable.menu),
                contentDescription = "Menu Icon",
                modifier = Modifier
                    .size(54.dp)
                    .background(color = Color.White)

            )


        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .background(color = Color.White)
                .fillMaxWidth()
                .height(65.dp)
        ){
            Text(
                "Following",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Popular",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Recent",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

        }
        Button(
            onClick = {
            }
        ) { }
    }
}

@Composable
fun NavBottom(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
            .height(90.dp)
            .background(Color(0xFF00025e))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painterResource(R.drawable.home),
                "Home Icon",
                modifier = Modifier
                    .size(45.dp)
            )

            Text(
                "Home",
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painterResource(R.drawable.menu),
                "Menu Icon",
                modifier = Modifier
                    .size(45.dp)
            )

            Text(
                "Menu",
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painterResource(R.drawable.search),
                "Search Icon",
                modifier = Modifier
                    .size(45.dp)
            )

            Text(
                "Search",
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painterResource(R.drawable.help),
                "Help Icon",
                modifier = Modifier
                    .size(45.dp)
            )

            Text(
                "Help",
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painterResource(R.drawable.settings),
                "Settings Icon",
                modifier = Modifier
                    .size(45.dp)
            )

            Text(
                "Settings",
                fontSize = 15.sp,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DisplayUI(modifier: Modifier = Modifier){
    FullScreen()
}