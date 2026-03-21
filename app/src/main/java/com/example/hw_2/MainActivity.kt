package com.example.hw_2

import androidx.compose.material3.Tab
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TabRow
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlin.Int
import kotlin.String

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RecipesApp()
                }
            }
        }
    }
}
data class Recipes(
    val id: Int,
    val title: String,
    val category: String,
    val time: String,
    val complexity: String,
    val status: RecipesStatus,
)

data class RecipesDetails(
    val id: Int,
    val title: String,
    val description: String,
    val ingredients: String,
    val time: String,
    val complexity: String,
)

enum class RecipesStatus{
    PLANNED,
    COOKING,
    DONE
}


val recipesList = listOf(
    Recipes(1, "Пицца Маргарита", "Основное блюдо", "2 часа", "Средняя", RecipesStatus.PLANNED),
    Recipes(2, "Лазанья Болоньезе", "Основное блюдо", "3-4 часа", "Высокая", RecipesStatus.PLANNED),
    Recipes(3, "Риботто", "Основное блюдо", "40 минут", "Средняя", RecipesStatus.PLANNED),
    Recipes(4, "Брускетта", "Антипасти ", "15 минут", "Легкая", RecipesStatus.PLANNED),
    Recipes(5, "Карбонара", "Основное блюдо", "30 минут", "Средняя", RecipesStatus.PLANNED),
    Recipes(6, "Равиоли с рикоттой и шпинатом", "Основное блюдо", "1.5 часа", "Высокая", RecipesStatus.PLANNED),
    Recipes(7, "Минестроне", "Первое блюдо", "1 час", "Средняя", RecipesStatus.PLANNED),
    Recipes(8, "Тигровые креветки по-итальянски", "Второе блюдо", "25 минут", "Легкая", RecipesStatus.PLANNED),
    Recipes(9, "Оссобуко", "Второе блюдо", "2.5 - 3 часа", "Высокая", RecipesStatus.PLANNED),
    Recipes(10, "Капрезе", "Салат", "10 минут", "Легкая", RecipesStatus.PLANNED),
    Recipes(11, "Полента", "Основное блюдо", "40-50 минут", "Средняя", RecipesStatus.PLANNED),
    Recipes(12, "Каннеллони с мясом", "Основное блюдо", "1.5 часа", "Средняя", RecipesStatus.PLANNED),
    Recipes(13, "Фриттата", "Завтрак", "30 минут", "Легкая", RecipesStatus.PLANNED),
    Recipes(14, "Тирамису", "Десерт", "40 минут", "Средняя", RecipesStatus.PLANNED),
    Recipes(15, "Панна Котта", "Десерт", "20 минут", "Легкая", RecipesStatus.PLANNED),
)

