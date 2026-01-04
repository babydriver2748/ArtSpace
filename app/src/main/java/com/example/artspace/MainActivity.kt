package com.example.artspace

import android.graphics.PathDashPathEffect
import android.media.Image
import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Magenta
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                ImageButtonUI(modifier = Modifier)
            }
        }
    }
}

open class ArtWork(img: Painter, title: String, artist: String, year: String) {
    val Img = img
    val Title = title
    val Artist = artist
    val Year = year
}

@Composable
fun ImageButtonUI(modifier: Modifier) {
    val art1 = ArtWork(
        painterResource(R.drawable.mona_lisa), "Mona Lisa", "Leonardo da Vinci", "1503–1506"
    )
    val art2 = ArtWork(
        painterResource(R.drawable.vangogh_starry_night),
        "The Starry Night",
        "Vincent van Gogh",
        "1889"
    )
    val art3 = ArtWork(
        painterResource(R.drawable.the_persistence_of_memory),
        "The Persistence of Memory",
        "Salvador Dalí",
        "1931"
    )
    val art4 = ArtWork(
        painterResource(R.drawable._665_girl_with_a_pearl_earring),
        "Girl with a Pearl Earring",
        "Johannes Vermeer",
        "1665"
    )
    val art5 = ArtWork(
        painterResource(R.drawable.the_scream__oil), "The Scream", "Edvard Munch", "1893"
    )
    var artValue: ArtWork = art1;
    var artState by remember { mutableStateOf(1) }
    when (artState) {
        1 -> artValue = art1
        2 -> artValue = art2
        3 -> artValue = art3
        4 -> artValue = art4
        5 -> artValue = art5
    }
    ArtUI(
        artValue, { artState++ }, { if (artState > 1) artState-- }, artState, modifier = Modifier
    )
}

@Composable
fun ArtUI(
    art: ArtWork, onNext: () -> Unit, onPrevious: () -> Unit, currentState: Int, modifier: Modifier
) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .padding(all = 16.dp)
            .fillMaxSize().verticalScroll(
                enabled = true,
                state = scrollState
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = art.Img,
            contentDescription = null,
            contentScale = ContentScale.FillHeight,
            modifier = Modifier
                .padding(16.dp)
                .size(350.dp)
                .shadow(
                    elevation = 22.dp,
                    shape = RoundedCornerShape(12.dp),
                    ambientColor = Color.Black,
                    clip = false
                )
                .border(
                    width = 30.dp,
                    color = Color.White,
                )
                .clip(RoundedCornerShape(12.dp))

        )
        Column(
            modifier = Modifier
                .padding(all = 26.dp)
                .align(Alignment.CenterHorizontally)
                .background(color = Color(0xFFDADAE0)),
        ) {
            Text(
                text = art.Title,
                fontWeight = FontWeight.Thin,
                fontSize = 30.sp,
                minLines = 1,
                modifier = Modifier.padding(horizontal = 10.dp)
            )
            Text(
                text = "${art.Artist.format(FontWeight.SemiBold)} (${art.Year.format(FontWeight.Thin)})",
                fontSize = 15.sp,
                minLines = 1,
                modifier = Modifier.padding(horizontal = 10.dp)
            )
        }
        Spacer(modifier.height(25.dp))
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
                .align(alignment = Alignment.End),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (currentState > 1) {
                Button(onClick = onPrevious) {
                    Text(text = "Previous")
                }
            }
            if (currentState < 5) {
                Button(onClick = onNext) {
                    Text(text = "Next")
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        ImageButtonUI(modifier = Modifier)

    }
}