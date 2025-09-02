package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MemeWithTexts()
                }
            }
        }
    }
}

@Composable
fun MemeWithTexts() {
    val context = LocalContext.current

    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
        val (img1, img2, img3, name, age, link) = createRefs()

        // First Image
        Image(
            painter = painterResource(id = R.drawable.finally_graduated),
            contentDescription = "Finally graduated",
            modifier = Modifier.constrainAs(img1) {
                top.linkTo(parent.top, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        // Second Image
        Image(
            painter = painterResource(id = R.drawable.going_to_get),
            contentDescription = "Going to get",
            modifier = Modifier.constrainAs(img2) {
                top.linkTo(img1.bottom, margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        // Third Image
        Image(
            painter = painterResource(id = R.drawable.experience_required),
            contentDescription = "Experience required",
            modifier = Modifier.constrainAs(img3) {
                top.linkTo(img2.bottom, margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        // Name
        Text(
            text = "Name: Remon Ayman",
            fontSize = 18.sp,
            modifier = Modifier.constrainAs(name) {
                top.linkTo(img3.bottom, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        // Age
        Text(
            text = "Age: 20",
            fontSize = 18.sp,
            modifier = Modifier.constrainAs(age) {
                top.linkTo(name.bottom, margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        // LinkedIn clickable
        Text(
            text = "LinkedIn Profile",
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .constrainAs(link) {
                    top.linkTo(age.bottom, margin = 8.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .clickable {
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.linkedin.com/in/remon-ayman-49a5882a7")
                    )
                    context.startActivity(intent)
                }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MemeWithTextsPreview() {
    MyApplicationTheme {
        MemeWithTexts()
    }
}