val recipesDetailsList = listOf(
    RecipesDetails(
        id = 1,
        title = "Пицца Маргарита",
        description = "Классическая неаполитанская пицца, символизирующая цвета итальянского флага: красный (томатный соус), белый (моцарелла) и зеленый (базилик). Тонкое, эластичное тесто с хрустящими бортиками (корничоне).",
        ingredients = "Мука тип «00», вода, дрожжи, соль, оливковое масло, томатный соус (passata), моцарелла (лучше фиор ди латте), свежий базилик.",
        time = "2 часа",
        complexity = "Средняя",
    ),
    RecipesDetails(
        id = 2,
        title = "Лазанья Болоньезе",
        description = "Сытное и эффектное блюдо из Эмилии-Романьи. Слои листов пасты, переложенные мясным соусом болоньезе, сливочным соусом бешамель и сыром пармезан, запеченные до золотистой корочки.",
        ingredients = "Листы для лазаньи, говяжий фарш, панчетта, соус бешамель, томатная паста, морковь, сельдерей, лук, красное вино, пармезан, оливковое масло.",
        time = "3-4 часа",
        complexity = "Высокая",
    ),
    RecipesDetails(
        id = 3,
        title = "Риботто",
        description = "Золотистое кремовое ризотто, классика Милана. Свой знаменитый цвет и тонкий аромат оно приобретает благодаря добавлению шафрана. Подается как самостоятельное блюдо или как гарнир к ососбуко.",
        ingredients = "Рис сорта Арборио или Карнароли, шафран, говяжий бульон, лук, белое вино, сливочное масло, пармезан.",
        time = "40 минут",
        complexity = "Средняя",
    ),
    RecipesDetails(
        id = 4,
        title = "Брускетта",
        description = "Традиционная итальянская закуска из поджаренного на гриле хлеба, натертого чесноком и политого оливковым маслом. Самая популярная вариация — с помидорами и базиликом.",
        ingredients = "Чиабатта или другой деревенский хлеб, чеснок, оливковое масло Extra Virgin, помидоры, свежий базилик, соль.",
        time = "15 минут",
        complexity = "Легкая",
    ),
    RecipesDetails(
        id = 5,
        title = "Карбонара ",
        description = " Культовая паста из Рима. Секрет блюда — в нежной текстуре соуса, который получается из смеси яиц, сыра и жира от гуанчиале (вяленой свиной щековины). Никаких сливок в оригинальном рецепте нет.",
        ingredients = "Спагетти, гуанчиале (или панчетта), яйца, сыр Пекорино Романо, черный перец, соль.",
        time = "30 минут",
        complexity = "Средняя",
    ),
    RecipesDetails(
        id = 6,
        title = "Равиоли с рикоттой и шпинатом",
        description = "Итальянские пельмени (паста фаршита). Тончайшее тесто, в которое завернута нежная начинка из рикотты, шпината и пармезана. Подаются с растопленным сливочным маслом и шалфеем или легким томатным соусом.",
        ingredients = "Для теста: мука, яйца. Для начинки: рикотта, шпинат, пармезан, мускатный орех, соль, перец.",
        time = "1.5 часа",
        complexity = "Высокая",
    ),
    RecipesDetails(
        id = 7,
        title = "Минестроне",
        description = "Густой итальянский овощной суп, который варят «из того, что есть в кладовке». Рецепт меняется по сезонам и регионам, но основа всегда — бобовые и разнообразные свежие овощи.",
        ingredients = "Лук, морковь, сельдерей, кабачки, картофель, помидоры, фасоль (свежая или консервированная), бульон, пармезан (для подачи), песто (по желанию).",
        time = "1 час",
        complexity = "Средняя",
    ),
    RecipesDetails(
        id = 8,
        title = "Тигровые креветки по-итальянски",
        description = "Простое, но изысканное блюдо. Креветки быстро обжариваются на сильном огне с чесноком, острым перцем и большим количеством оливкового масла, а затем сбрызгиваются лимоном и посыпаются петрушкой.",
        ingredients = "Крупные тигровые креветки, чеснок, перец чили, оливковое масло, лимон, петрушка, соль.",
        time = "25 минут",
        complexity = "Легкая",
    ),
    RecipesDetails(
        id = 9,
        title = "Оссобуко ",
        description = "Миланское фирменное блюдо: толстые поперечные срезы телячьей голяшки, тушеные в овощах, белом вине и бульоне до полной мягкости. Главное лакомство — костный мозг в центре куска.",
        ingredients = "Телячья голяшка (эскалопы с косточкой), лук, морковь, сельдерей, белое вино, бульон, мука, цедра лимона, чеснок, петрушка (для гремолаты).",
        time = "2.5 - 3 часа",
        complexity = "Высокая",
    ),
    RecipesDetails(
        id = 10,
        title = "Капрезе",
        description = "Легендарный салат с острова Капри. Сочетание спелых помидоров, мягкой моцареллы и свежих листьев базилика, приправленных оливковым маслом, солью и перцем. Максимальная простота и польза.",
        ingredients = "Помидоры, моцарелла (шарики), свежий базилик, оливковое масло Extra Virgin, соль, черный перец.",
        time = "10 минут",
        complexity = "Легкая",
    ),
    RecipesDetails(
        id = 11,
        title = "Полента",
        description = "Традиционное блюдо северной Италии из кукурузной муки. Представляет собой круто заваренную кашу, которую подают мягкой (cremosa) или дают ей застыть, а затем обжаривают. Отличный гарнир к тушеному мясу или грибам.",
        ingredients = "Кукурузная мука (крупного или мелкого помола), вода, соль, сливочное масло, сыр (по желанию).",
        time = "40-50 минут",
        complexity = "Средняя",
    ),
    RecipesDetails(
        id = 12,
        title = "Каннеллони с мясом",
        description = "Крупные трубочки из пасты, наполненные начинкой (чаще всего мясной, шпинатной или рикоттой), уложенные в форму, залитые соусом бешамель и томатным соусом, запеченные под слоем сыра.",
        ingredients = "Трубочки каннеллони (готовые или требующие варки), говяжий/свиной фарш, лук, чеснок, томатный соус, соус бешамель, моцарелла, пармезан.",
        time = "1.5 часа",
        complexity = "Средняя",
    ),
    RecipesDetails(
        id = 13,
        title = "Фриттата",
        description = "Итальянский омлет, который готовят на плите, а затем запекают в духовке или переворачивают. Отличается от классического омлета плотной структурой и большим количеством начинки: овощи, сыр, мясо или макароны.",
        ingredients = "Яйца, пармезан, кабачки или другие овощи, лук, оливковое масло, соль, перец.",
        time = "30 минут",
        complexity = "Легкая",
    ),
    RecipesDetails(
        id = 14,
        title = "Тирамису ",
        description = "Знаменитый итальянский десерт без выпечки. Слои печенья Савоярди, пропитанного эспрессо, и нежного крема из маскарпоне, взбитого с яйцами и сахаром. Сверху посыпается горьким какао-порошком.",
        ingredients = "Сыр маскарпоне, печенье Савоярди, яйца, сахар, крепкий эспрессо, какао-порошок, немного ликера (по желанию).",
        time = "40 минут",
        complexity = "Средняя",
    ),
    RecipesDetails(
        id = 15,
        title = "Панна Котта",
        description = "«Вареные сливки» из региона Пьемонт. Нежный, шелковистый десерт из сливок, сахара и ванили, загущенных желатином. Подается обычно с ягодным соусом (кули), карамелью или шоколадным топпингом.",
        ingredients = "Жирные сливки, сахар, ваниль (стручок или экстракт), желатин, вода. Для соуса: ягоды, сахар.",
        time = "20 минут",
        complexity = "Легкая",
    ),
)

