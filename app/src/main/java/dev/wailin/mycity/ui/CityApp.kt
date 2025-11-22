package dev.wailin.mycity.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import dev.wailin.mycity.R
import dev.wailin.mycity.data.DataSource
import dev.wailin.mycity.model.Category
import dev.wailin.mycity.model.Recommendation
import dev.wailin.mycity.ui.utils.WindowUiState

enum class CityScreen {
    CATEGORY_LIST,
    RECOMMENDATION_LIST,
    RECOMMENDATION_DETAIL,
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CityAppPreview() {
    CityApp(
        windowSize = WindowWidthSizeClass.Expanded,
    )
}

@Composable
fun CityApp(
    windowSize: WindowWidthSizeClass,
    viewModel: CityViewModel = viewModel(),
) {
    var currentScreen by remember { mutableStateOf(CityScreen.CATEGORY_LIST) }
    var currentWindow by remember { mutableStateOf(WindowUiState.ONE_PANEL) }
    val uiState by viewModel.uiState.collectAsState()

    val dataSource = DataSource()
    val category = uiState.selectedCategory
    val recommendations = dataSource.recommendations.filter {
        it.categoryId == uiState.selectedCategory?.id
    }
    val recommendation = uiState.selectedRecommendation

    when (windowSize) {
        WindowWidthSizeClass.Medium -> {
            currentWindow = WindowUiState.TWO_PANELS
        }

        WindowWidthSizeClass.Expanded -> {
            currentWindow = WindowUiState.THREE_PANELS
        }

        WindowWidthSizeClass.Compact -> {
            currentWindow = WindowUiState.ONE_PANEL
        }

        else -> {
            currentWindow = WindowUiState.ONE_PANEL
        }
    }


    val onCategorySelect = { category: Category ->
        currentScreen = CityScreen.RECOMMENDATION_LIST
        viewModel.selectCategory(category)
    }

    val onRecommendationSelect = { recommendation: Recommendation ->
        currentScreen = CityScreen.RECOMMENDATION_DETAIL
        viewModel.selectRecommendation(recommendation)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            val title = when (currentScreen) {
                CityScreen.CATEGORY_LIST -> stringResource(R.string.app_name)
                CityScreen.RECOMMENDATION_LIST -> stringResource(R.string.choose_recommendation)
                CityScreen.RECOMMENDATION_DETAIL -> recommendation?.title ?: "-"
            }

            CityTopBar(
                title = title,
                shouldShowBackButton = currentScreen != CityScreen.CATEGORY_LIST,
                onBackClick = {
                    when (currentScreen) {
                        CityScreen.RECOMMENDATION_LIST -> {
                            currentScreen = CityScreen.CATEGORY_LIST
                            viewModel.unselectCategory()
                        }

                        CityScreen.RECOMMENDATION_DETAIL -> {
                            currentScreen = CityScreen.RECOMMENDATION_LIST
                            viewModel.unselectRecommendation()
                        }

                        else -> {
                            currentScreen = CityScreen.CATEGORY_LIST
                            viewModel.resetUiState()
                        }
                    }
                },
                modifier = Modifier,
            )
        }
    ) { innerPadding ->
        when (currentWindow) {
            WindowUiState.ONE_PANEL -> {
                OnePanelScreen(
                    currentScreen = currentScreen,
                    category = category,
                    categories = dataSource.categories,
                    recommendations = recommendations,
                    recommendation = recommendation,
                    onCategorySelect = onCategorySelect,
                    onRecommendationSelect = onRecommendationSelect,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            WindowUiState.TWO_PANELS -> {
                TwoPanelsScreen(
                    categories = dataSource.categories,
                    category = category,
                    recommendations = recommendations,
                    recommendation = recommendation,
                    isCityScreen = currentScreen == CityScreen.CATEGORY_LIST,
                    onCategorySelect = onCategorySelect,
                    onRecommendationSelect = onRecommendationSelect,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            else -> {
                ThreePanelsScreen(
                    categories = dataSource.categories,
                    category = category,
                    recommendations = recommendations,
                    recommendation = recommendation,
                    onCategorySelect = onCategorySelect,
                    onRecommendationSelect = onRecommendationSelect,
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun OnePanelScreen(
    categories: List<Category>,
    category: Category?,
    recommendations: List<Recommendation>,
    recommendation: Recommendation?,
    currentScreen: CityScreen,
    onCategorySelect: (Category) -> Unit,
    onRecommendationSelect: (Recommendation) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (currentScreen) {
        CityScreen.CATEGORY_LIST -> {
            CityScreen(
                categories = categories,
                onCategorySelect = onCategorySelect,
                modifier = modifier
                    .padding(
                        top = dimensionResource(R.dimen.spacing_md),
                        start = dimensionResource(R.dimen.spacing_md),
                        end = dimensionResource(R.dimen.spacing_md),
                    ),
            )
        }

        CityScreen.RECOMMENDATION_LIST -> {
            RecommendationsScreen(
                recommendations = recommendations,
                onRecommendationSelect = onRecommendationSelect,
                modifier = modifier
                    .padding(
                        top = dimensionResource(R.dimen.spacing_md),
                        start = dimensionResource(R.dimen.spacing_md),
                        end = dimensionResource(R.dimen.spacing_md),
                    ),
            )
        }

        CityScreen.RECOMMENDATION_DETAIL -> {
            if (category == null || recommendation == null) {
                return
            }
            RecommendationDetailsScreen(
                recommendation = recommendation,
                category = category,
                modifier = modifier,
            )
        }
    }
}

@Composable
fun TwoPanelsScreen(
    categories: List<Category>,
    category: Category?,
    recommendations: List<Recommendation>,
    recommendation: Recommendation?,
    isCityScreen: Boolean,
    onCategorySelect: (Category) -> Unit,
    onRecommendationSelect: (Recommendation) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = modifier,
    ) {
        if (isCityScreen) {
            CityScreen(
                categories = categories,
                onCategorySelect = onCategorySelect,
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        top = dimensionResource(R.dimen.spacing_md),
                        start = dimensionResource(R.dimen.spacing_md),
                        end = dimensionResource(R.dimen.spacing_md),
                    ),
            )
        } else {
            RecommendationsScreen(
                recommendations = recommendations,
                onRecommendationSelect = onRecommendationSelect,
                modifier = Modifier
                    .weight(1f)
                    .padding(
                        top = dimensionResource(R.dimen.spacing_md),
                        start = dimensionResource(R.dimen.spacing_md),
                        end = dimensionResource(R.dimen.spacing_md),
                    ),
            )
        }

        RecommendationDetailsScreen(
            recommendation = recommendation,
            category = category,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
fun ThreePanelsScreen(
    categories: List<Category>,
    category: Category?,
    recommendations: List<Recommendation>,
    recommendation: Recommendation?,
    onCategorySelect: (Category) -> Unit,
    onRecommendationSelect: (Recommendation) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top,
        modifier = modifier.fillMaxSize(),
    ) {
        CityScreen(
            categories = categories,
            onCategorySelect = onCategorySelect,
            modifier = Modifier
                .weight(1f)
                .padding(
                    top = dimensionResource(R.dimen.spacing_md),
                    start = dimensionResource(R.dimen.spacing_md),
                    end = dimensionResource(R.dimen.spacing_md),
                ),
        )

        RecommendationsScreen(
            recommendations = recommendations,
            onRecommendationSelect = onRecommendationSelect,
            modifier = Modifier
                .weight(1f)
                .padding(
                    top = dimensionResource(R.dimen.spacing_md),
                    start = dimensionResource(R.dimen.spacing_md),
                    end = dimensionResource(R.dimen.spacing_md),
                ),
        )

        RecommendationDetailsScreen(
            recommendation = recommendation,
            category = category,
            modifier = Modifier.weight(2f),
        )
    }
}