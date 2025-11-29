package nieves.jaime.primera_app.ui.theme.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun LazyHorizontalGridExample () {
    LazyHorizontalGrid(modifier = Modifier.fillMaxSize().background(Color.LightGray).padding(8.dp),
        rows = GridCells.Fixed(3))
    {
        items(100) {
            Text(
                modifier = Modifier.padding(8.dp),
                text = "Item number $it"
            )
        }
    }
}