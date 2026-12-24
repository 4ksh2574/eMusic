/*
 * eMusic creator footer.
 */

package com.axo.emusic.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.axo.emusic.ui.theme.typo
import com.axo.emusic.utils.VersionManager

@Composable
fun CreatorFooter() {
    val muted = MaterialTheme.colorScheme.onSurfaceVariant
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(36.dp))
        Text(
            text = "HANDCRAFTED BY",
            style = typo().bodyMedium.copy(
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 2.8.sp,
            ),
            color = muted,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(5.dp))
        Text(
            text = "Λκsη Sαnκηyααn",
            style = typo().titleLarge.copy(
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.4.sp,
            ),
            color = muted,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "EMUSIC • VERSION ${VersionManager.getVersionName()}",
            style = typo().bodyMedium.copy(
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.1.sp,
            ),
            color = muted,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(9.dp))
        Text(
            text = "An Alpnαx product",
            style = typo().bodyMedium.copy(letterSpacing = 1.5.sp),
            color = muted.copy(alpha = 0.82f),
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(38.dp))
    }
}
