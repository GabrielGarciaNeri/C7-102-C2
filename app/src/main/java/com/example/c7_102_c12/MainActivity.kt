package com.example.c7_102_c12

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.c7_102_c12.ui.theme.C7102C12Theme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContent{
            UserProfileScreen()
        }
    }
}

// Challenge 4 Session 2
fun getAgeGroup(age: Int): String {
    return when {
        age < 13 -> "Child"
        age in 13..17 -> "Teenager"
        age in 18..59 -> "Adult"
        else -> "Senior"
    }
}

//Challenge 5 Session 2
fun addFriend(friendList: MutableList<String>, newFriend: String) {
    if (!friendList.contains(newFriend)) {
        friendList.add(newFriend)
    }
}

//Challenge 6 Session 2
fun removeFriend(friendList: MutableList<String>, friendName: String) {
    friendList.remove(friendName)
}


@Composable
fun UserProfileScreen(){
    //challenge 3
    var fullName by remember { mutableStateOf(value= "John Smith")}
    var birthDate: String = "1999-04-01"
    var age by remember { mutableIntStateOf(38) }
    var address by remember {mutableStateOf ("P. Sherman, 42 wallaby way, Sydney.")}
    var username by remember {mutableStateOf("@Donjoe")}
    var like by remember {mutableIntStateOf(0)}
    val isVerified: Boolean = true
    //Session 2
    val ageGroup = getAgeGroup(age)
    val friends = remember {mutableStateListOf("Ane", "Luis", "Ed", "Chelsea", "Karen")}

    Surface {
        ProfileContent(
            fullName,
            age,
            birthDate,
            address,
            username,
            isVerified,
            likesCount = like,
            //challenge 4
            onlike = { like++ },
            onChangeUsername = { username = "@newUser123"},
            //Session 2
            ageGroup,
            friends = friends,
            //New Actions
            onAddFriend = {addFriend(friends, "Sophia")},
            onRemoveFriend = { removeFriend(friends, "Karen")}
        )
    }
}


@Composable
fun ProfileContent(
    fullName: String,
    age: Int,
    birthDate: String,
    address: String,
    username: String,
    isVerified: Boolean,
    likesCount: Int,
    onlike: () -> Unit,
    onChangeUsername: () -> Unit,
    ageGroup: String,
    friends: List<String>,
    onAddFriend: () -> Unit,
    onRemoveFriend: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "User Profile",
            modifier = Modifier.padding(30.dp))
        Text(text = "Name: $fullName",
            modifier = Modifier.padding(5.dp))
        //Challenge 1 Session 2
        Text(text = "Birthdate: $birthDate",
            modifier = Modifier.padding(5.dp))
        Text(text = "Age: $age",
            modifier = Modifier.padding(5.dp))
        Text(text = "Address: $address",
            modifier = Modifier.padding(5.dp))
        Text(text = "Username: $username",
            modifier = Modifier.padding(5.dp))
        Text(text = "Likes: $likesCount",
            modifier = Modifier.padding(5.dp))
        Text(text = "Verified: ${if (isVerified) "Yes" else "No"}",
            modifier = Modifier.padding(5.dp))
        Text(text = "Age group: $ageGroup",
            modifier = Modifier.padding(5.dp))
        Text(text = "Friends: ${friends.size}",
            modifier = Modifier.padding(5.dp))

        friends.forEach {
            Text(it,
                modifier = Modifier.padding(5.dp))
        }
        Row(){
            Button(onClick = onlike){
                Text("Like")
            }

            // Challenge 3 Session 2
            Button(onChangeUsername){
                Text("Change Username")
            }
        }
        Row(){
            Button(onClick = onRemoveFriend){
                Text("Remove Friend",
                    modifier = Modifier.padding(2.dp))
            }
            Button(onClick = onAddFriend) {
                Text("Add Friend",
                    modifier = Modifier.padding(2.dp))
            }
        }


    }

}




@Preview(showBackground = true)
@Composable
fun PreviewUserProfile(){
    UserProfileScreen()
}