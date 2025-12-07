package pt.iade.ei.gamestore.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Star

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import pt.iade.ei.gamestore.R


@Composable
fun BottomNavigationBar() {

        NavigationBar {
            NavigationBarItem(
                selected = true,
                onClick = { },
                icon = { Icon(Icons.Outlined.Star, "Featured") },
                label = { Text("Featured") }
            )
            NavigationBarItem(
                selected = false,
                onClick = { },
                icon = { Icon( painter = painterResource(id = R.drawable.outline_archive_24), contentDescription = "History") },
                label = { Text("History") }
            )
            NavigationBarItem(
                selected = false,
                onClick = { },
                icon = { Icon(Icons.Outlined.Person, "Profile") },
                label = { Text("Profile") }
            )
        }
    }


@Preview(showBackground = true)
@Composable
fun PreviewBottomBar() {
    BottomNavigationBar()
}