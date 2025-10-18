package com.test.partnerkinapp.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.test.partnerkinapp.R
import com.test.partnerkinapp.data.model.Category
import com.test.partnerkinapp.data.model.Conference
import com.test.partnerkinapp.presentation.util.DateUtils
import com.test.partnerkinapp.ui.theme.CardBackground
import com.test.partnerkinapp.ui.theme.CardBackgroundCancelled
import com.test.partnerkinapp.ui.theme.StatusCancelled
import com.test.partnerkinapp.ui.theme.TextPrimary
import com.test.partnerkinapp.ui.theme.TextSecondary

@Composable
fun ConferenceCard(
    conference: Conference,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val isCancelled = remember { conference.status == "canceled" }
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = cardBackgroundColor(isCancelled),
                shape = RoundedCornerShape(16.dp)
            )
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (isCancelled) {
                CancelledBadge()
            }
            
            ConferenceTitle(name = conference.name)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            ConferenceImageWithDate(
                conference = conference,
                isCancelled = isCancelled
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            CategoryTags(categories = conference.categories)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            LocationInfo(conference = conference)
        }
    }
}

@Composable
private fun CancelledBadge() {
    Box(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = StatusCancelled,
                shape = RoundedCornerShape(60.dp)
            )
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_energy_red),
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = StatusCancelled
            )
            Text(
                text = stringResource(R.string.status_cancelled),
                style = MaterialTheme.typography.labelLarge,
                color = StatusCancelled
            )
        }
    }
}

@Composable
private fun ConferenceTitle(name: String) {
    Text(
        text = name,
        style = MaterialTheme.typography.headlineLarge,
        color = TextSecondary
    )
}

@Composable
private fun ConferenceImageWithDate(
    conference: Conference,
    isCancelled: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
            .background(
                color = imageBackgroundColor(isCancelled),
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ConferenceImage(
                imageUrl = conference.image.url,
                contentDescription = conference.name,
                modifier = Modifier.weight(1f)
            )
            
            DateDisplay(
                conference = conference,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ConferenceImage(
    imageUrl: String,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    AsyncImage(
        model = imageUrl,
        contentDescription = contentDescription,
        modifier = modifier
            .height(104.dp)
            .clip(RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun DateDisplay(
    conference: Conference,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val (startDay, startMonth) = remember { DateUtils.formatDate(context, conference.startDate) }
    val (endDay, endMonth) = remember { DateUtils.formatDate(context, conference.endDate) }
    val startYear = remember { DateUtils.getYear(conference.startDate) }
    
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (conference.oneday == 1) {
            DateColumn(
                dayOrYear = startYear,
                month = startMonth
            )
        } else {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.Top
            ) {
                DateColumn(
                    dayOrYear = startDay,
                    month = startMonth
                )
                
                Text(
                    text = "-",
                    style = MaterialTheme.typography.displayLarge,
                    color = TextPrimary
                )
                
                DateColumn(
                    dayOrYear = endDay,
                    month = endMonth
                )
            }
        }
    }
}

@Composable
private fun DateColumn(
    dayOrYear: String,
    month: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = dayOrYear,
            style = MaterialTheme.typography.displayLarge,
            color = TextPrimary
        )
        Text(
            text = month,
            style = MaterialTheme.typography.labelSmall,
            color = TextPrimary.copy(alpha = 0.6f)
        )
    }
}

@Composable
private fun CategoryTags(categories: List<Category>) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.horizontalScroll(rememberScrollState())
    ) {
        categories.take(3).forEach { category ->
            CategoryTag(name = category.name)
        }
    }
}

@Composable
private fun CategoryTag(name: String) {
    Box(
        modifier = Modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(60.dp)
            )
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.labelLarge,
            color = TextSecondary
        )
    }
}

@Composable
private fun LocationInfo(conference: Conference) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_location_small),
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = TextPrimary
        )
        Text(
            text = locationText(conference),
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
    }
}

@Composable
private fun locationText(conference: Conference): String {
    return if (conference.format == "offline") {
        "${conference.city}, ${conference.country}"
    } else {
        stringResource(R.string.format_online)
    }
}

private fun cardBackgroundColor(isCancelled: Boolean): Color {
    return if (isCancelled) CardBackgroundCancelled else CardBackground
}

private fun imageBackgroundColor(isCancelled: Boolean): Color {
    return if (isCancelled) {
        Color(0xFFFF3333).copy(alpha = 0.06f)
    } else {
        Color(0xFF456AEF).copy(alpha = 0.04f)
    }
}
