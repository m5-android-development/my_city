package dev.wailin.mycity.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import dev.wailin.mycity.R
import dev.wailin.mycity.data.DataSource
import dev.wailin.mycity.model.Category

@Composable
fun CityScreen(
    categories: List<Category>,
    onCategorySelect: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        verticalArrangement = Arrangement
            .spacedBy(dimensionResource(R.dimen.spacing_sm)),
        modifier = modifier
            .fillMaxHeight()
    ) {
        items(categories) { category ->
            CategoryListItem(
                category = category,
                onCategorySelect = onCategorySelect,
                modifier = Modifier,
            )
        }

        item {
            Spacer(
                modifier = Modifier.height(dimensionResource(R.dimen.spacing_xl))
            )
        }
    }
}

@Composable
fun CategoryListItem(
    category: Category,
    onCategorySelect: (Category) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = { onCategorySelect(category) },
        modifier = modifier
            .height(dimensionResource(R.dimen.content_size)),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(dimensionResource(R.dimen.spacing_md))
        ) {
            Icon(
                imageVector = category.icon,
                contentDescription = null,
                modifier = Modifier.size(dimensionResource(R.dimen.spacing_lg))
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = dimensionResource(R.dimen.spacing_md))
            ) {
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = category.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun CategoryListPreview() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        CityScreen(
            categories = DataSource().categories,
            onCategorySelect = {},
            modifier = Modifier.padding(innerPadding)
        )
    }
}