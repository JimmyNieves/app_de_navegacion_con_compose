package nieves.jaime.primera_app.ui.theme.componentes

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.modifier.ModifierLocal

@Preview (widthDp = 100, heightDp =100)
@Composable
fun notifPrev() {
    miNotificacion(num =10)
}

@Composable
fun miNotificacion(num:Int) {
    Box (modifier = Modifier.size(100.dp), contentAlignment = Alignment.Center)
    {
        Icon (
            modifier = Modifier.size(80.dp),
            imageVector = Icons.Outlined.Notifications,
            contentDescription = null,
            tint = Color.Green
        )
        Text (text = num.toString())
    }
}



