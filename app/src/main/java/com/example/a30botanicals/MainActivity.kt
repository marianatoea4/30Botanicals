package com.example.a30botanicals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.a30botanicals.classes.FlowerItem
//import com.example.a30botanicals.ui.theme._30DaysOfBotanicalsTheme
import com.example.a30botanicals.classes.Datasource
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.a30botanicals.R
import com.example.a30botanicals.ui.theme._30BotanicalsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _30BotanicalsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    BotanicalsApp()
                }
            }
        }
    }
}


@Composable
fun FlowerDescription(
    @StringRes flowerDesc: Int,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.about),
            style = MaterialTheme.typography.labelMedium
        )

        Text(
            text = stringResource(flowerDesc),
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
fun FlowerItemCard(flowerItem: FlowerItem, modifier: Modifier = Modifier) {

    var expanded by remember { mutableStateOf(false) }

    val color by animateColorAsState(
        targetValue = if (expanded) Color(0xFF869F8A)
        else Color(0xFFA8C7AC),
    )

    Card(
        modifier = modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_small)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFA8C7AC)
        )
    ) {
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                )
                .background(color = color)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxSize()
                    .padding(start = dimensionResource(R.dimen.padding_small))

            ) {
                    Image(
                        painterResource(flowerItem.image),
                        contentDescription = stringResource(flowerItem.name),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(dimensionResource(R.dimen.image_size))
                            .padding(dimensionResource(R.dimen.padding_medium))
                            .clip(CircleShape)

                    )


                Column(
                    modifier = Modifier
                        .padding(dimensionResource(R.dimen.padding_small))
                ) {
                    Text(
                        text = LocalContext.current.getString(flowerItem.name),
                        style = MaterialTheme.typography.displayMedium

                    )

                    Text(
                        text = LocalContext.current.getString(flowerItem.scientificName),
                        style = MaterialTheme.typography.displaySmall
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                FlowerItemButton(
                    expanded = expanded,
                    onClick = { expanded = !expanded }
                )
            }

            if (expanded) {
                FlowerDescription(
                    flowerItem.description,
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.padding_medium),
                        top = dimensionResource(R.dimen.padding_small),
                        end = dimensionResource(R.dimen.padding_medium),
                        bottom = dimensionResource(R.dimen.padding_medium)
                    )
                )
            }
        }
    }

}


@Composable
fun FlowerItemList(flowerItemList: List<FlowerItem>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(flowerItemList) { flowerItem ->
            FlowerItemCard(
                flowerItem = flowerItem,
                )

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    modifier = Modifier
                        .size(dimensionResource(id = R.dimen.image_size))
                        .padding(dimensionResource(id = R.dimen.padding_medium)),
                    painter = painterResource(R.drawable.logo2),
                    contentDescription = null
                )

                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge
                )
            }
        },
        modifier = modifier
    )
}

@Composable
private fun FlowerItemButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = stringResource(R.string.expand_button_content_description),
            tint = MaterialTheme.colorScheme.secondary
        )
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BotanicalsApp() {
    val layoutDirection = LocalLayoutDirection.current

    Scaffold(
        topBar = {
            TopAppBar()
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(innerPadding)
                .padding(
                    start = WindowInsets.safeDrawing.asPaddingValues()
                        .calculateStartPadding(layoutDirection),
                    end = WindowInsets.safeDrawing.asPaddingValues()
                        .calculateEndPadding(layoutDirection),
                )
        ) {
            FlowerItemList(
                flowerItemList = Datasource().loadFlowerItems()
            )
        }
    }
}

@Preview
@Composable
fun FlowerAppPreviewLight() {
    _30BotanicalsTheme(darkTheme = false) {
        BotanicalsApp()
    }
}

@Preview
@Composable
fun FlowerAppPreviewDark() {
    _30BotanicalsTheme(darkTheme = true) {
        BotanicalsApp()
    }
}