package com.self.mysteps.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.self.mysteps.domain.model.DailyStepGoal


@Composable
fun DailyStepGoalList(
    items: List<DailyStepGoal>
) {

    Column(modifier = Modifier.fillMaxWidth()) {

               LazyColumn(
                   modifier = Modifier
                       .fillMaxWidth()
                       .padding(vertical = 16.dp),
                   contentPadding = PaddingValues(horizontal = 16.dp),
                   verticalArrangement = Arrangement.spacedBy(6.dp)
               ) {
                   items(items) { item ->
                       DailyStepGoalItem(
                           item = item
                       )
                   }
               }
           }

    }












