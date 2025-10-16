package com.test.partnerkinapp.presentation.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import com.test.partnerkinapp.data.model.ConferenceDetail
import com.test.partnerkinapp.presentation.util.DateUtils
import com.test.partnerkinapp.ui.theme.Background
import com.test.partnerkinapp.ui.theme.ButtonBlue
import com.test.partnerkinapp.ui.theme.GrayBackground
import com.test.partnerkinapp.ui.theme.TextPrimary
import com.test.partnerkinapp.ui.theme.TextSecondary
import com.test.partnerkinapp.ui.theme.TextTertiary
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConferenceDetailScreen(
    conferenceId: Int,
    onNavigateBack: () -> Unit,
    viewModel: ConferenceDetailViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    
    LaunchedEffect(conferenceId) {
        viewModel.handleEvent(
            ConferenceDetailContract.Event.LoadConferenceDetail(conferenceId)
        )
    }
    
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ConferenceDetailContract.Effect.NavigateBack -> {
                    onNavigateBack()
                }
            }
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = {
                        viewModel.handleEvent(ConferenceDetailContract.Event.NavigateBack)
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                            tint = TextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = Background
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                state.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                
                state.error != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(
                                text = state.error ?: stringResource(R.string.error_unknown),
                                color = MaterialTheme.colorScheme.error
                            )
                            Button(onClick = {
                                viewModel.handleEvent(ConferenceDetailContract.Event.Retry)
                            }) {
                                Text(stringResource(R.string.button_retry))
                            }
                        }
                    }
                }
                
                state.conference != null -> {
                    ConferenceDetailContent(conference = state.conference!!)
                }
            }
        }
    }
}

@Composable
private fun ConferenceDetailContent(
    conference: ConferenceDetail
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = conference.type.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = TextPrimary,
                lineHeight = 22.sp
            )
            
            Text(
                text = conference.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 29.sp
            )
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        AsyncImage(
            model = conference.image.url,
            contentDescription = conference.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(219.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            conference.categories.forEach { category ->
                Box(
                    modifier = Modifier
                        .background(
                            color = GrayBackground,
                            shape = RoundedCornerShape(60.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category.name,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary,
                        lineHeight = 15.sp
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_calendar),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = ButtonBlue
                )
                Text(
                    text = formatConferenceDate(conference),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSecondary,
                    lineHeight = 26.sp
                )
            }
            
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_location_big),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = ButtonBlue
                )
                Text(
                    text = if (conference.format == "offline") {
                        "${conference.city}, ${conference.country}"
                    } else {
                        stringResource(R.string.format_online)
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSecondary,
                    lineHeight = 26.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(28.dp))
        
        if (!conference.registerUrl.isNullOrEmpty()) {
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ButtonBlue
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.button_register),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White,
                    lineHeight = 22.sp,
                    modifier = Modifier.padding(vertical = 6.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        Text(
            text = stringResource(R.string.related_events_title),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary,
            lineHeight = 25.sp
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        RelatedEventsPlaceholder()
        
        Spacer(modifier = Modifier.height(24.dp))
        
        if (!conference.about.isNullOrEmpty()) {
            Text(
                text = stringResource(R.string.about_event_title),
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                lineHeight = 25.sp
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = conference.about,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                color = TextPrimary,
                lineHeight = 24.sp
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = stringResource(R.string.key_opportunities_title, conference.name),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                lineHeight = 22.sp
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = stringResource(R.string.key_opportunities_text),
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                color = TextPrimary,
                lineHeight = 24.sp
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = stringResource(R.string.useful_for_title, conference.name),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                lineHeight = 22.sp
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = stringResource(R.string.useful_for_text),
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                color = TextPrimary,
                lineHeight = 24.sp
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = stringResource(R.string.invitation_text, conference.name),
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                color = TextPrimary,
                lineHeight = 24.sp
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RelatedEventsPlaceholder() {
    val context = LocalContext.current
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        repeat(3) { index ->
            RelatedEventItem(
                title = when (index) {
                    0 -> context.getString(R.string.placeholder_event_1)
                    1 -> context.getString(R.string.placeholder_event_1)
                    else -> context.getString(R.string.placeholder_event_2)
                },
                rating = when (index) {
                    0 -> null
                    1 -> context.getString(R.string.placeholder_rating_1)
                    else -> context.getString(R.string.placeholder_rating_2)
                },
                isNew = index == 0
            )
            
            if (index < 2) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(GrayBackground)
                )
            }
        }
    }
}

@Composable
private fun RelatedEventItem(
    title: String,
    rating: String?,
    isNew: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isNew) {
                Box(
                    modifier = Modifier
                        .background(
                            color = GrayBackground,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 5.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = stringResource(R.string.badge_new),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = ButtonBlue,
                        lineHeight = 15.sp
                    )
                }
            }
            
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (isNew) TextTertiary else TextSecondary,
                lineHeight = 22.sp
            )
        }
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (rating != null) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_star),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color(0xFFFF9900)
                    )
                    Text(
                        text = rating,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextSecondary.copy(alpha = 0.7f),
                    )
                }
            }
            
            Text(
                text = "›",
                fontSize = 20.sp,
                color = if (isNew) ButtonBlue else TextSecondary.copy(alpha = 0.35f)
            )
        }
    }
}

@Composable
private fun formatConferenceDate(conference: ConferenceDetail): String {
    val context = LocalContext.current
    val (startDay, startMonth) = remember{ DateUtils.formatDate(context, conference.startDate) }
    val (endDay, endMonth) = remember { DateUtils.formatDate(context, conference.endDate) }
    val startYear = remember { DateUtils.getYear(conference.startDate) }
    
    return if (conference.oneday == 1) {
        "$startYear $startMonth"
    } else {
        "$startDay $startMonth - $endDay $endMonth"
    }
}

