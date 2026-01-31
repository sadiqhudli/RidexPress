package com.sadiqteam.ridexpress.features

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sadiqteam.ridexpress.R
import com.sadiqteam.ridexpress.compunds.RidesText
import com.sadiqteam.ridexpress.ui.theme.RidexPressTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen() {

    val scroll= rememberScrollState()
    Column(modifier = Modifier.fillMaxSize()
        .padding(vertical = 16.dp, horizontal = 16.dp).verticalScroll(scroll))
    {
        Box(modifier = Modifier.fillMaxWidth().heightIn(55.dp))
        {

            Text(
                text = "Premium Quality Service",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                )
            )

        }

        Box(modifier = Modifier.fillMaxWidth().heightIn(120.dp),
            contentAlignment = Alignment.Center)
        {
            Image(
                painter = painterResource(id = R.drawable.img,),
                contentDescription = "",
                modifier = Modifier.fillMaxWidth().size(150.dp),
                //  alignment = ,
                contentScale = ContentScale.Fit,
            )

        }

        Spacer(modifier = Modifier.height(4.dp))



        Text(
            text = "About Us",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B) // Dark blue/slate color
            )
        )


        Spacer(modifier = Modifier.height(4.dp))

        Text("Reliable Airport \nPickup and Drop \nServices",
            fontSize = 18.sp,
            fontFamily =
                androidx.compose.ui.text.font.FontFamily.Default,
            textAlign = TextAlign.Start,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(4.dp))


        Card(
            modifier = Modifier.fillMaxWidth().heightIn(100.dp).border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White,)
        )
        {

            Column(modifier = Modifier.padding(8.dp)) {
                RidesText(string = "Founded in 2024, Ridexpress is Bangalore's trusted  alternative\n  to bangalore taxis and public transportation",
                    textAlign = TextAlign.Center, color = Color.Black)

            }

        }
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth().heightIn(100.dp).border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White,)
        )
        {

            Column(modifier = Modifier.padding(8.dp)) {
                RidesText(string = "Founded in 2024, Ridexpress is Bangalore's trusted  alternative\n  to bangalore taxis and public transportation",
                    textAlign = TextAlign.Center, color = Color.Black)

            }

        }

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth().heightIn(100.dp).border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White,)
        )
        {

            Column(modifier = Modifier.padding(8.dp)) {
                RidesText(string = "Founded in 2024, Ridexpress is Bangalore's trusted  alternative\n  to bangalore taxis and public transportation",
                    textAlign = TextAlign.Center, color = Color.Black)

            }

        }


        Spacer(modifier = Modifier.height(16.dp))

        Box(modifier = Modifier.fillMaxWidth().height(20.dp),
            contentAlignment = Alignment.Center)
        {

            Row() {

                RidesText(
                    string = "Our ",
                    textAlign = TextAlign.Center, color = Color.Black
                )
                RidesText(
                    string = "Mission ",
                    textAlign = TextAlign.Center, color = Color.Yellow
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth().heightIn(100.dp).border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White,)
        )
        {

            Column(modifier = Modifier.padding(8.dp)) {
                RidesText(string = "Our mission at Ridexpress is to provide safe, reliable,and efficient transportation solutions that prioritize customer convenience and satisfaction.",
                    textAlign = TextAlign.Center, color = Color.Black)

            }

        }


        Box(modifier = Modifier.fillMaxWidth().height(20.dp),
            contentAlignment = Alignment.Center)
        {

            Row() {

                RidesText(
                    string = "Our  ",
                    textAlign = TextAlign.Center, color = Color.Black
                )
                RidesText(
                    string = "Milestones ",
                    textAlign = TextAlign.Center, color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))


        Card(
            modifier = Modifier.fillMaxWidth().heightIn(100.dp).border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White,)
        )
        {

            Row(modifier = Modifier.fillMaxWidth().padding(4.dp), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center)
            {

                    Image(
                        painter = painterResource(id = R.drawable.img,),
                        contentDescription = "",
                        modifier = Modifier.size(56.dp).clip(shape = CircleShape),
                        //  alignment = ,
                        contentScale = ContentScale.Fit,
                    )
                Spacer(modifier = Modifier.width(8.dp))
                RidesText(string = "Distance Milestone",
                    textAlign = TextAlign.Center, color = Color.Black)
            }

            Column(modifier = Modifier.padding(8.dp)) {
                RidesText(string = "Offering a range of essential transportation services, including instant booking and reliable rides.",
                    textAlign = TextAlign.Center, color = Color.Black)


            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth().heightIn(100.dp).border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White,)
        )
        {

            Row(modifier = Modifier.fillMaxWidth().padding(4.dp), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center)
            {

                Image(
                    painter = painterResource(id = R.drawable.img,),
                    contentDescription = "",
                    modifier = Modifier.size(56.dp).clip(shape = CircleShape),
                    //  alignment = ,
                    contentScale = ContentScale.Fit,
                )
                Spacer(modifier = Modifier.width(8.dp))
                RidesText(string = "Core Services",
                    textAlign = TextAlign.Center, color = Color.Black)
            }

            Column(modifier = Modifier.padding(8.dp)) {
                RidesText(string = "Reaching the impressive milestone of 1 million kilometers safely covered by RideExpress cabs.",
                    textAlign = TextAlign.Center, color = Color.Black)


            }

        }
    }

}


@Preview(showBackground = true)
@Composable
fun AboutScreenPreview() {
    RidexPressTheme {
        AboutScreen()
    }
}