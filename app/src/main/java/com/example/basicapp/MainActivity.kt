gitpackage com.example.basicapp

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun FullScreen(modifier: Modifier = Modifier){
    Column(
        modifier = Modifier
            .fillMaxSize()
    ){
        NavBottom()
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
            .height(height = 90.dp)
            .background(Color(color = 0xFF00025e))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.home),
                contentDescription = "Home Icon",
                modifier = Modifier
                    .size(size = 45.dp)
            )

            Text(
                text = "Home",
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.menu),
                contentDescription = "Menu Icon",
                modifier = Modifier
                    .size(size = 45.dp)
            )

            Text(
                text = "Menu",
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.search),
                contentDescription = "Search Icon",
                modifier = Modifier
                    .size(size = 45.dp)
            )

            Text(
                text = "Search",
                fontSize = 15.sp,
                color = Color.White
            )
        }


        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.help),
                contentDescription = "Help Icon",
                modifier = Modifier
                    .size(size = 45.dp)
            )

            Text(
                text = "Help",
                fontSize = 15.sp,
                color = Color.White
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.settings),
                contentDescription = "Settings Icon",
                modifier = Modifier
                    .size(size = 45.dp)
            )

            Text(
                text = "Settings",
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


//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.AccountCircle
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material.icons.filled.List
//import androidx.compose.material.icons.filled.Search
//import androidx.compose.material.icons.filled.ShoppingCart
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Modifier
//import androidx.compose.foundation.layout.padding
//import androidx.compose.ui.graphics.Color
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            BottomNavApp()
//        }
//    }
//}
//
//@Composable
//fun BottomNavApp() {
//    var selectedIndex by remember { mutableStateOf(0) }
//
//    Scaffold(
//        modifier = Modifier.fillMaxSize(),
//        bottomBar = {
//            NavigationBar(
//                containerColor = Color(0xFF2196F3) // Material Blue 500
//            ) {
//
//                NavigationBarItem(
//                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
//                    label = { Text("Home") },
//                    selected = selectedIndex == 0,
//                    onClick = { selectedIndex = 0 }
//                )
//                NavigationBarItem(
//                    icon = { Icon(Icons.Default.Search, contentDescription = "Search") },
//                    label = { Text("Search") },
//                    selected = selectedIndex == 1,
//                    onClick = { selectedIndex = 1 }
//                )
//                NavigationBarItem(
//                    icon = { Icon(Icons.Default.List, contentDescription = "Categories") },
//                    label = { Text("Categories") },
//                    selected = selectedIndex == 2,
//                    onClick = { selectedIndex = 2 }
//                )
//                NavigationBarItem(
//                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Cart") },
//                    label = { Text("Cart") },
//                    selected = selectedIndex == 3,
//                    onClick = { selectedIndex = 3 }
//                )
//                NavigationBarItem(
//                    icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Account") },
//                    label = { Text("Account") },
//                    selected = selectedIndex == 4,
//                    onClick = { selectedIndex = 4 }
//                )
//            }
//        }
//    ) { innerPadding ->
//        // Main screen content
//        Text(
//            text = "Selected tab: $selectedIndex",
//            modifier = Modifier.padding(innerPadding)
//        )
//    }
//}