data class RecipesListUiState(
    val recipeList: List<Recipes> = recipesList,
    val searchQuery: String = "",
    val selectedFilter: RecipesStatus? = null,
    val totalCount: Int = recipesList.size,
    val plannedCount: Int = recipesList.count{ it.status == RecipesStatus.PLANNED },
    val cookingCount: Int = recipesList.count{ it.status == RecipesStatus.COOKING },
    val doneCount: Int = recipesList.count{ it.status == RecipesStatus.DONE },
){
    val filteredRecipes: List<Recipes>
        get() = recipeList.filter { recipe ->
            val matchesSearch = searchQuery.isBlank() ||
                    recipe.title.contains(searchQuery, ignoreCase = true)
            val matchesFilter = selectedFilter == null ||
                    recipe.status == selectedFilter
            matchesFilter && matchesSearch
        }

    fun updatedRecipeStatus (recipeId: Int): RecipesListUiState{
        val updateRecipeList = recipeList.map { recipe ->
            if (recipe.id == recipeId){
                recipe.copy(status = getNextStatus(recipe.status))
            } else{
                recipe
            }
        }
        return this.copy(
            recipeList = updateRecipeList,
            totalCount = updateRecipeList.size,
            plannedCount = updateRecipeList.count { it.status == RecipesStatus.PLANNED },
            cookingCount = updateRecipeList.count { it.status == RecipesStatus.COOKING },
            doneCount = updateRecipeList.count { it.status == RecipesStatus.DONE }
        )
    }

    private fun getNextStatus(currentStatus: RecipesStatus): RecipesStatus{
        return when (currentStatus) {
            RecipesStatus.PLANNED -> RecipesStatus.COOKING
            RecipesStatus.COOKING -> RecipesStatus.DONE
            RecipesStatus.DONE -> RecipesStatus.PLANNED
        }
    }
}

