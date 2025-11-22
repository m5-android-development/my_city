package dev.wailin.mycity.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import dev.wailin.mycity.R
import dev.wailin.mycity.model.Category
import dev.wailin.mycity.model.Recommendation

@Composable
fun RecommendationDetailsScreen(
    recommendation: Recommendation?,
    category: Category?,
    modifier: Modifier = Modifier,
) {

    if (category == null || recommendation == null) {
        Box(modifier = modifier) {
            Text(
                text = stringResource(R.string.empty_recommendation_detail),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.spacing_lg))
            )
        }
        return
    }

    Column(
        modifier = modifier
            .fillMaxHeight(),
    ) {
        AsyncImage(
            model = recommendation.thumbnailUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
        )

        Column(
            modifier = Modifier
                .padding(
                    top = dimensionResource(R.dimen.spacing_md),
                    start = dimensionResource(R.dimen.spacing_md),
                    end = dimensionResource(R.dimen.spacing_md),
                )
        ) {
            Text(
                text = recommendation.title,
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                text = stringResource(
                    R.string.hash_tag,
                    category.name
                ),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .padding(bottom = dimensionResource(R.dimen.spacing_md))
            )

            Text(
                text = stringResource(
                    R.string.rating_label_with_count,
                    recommendation.rating ?: 0,
                    recommendation.ratingCount ?: 0,
                ),
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .padding(bottom = dimensionResource(R.dimen.spacing_sm))
            )

            Text(
                text = recommendation.shortDescription,
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(
                text = recommendation.description,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}