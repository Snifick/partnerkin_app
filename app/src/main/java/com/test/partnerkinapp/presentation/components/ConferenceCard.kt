package com.test.partnerkinapp.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DatePickerState
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.test.partnerkinapp.R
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
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val (startDay, startMonth) =  remember { DateUtils.formatDate(context, conference.startDate) }
    val (endDay, endMonth) =  remember { DateUtils.formatDate(context, conference.endDate) }
    val startYear = remember { DateUtils.getYear(conference.startDate) }
    val isCancelled = remember{ conference.status == "canceled" }
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = if (isCancelled) CardBackgroundCancelled else CardBackground,
                shape = RoundedCornerShape(16.dp)
            )
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            if (isCancelled) {
                Box(
                    modifier = Modifier
                        .padding(top = 3.dp, bottom = 10.dp)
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
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = StatusCancelled,
                            lineHeight = 15.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = conference.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextSecondary,
                lineHeight = 29.sp,
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(104.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(104.dp)
                        .background(
                            color = if (isCancelled) 
                                Color(0xFFFF3333).copy(alpha = 0.06f) 
                            else 
                                Color(0xFF456AEF).copy(alpha = 0.04f),
                            shape = RoundedCornerShape(12.dp)
                        )
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = conference.image.url,
                        contentDescription = conference.name,
                        modifier = Modifier
                            .weight(1f)
                            .height(104.dp)
                            .clip(RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)),
                        contentScale = ContentScale.Crop
                    )
                    
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (conference.oneday == 1) {
                            Text(
                                text = startYear,
                                fontSize = 40.sp,
                                fontWeight = FontWeight.Light,
                                color = TextPrimary,
                                lineHeight = 56.sp,
                                letterSpacing = (-0.8).sp
                            )
                            Text(
                                text = startMonth,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Normal,
                                color = TextPrimary.copy(alpha = 0.6f),
                                lineHeight = 17.sp
                            )
                        } else {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = startDay,
                                        fontSize = 40.sp,
                                        fontWeight = FontWeight.Light,
                                        color = TextPrimary,
                                        lineHeight = 56.sp,
                                        letterSpacing = (-0.8).sp
                                    )
                                    Text(
                                        text = startMonth,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Normal,
                                        color = TextPrimary.copy(alpha = 0.6f),
                                        lineHeight = 17.sp
                                    )
                                }
                                
                                Text(
                                    text = "-",
                                    fontSize = 40.sp,
                                    fontWeight = FontWeight.Light,
                                    color = TextPrimary,
                                    lineHeight = 56.sp,
                                    letterSpacing = (-0.8).sp
                                )
                                
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = endDay,
                                        fontSize = 40.sp,
                                        fontWeight = FontWeight.Light,
                                        color = TextPrimary,
                                        lineHeight = 56.sp,
                                        letterSpacing = (-0.8).sp
                                    )
                                    Text(
                                        text = endMonth,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Normal,
                                        color = TextPrimary.copy(alpha = 0.6f),
                                        lineHeight = 17.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                conference.categories.take(3).forEach { category ->
                    Box(
                        modifier = Modifier
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(60.dp)
                            )
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = category.name,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextSecondary,
                            lineHeight = 15.sp
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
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
                    text = if (conference.format == "offline") {
                        "${conference.city}, ${conference.country}"
                    } else {
                        stringResource(R.string.format_online)
                    },
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = TextSecondary,
                    lineHeight = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

