package com.sadiqteam.ridexpress.features
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sadiqteam.ridexpress.ui.theme.RidexPressTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO */ },
                containerColor = Color.White,
                contentColor = Color(0xFFD4AF37)
            ) {
                Icon(Icons.Default.Phone, contentDescription = "Call")
            }
        },
        content = { paddingValues ->
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(Color.Black)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    TabRowSection()
                    BookRideCard()
                }
            }
        }
    )
}

@Composable
fun TabRowSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 8.dp, vertical = 8.dp),
    ) {
        TabButton(text = "Airport", isSelected = true, modifier = Modifier.weight(1f))
        TabButton(text = "Local", isSelected = false, modifier = Modifier.weight(1f))
        TabButton(text = "Packages", isSelected = false, modifier = Modifier.weight(1f))
        TabButton(text = "Outstation", isSelected = false, modifier = Modifier.weight(1f))
    }
}

@Composable
fun TabButton(text: String, isSelected: Boolean, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .padding(4.dp)
            .background(
                color = if (isSelected) Color(0xFFD4AF37) else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Black,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            fontSize = 12.sp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookRideCard() {
    var tripType by remember { mutableStateOf("One Way") }
    var pickupLocation by remember { mutableStateOf("Kempegowda International Ai") }
    var dropoffLocation by remember { mutableStateOf("") }
    var pickupDate by remember { mutableStateOf("01/31/26") }
    var pickupTime by remember { mutableStateOf("03:03 PM") }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 0.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Book Your Ride",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B) // Dark blue/slate color
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Trip Type Radio Buttons
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Trip Type:", fontWeight = FontWeight.SemiBold, color = Color.DarkGray)
                Spacer(modifier = Modifier.width(8.dp))
                RadioButton(
                    selected = tripType == "One Way",
                    onClick = { tripType = "One Way" },
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFD4AF37))
                )
                Text(text = "One Way", modifier = Modifier.clickable { tripType = "One Way" })
                Spacer(modifier = Modifier.width(16.dp))
                RadioButton(
                    selected = tripType == "Round Trip",
                    onClick = { tripType = "Round Trip" },
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFD4AF37))
                )
                Text(text = "Round Trip", modifier = Modifier.clickable { tripType = "Round Trip" })
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Pickup Location
            InputLabel(text = "Pick Up Location:")
            OutlinedTextField(
                value = pickupLocation,
                onValueChange = { pickupLocation = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Pick Up Location") },
                trailingIcon = { Icon(Icons.Default.Place, contentDescription = null, tint = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFD4AF37),
                    unfocusedBorderColor = Color.LightGray
                )
            )

            // Swap Icon
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
               // Use a resource or standard icon for swap
               // Icon(painter = painterResource(id = R.drawable.ic_swap), contentDescription = "Swap", tint = Color(0xFFD4AF37))
               // Fallback if no resource: Two arrows or Rotate 90
               Text("⇅", fontSize = 24.sp, color = Color(0xFFD4AF37), fontWeight = FontWeight.Bold)
            }

            // Drop Off Location
            InputLabel(text = "Drop Off Location:")
            OutlinedTextField(
                value = dropoffLocation,
                onValueChange = { dropoffLocation = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Type Location") },
                trailingIcon = { Icon(Icons.Default.Place, contentDescription = null, tint = Color.LightGray) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFD4AF37),
                    unfocusedBorderColor = Color.LightGray
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Date
            InputLabel(text = "Pick Up Date:")
            OutlinedTextField(
                value = pickupDate,
                onValueChange = { },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = { /* Calendar icon if needed, explicitly not in image inside box, but maybe hidden? Image shows no icon inside date box but plain text */ },
                shape = RoundedCornerShape(12.dp),
                 colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFD4AF37),
                    unfocusedBorderColor = Color.LightGray
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Time
            InputLabel(text = "Pick Up Time:")
            OutlinedTextField(
                value = pickupTime,
                onValueChange = { },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
             //   trailingIcon = { Icon(Icons.Default.Schedule, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                 colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFD4AF37),
                    unfocusedBorderColor = Color.LightGray
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Book Now Button
            Button(
                onClick = { /* TODO */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37)),
                shape = RoundedCornerShape(28.dp)
            ) {
                 Text(
                    text = "BOOK NOW", 
                    fontSize = 16.sp, 
                    fontWeight = FontWeight.Bold,
                    color = Color.White // Text is dark in image? NO, looks like maybe dark or white. Let's stick to standard contrast.
                    // Image button text color looks dark actually.
                )
                 Spacer(modifier = Modifier.width(8.dp))
                 Icon(Icons.Default.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
fun InputLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium.copy(
            fontWeight = FontWeight.Medium,
            color = Color.DarkGray
        ),
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

// Wrapper for TextField colors to keep code clean above
//@Composable
object OutlinedTextFieldDefaults {
    @Composable
    fun colors(
        focusedBorderColor: Color,
        unfocusedBorderColor: Color
    ) = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
        focusedBorderColor = focusedBorderColor,
        unfocusedBorderColor = unfocusedBorderColor,
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent
    )
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    RidexPressTheme {
        HomeScreen()
    }
}
