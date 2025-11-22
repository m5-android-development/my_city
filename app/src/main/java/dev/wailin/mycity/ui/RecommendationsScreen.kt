package dev.wailin.mycity.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import dev.wailin.mycity.R
import dev.wailin.mycity.model.Recommendation

@Composable
fun RecommendationsScreen(
    recommendations: List<Recommendation>,
    onRecommendationSelect: (Recommendation) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .fillMaxHeight(),
    ) {
        if (recommendations.isEmpty()) {
            item {
                Text(
                    text = stringResource(R.string.empty_recommendations),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .padding(dimensionResource(R.dimen.spacing_md))
                )
            }
        }

        items(recommendations) { recommendation ->
            RecommendationListItem(
                recommendation = recommendation,
                onRecommendationSelect = onRecommendationSelect,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_xl)))
        }
    }
}

@Composable
fun RecommendationListItem(
    recommendation: Recommendation,
    onRecommendationSelect: (Recommendation) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = { onRecommendationSelect(recommendation) },
        modifier = modifier
            .height(dimensionResource(R.dimen.content_size)),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = recommendation.thumbnailUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.weight(1f)
            )

            Column(
                modifier = Modifier
                    .weight(2f)
                    .padding(start = dimensionResource(R.dimen.spacing_md))
            ) {
                Text(
                    text = recommendation.title,
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = stringResource(R.string.rating_label, recommendation.rating ?: 0),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(bottom = dimensionResource(R.dimen.spacing_sm))
                )
                Text(
                    text = recommendation.shortDescription,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}