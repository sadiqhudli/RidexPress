package com.sadiqteam.ridexpress.model

import com.sadiqteam.ridexpress.R

data class PackageInfo(
    val imageRes: Int,
    val title: String,
    val description: String
)

val packagesList = listOf(
    PackageInfo(
        imageRes = R.drawable.imgblr, 
        title = "BANGALORE TO MYSORE TAXI PACKAGE",
        description = "Book our Bangalore to Mysore taxi for a scenic trip with visits to Mysore Palace, Chamundi Hill, and more. Enjoy a comfortable, hassle-free ride perfect for day trips or weekend getaways. Experience a smooth journey with professional drivers."
    ),
    PackageInfo(
        imageRes = R.drawable.imgblr, 
        title = "BANGALORE TO COORG TAXI PACKAGE",
        description = "Explore the coffee plantations and scenic beauty of Coorg with our taxi package. Visit Abbey Falls, Raja's Seat, and more."
    ),
    PackageInfo(
        imageRes = R.drawable.imgblr,
        title = "BANGALORE TO OOTY TAXI PACKAGE",
        description = "Experience the Queen of Hill Stations, Ooty. Visit Botanical Gardens, Ooty Lake, and enjoy the pleasant weather."
    )
)
