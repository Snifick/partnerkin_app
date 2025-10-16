package com.test.partnerkinapp.presentation.screens.conferences

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.partnerkinapp.data.model.ConferenceItem
import com.test.partnerkinapp.presentation.components.ConferenceCard
import com.test.partnerkinapp.presentation.util.DateUtils
import com.test.partnerkinapp.ui.theme.Background
import com.test.partnerkinapp.ui.theme.TextPrimary
import com.test.partnerkinapp.ui.theme.TextSecondary
import org.koin.androidx.compose.koinViewModel
import com.test.partnerkinapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConferencesScreen(
    onNavigateToDetail: (Int) -> Unit,
    viewModel: ConferencesViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ConferencesContract.Effect.NavigateToDetail -> {
                    onNavigateToDetail(effect.conferenceId)
                }
            }
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(painter = painterResource(R.drawable.ic_back),
                            contentDescription = "back")
                    }
                },
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.conferences_title),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = TextPrimary,
                            lineHeight = 25.sp
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(painter = painterResource(R.drawable.ic_support),
                            contentDescription = "support")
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
                                viewModel.handleEvent(ConferencesContract.Event.Retry)
                            }) {
                                Text(stringResource(R.string.button_retry))
                            }
                        }
                    }
                }
                
                else -> {
                    ConferencesList(
                        conferences = state.conferences,
                        onConferenceClick = { conferenceId ->
                            viewModel.handleEvent(
                                ConferencesContract.Event.OnConferenceClick(conferenceId)
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ConferencesList(
    conferences: List<ConferenceItem>,
    onConferenceClick: (Int) -> Unit
) {
    val context = LocalContext.current
    val groupedConferences = conferences.groupBy { conference ->
        DateUtils.getMonthYear(context, conference.conference.startDate)
    }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        groupedConferences.forEach { (monthYear, conferenceItems) ->
            item {
                if (monthYear.isNotEmpty()) {
                    Text(
                        text = monthYear,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary,
                        lineHeight = 25.sp,
                        modifier = Modifier.padding(start = 20.dp,
                            top = 12.dp, bottom = 4.dp)
                    )
                }
            }
            
            items(conferenceItems) { conferenceItem ->
                ConferenceCard(
                    conference = conferenceItem.conference,
                    onClick = {
                        onConferenceClick(conferenceItem.conference.id)
                    }
                )
            }
            item { Spacer(modifier = Modifier.height(2.dp)) }
        }
    }
}

