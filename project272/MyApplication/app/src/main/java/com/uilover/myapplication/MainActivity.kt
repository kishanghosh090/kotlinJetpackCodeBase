package com.uilover.myapplication

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout

// --- 2. Data & Colors ---

object AppColor {
    val Purple = Color(0xFF521C98)
    val LightPurple = Color(0xFFF0E9FA)
    val BgGray = Color(0xFFF8F8F8)
    val TextGray = Color(0xFF5E5E5E)
    val OverlayBlack = Color(0x90000000)
}

data class CourseItem(
    val title: String,
    val name: String,
    val price: Int,
    val score: Double,
    val picUrl: Int
)

data class CategoryItem(val title: String, val icon: Int)

data class BottomMenuItem(val label: String, val icon: Int)

// --- 1. File Setup ---

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set FLAG_LAYOUT_NO_LIMITS
        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )

        setContent {
            MyUI()
        }
    }
}

// --- 3. Composable Specifications ---

@Composable
@Preview
fun MyUI() {
    Scaffold(
        bottomBar = { MyBottomBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color.White)
                .verticalScroll(rememberScrollState())
        ) {
            SearchRow()
            Banner()
            Categories()
            PopularCoursesHeader()
            ItemList()
            Spacer(modifier = Modifier.height(24.dp)) // Extra scroll space
        }
    }
}

@Composable
fun SearchRow() {
    var text by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .padding(top = 60.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = text,
            onValueChange = { text = it },
            placeholder = { Text("Search...", color = AppColor.TextGray) },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.search_icon),
                    contentDescription = "Search",
                    tint = AppColor.Purple
                )
            },
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .weight(1f)
                .border(1.dp, AppColor.Purple, CircleShape)
                .clip(CircleShape),
            shape = RoundedCornerShape(10.dp) // Although CircleShape is applied to clip/border, TextField uses shape param
        )

        Spacer(modifier = Modifier.width(16.dp))

        Image(
            painter = painterResource(id = R.drawable.bell),
            contentDescription = "Notification",
            modifier = Modifier.size(48.dp).padding(8.dp)
        )
    }
}

@Composable
fun Banner() {
    ConstraintLayout(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .height(160.dp)
            .background(AppColor.Purple, RoundedCornerShape(10.dp))
    ) {
        val (img, text, btn) = createRefs()

        Image(
            painter = painterResource(id = R.drawable.girl2),
            contentDescription = "Banner Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.constrainAs(img) {
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                end.linkTo(parent.end)
            }
        )

        Text(
            text = "Advanced certification\nprogram for you",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(start = 16.dp, top = 24.dp)
                .constrainAs(text) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
        )

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(backgroundColor = AppColor.LightPurple),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .padding(start = 16.dp, top = 8.dp)
                .constrainAs(btn) {
                    top.linkTo(text.bottom)
                    start.linkTo(text.start)
                }
        ) {
            Text("Buy Now", color = AppColor.Purple)
        }
    }
}

@Composable
fun Categories() {
    val categories = listOf(
        CategoryItem("Business", R.drawable.cat1),
        CategoryItem("Creative", R.drawable.cat2),
        CategoryItem("Coding", R.drawable.cat3),
        CategoryItem("Gaming", R.drawable.cat4)
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Category",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "See all",
                color = AppColor.Purple,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            categories.forEach { item ->
                Column(
                    modifier = Modifier.weight(0.25f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .background(AppColor.LightPurple, RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = item.icon),
                            contentDescription = item.title,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = item.title,
                        color = AppColor.TextGray,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Composable
fun PopularCoursesHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Popular Courses",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Text(
            text = "See all",
            color = AppColor.TextGray,
            fontSize = 14.sp
        )
    }
}

@Composable
fun ItemList() {
    val items = listOf(
        CourseItem("UI Design", "Sophia", 45, 4.8, R.drawable.pic1),
        CourseItem("Python Pro", "David", 60, 4.5, R.drawable.pic2),
        CourseItem("Web Dev", "Michael", 55, 4.9, R.drawable.pic1)
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items) { item ->
            CourseItemView(item)
        }
    }
}

@Composable
fun CourseItemView(item: CourseItem) {
    // Root Column
    Column(
        modifier = Modifier
            .width(250.dp)
            .height(250.dp)
            .shadow(3.dp, RoundedCornerShape(10.dp))
            .background(Color.White, RoundedCornerShape(10.dp))
    ) {
        // Child ConstraintLayout
        ConstraintLayout(modifier = Modifier.fillMaxSize()) {
            val (topImg, title, profile, name, price, scoreRow) = createRefs()

            // Image: Top of parent
            Image(
                painter = painterResource(id = item.picUrl),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
                    .constrainAs(topImg) {
                        top.linkTo(parent.top)
                    }
            )

            // Title Text: Overlay on Image bottom
            Text(
                text = item.title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColor.OverlayBlack)
                    .padding(8.dp)
                    .constrainAs(title) {
                        bottom.linkTo(topImg.bottom)
                    }
            )

            // Owner Section: Image
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = null,
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .constrainAs(profile) {
                        top.linkTo(topImg.bottom, margin = 8.dp)
                        start.linkTo(parent.start, margin = 8.dp)
                    }
            )

            // Owner Section: Name
            Text(
                text = item.name,
                fontSize = 12.sp,
                color = AppColor.TextGray,
                modifier = Modifier.constrainAs(name) {
                    top.linkTo(profile.top)
                    start.linkTo(profile.end, margin = 8.dp)
                    bottom.linkTo(profile.bottom)
                }
            )

            // Price: Below owner
            Text(
                text = "$${item.price}",
                color = AppColor.Purple,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier.constrainAs(price) {
                    top.linkTo(profile.bottom, margin = 4.dp) // Adjusted for visual fit below owner
                    start.linkTo(parent.start, margin = 8.dp)
                    bottom.linkTo(parent.bottom, margin = 8.dp)
                }
            )

            // Score: Bottom-end
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.constrainAs(scoreRow) {
                    bottom.linkTo(parent.bottom, margin = 8.dp)
                    end.linkTo(parent.end, margin = 8.dp)
                }
            ) {
                Text(
                    text = item.score.toString(),
                    fontSize = 12.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    painter = painterResource(id = R.drawable.star),
                    contentDescription = null,
                    tint = Color(0xFFFFC107), // Gold/Yellow for star
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
fun MyBottomBar() {
    val bottomMenuItems = listOf(
        BottomMenuItem("Explorer", R.drawable.btn_1),
        BottomMenuItem("Wishlist", R.drawable.btn_2),
        BottomMenuItem("My Course", R.drawable.btn_3),
        BottomMenuItem("Account", R.drawable.btn_4)
    )
    var selectedIndex by remember { mutableStateOf(0) }

    BottomAppBar(
        cutoutShape = CircleShape,
        backgroundColor = AppColor.BgGray,
        elevation = 0.dp
    ) {
        bottomMenuItems.forEachIndexed { index, item ->
            BottomNavigationItem(
                selected = selectedIndex == index,
                onClick = { selectedIndex = index },
                icon = {
                    Icon(
                        painter = painterResource(id = item.icon),
                        contentDescription = item.label,
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(text = item.label, fontSize = 10.sp)
                },
                selectedContentColor = AppColor.Purple,
                unselectedContentColor = AppColor.TextGray
            )
        }
    }
}