class RecipesViewModal : ViewModel() {
    var uiState by mutableStateOf(RecipesListUiState())
        private set

    fun onSearchChange(newValue: String){
        uiState = uiState.copy(searchQuery = newValue)
    }

    fun onFilterChange(filter: RecipesStatus?){
        uiState = uiState.copy(selectedFilter = filter)
    }

    fun onNextStatus(recipeId: Int){
        uiState = uiState.updatedRecipeStatus(recipeId)
    }

    fun getRecipeDetailsById(id: Int): RecipesDetails?{
        return recipesDetailsList.find { it.id == id }
    }
}

object RecipesRoutes {
    const val LIST_ROUTE = "list"
    const val DETAILS_ROUTE = "details"
    const val RECIPE_ID_ARG = "recipeId"
    const val DETAILS_ROUTE_PATTERN = "$DETAILS_ROUTE/{$RECIPE_ID_ARG}"
    fun details(recipeId: Int): String = "$DETAILS_ROUTE/$recipeId"
}
@Composable
fun RecipesApp() {
    val recipesViewModal: RecipesViewModal = viewModel()
    val uiState = recipesViewModal.uiState
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = RecipesRoutes.LIST_ROUTE){
        composable(RecipesRoutes.LIST_ROUTE){
            RecipesListScreen(
                recipesList = uiState.filteredRecipes,
                totalCount = uiState.totalCount,
                plannedCount = uiState.plannedCount,
                cookingCount = uiState.cookingCount,
                doneCount = uiState.doneCount,
                searchQuery = uiState.searchQuery,
                selectedFilter = uiState.selectedFilter,
                onSearchChange = recipesViewModal::onSearchChange,
                onFilterChange = recipesViewModal::onFilterChange,
                onRecipeClick = { recipeId -> navController.navigate(RecipesRoutes.details(recipeId)) },
                onNextStatus = recipesViewModal::onNextStatus
            )
        }

        composable(route = RecipesRoutes.DETAILS_ROUTE_PATTERN, listOf(
            navArgument(RecipesRoutes.RECIPE_ID_ARG) { type = NavType.IntType}
        )) { backStackEntry ->
            val recipeId: Int? = backStackEntry.arguments?.getInt(RecipesRoutes.RECIPE_ID_ARG)

            RecipesDetailsScreen(
                recipesDetails = recipeId?.let(recipesViewModal::getRecipeDetailsById),
                onBackClick = { navController.navigateUp()}
            )
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipesListScreen(
    recipesList: List<Recipes>,
    totalCount: Int,
    plannedCount: Int,
    cookingCount: Int,
    doneCount: Int,
    searchQuery: String,
    selectedFilter: RecipesStatus?,
    onSearchChange: (String) -> Unit,
    onFilterChange: (RecipesStatus?) -> Unit,
    onRecipeClick: (Int) -> Unit,
    onNextStatus: (Int) -> Unit
){
    Scaffold(
        topBar = { TopAppBar(title = { Text("Итальянские блюда")})}
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Введите название блюда")},
                singleLine = true,
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Статистика по всем блюдам")

            StatisticBlock(
                total = totalCount,
                planned = plannedCount,
                cooking = cookingCount,
                done = doneCount
            )

            FilterTabs(
                selectedFilter = selectedFilter,
                onFilterSelected = onFilterChange
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (recipesList.isEmpty()){
                Text("Не нашли ничего подходящего :(")
            } else {
                LazyColumn( verticalArrangement = Arrangement.spacedBy(8.dp) ) {
                    items(items = recipesList, key = { it.id }) { item ->
                        RecipeCard(
                            recipe = item,
                            onClick = { onRecipeClick(item.id) },
                            onNextStatus = { onNextStatus(item.id)}
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatisticBlock(
    total: Int,
    planned: Int,
    cooking: Int,
    done: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = "Статистика рецептов",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Всего:", fontWeight = FontWeight.Medium)
                Text(
                    text = "$total",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$planned",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D47A1),
                        fontSize = 20.sp
                    )
                    Text("В планах", fontSize = 11.sp)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$cooking",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E20),
                        fontSize = 20.sp
                    )
                    Text("Готовлю", fontSize = 11.sp)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$done",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE65100),
                        fontSize = 20.sp
                    )
                    Text("Готово", fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
fun FilterTabs(
    selectedFilter: RecipesStatus?,
    onFilterSelected: (RecipesStatus?) -> Unit,
    modifier: Modifier = Modifier
){
    val tabs = listOf<RecipesStatus?>(null) + RecipesStatus.entries
    val tabTitles = mapOf(
        null to "Все",
        RecipesStatus.PLANNED to "В планах",
        RecipesStatus.COOKING to "Готовлю",
        RecipesStatus.DONE to "Готово"
    )

    TabRow(
        selectedTabIndex = tabs.indexOf(selectedFilter).coerceAtLeast(0),
        modifier = modifier.padding(horizontal = 5.dp)
    ) {
        tabs.forEach { status ->
            Tab(
                selected = selectedFilter == status,
                onClick = { onFilterSelected(status) },
                text = { Text(
                    text = tabTitles[status]!!,
                    maxLines = 1,
                    softWrap = false)}
            )
        }
    }
}

@Composable
fun StatusBadge(status: RecipesStatus) {
    val (backgroundColor, textColor, text) = when (status) {
        RecipesStatus.PLANNED -> Triple(
            Color(0xFFE3F2FD),
            Color(0xFF0D47A1),
            "В ПЛАНАХ"
        )
        RecipesStatus.COOKING -> Triple(
            Color(0xFFE8F5E9),
            Color(0xFF1B5E20),
            "ГОТОВЛЮ"
        )
        RecipesStatus.DONE -> Triple(
            Color(0xFFFFF3E0),
            Color(0xFFE65100),
            "ГОТОВО"
        )
    }

    Surface(
        color = backgroundColor,
        shape = MaterialTheme.shapes.small,
        modifier = Modifier.padding(top = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

fun getNextStatusText(status: RecipesStatus): String{
    return when (status) {
        RecipesStatus.PLANNED -> "В ПЛАНАХ"
        RecipesStatus.COOKING -> "ГОТОВЛЮ"
        RecipesStatus.DONE -> "ГОТОВО"
    }
}

@Composable
fun RecipeCard(
    recipe: Recipes,
    onClick: () -> Unit,
    onNextStatus: () -> Unit
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Column(modifier = Modifier.weight(1f)) {
            Text(text = recipe.title, fontWeight = FontWeight.Bold)
            Text("${recipe.category} • Сложность: ${recipe.complexity}")
            Text(text = "Время приготовления: ${recipe.time}")
            Spacer(modifier = Modifier.height(4.dp))
            StatusBadge(status = recipe.status)
        }
        Button(
            onClick = onNextStatus,
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text(getNextStatusText(recipe.status))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipesDetailsScreen(
    recipesDetails: RecipesDetails?,
    onBackClick: () -> Unit
){
    Scaffold(
        topBar = {
            TopAppBar(title = {Text("Детали рецепта")})
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Button(onClick = onBackClick) {
                Text("Назад")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (recipesDetails == null){
                Text("Детали не найдены")
            } else{
                Text(
                    text = recipesDetails.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Время приготовления: ${recipesDetails.time} • Сложность: ${recipesDetails.complexity}")
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Описание",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(recipesDetails.description)
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Ингридиенты",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Medium
                )
                Text(recipesDetails.ingredients)
            }
        }
    }
}