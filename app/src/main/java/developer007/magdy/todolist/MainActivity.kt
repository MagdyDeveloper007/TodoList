package developer007.magdy.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Box(
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxSize()
                    .background(Color.Green)
            ) {
                Row(
                    modifier = Modifier
                        .padding(25.dp)
                        .background(Color.Red)
                ) {

                    MyItem()
                }

            }

        }
    }
}

@Composable
fun RowScope.MyItem() {
    var count by remember {
        mutableStateOf(0)
    }
    val name = "magdy! "
    println("counter redrawn")
    Row(
        modifier = Modifier
            .background(Color.Red)
            .padding(25.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween

    ) {
        Text(
            text = name,
            modifier = Modifier.basicMarquee()
        )
        Text(
            text = "$count",
            modifier = Modifier.clickable {
                println("counter clicked")
                count++
            }
        )
    }


}
