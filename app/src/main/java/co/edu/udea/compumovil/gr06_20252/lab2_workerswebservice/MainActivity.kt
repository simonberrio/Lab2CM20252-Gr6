package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.rememberNavController
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.components.DrawerContent
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.components.LocaleHelper
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.navigation.MaterialCatalogNavHost
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.navigation.Section
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.theme.Lab2WorkersWebServiceTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab2WorkersWebServiceTheme {
                val navController = rememberNavController()
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                // Estado para la sección, idioma y tipografía
                var selectedSection by remember { mutableStateOf<Section>(Section.Home) }
                var selectedLanguage by remember { mutableStateOf("Español") }
                val context = LocalContext.current
                val localizedContext = remember(selectedLanguage) {
                    LocaleHelper.setLocale(context, selectedLanguage)
                }

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        DrawerContent(
                            selectedSection = selectedSection,
                            onSectionSelected = {
                                selectedSection = it
                                scope.launch { drawerState.close() }
                                navController.navigate(it.route)
                            }
                        )
                    }
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = { Text(selectedSection.title) },
                                navigationIcon = {
                                    IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                                    }
                                }
                            )
                        }
                    ) { innerPadding ->
                        MaterialCatalogNavHost(
                            navController = navController,
                            modifier = Modifier.padding(innerPadding),
                            selectedLanguage = selectedLanguage,
                            onLanguageChange = { selectedLanguage = it }
                        )
                    }
                }
            }
        }
    }
}