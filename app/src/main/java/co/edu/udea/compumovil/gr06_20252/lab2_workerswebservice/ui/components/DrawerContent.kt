package co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.R
import co.edu.udea.compumovil.gr06_20252.lab2_workerswebservice.ui.navigation.Section

@Composable
fun DrawerContent(
    selectedSection: Section,
    onSectionSelected: (Section) -> Unit
) {
    ModalDrawerSheet {
        Text(
            text = "Menú",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.home_title)) },
            selected = selectedSection == Section.Home,
            onClick = { onSectionSelected(Section.Home) }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.catalog_title)) },
            selected = selectedSection == Section.Catalog,
            onClick = { onSectionSelected(Section.Catalog) }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.cart_title)) },
            selected = selectedSection == Section.Cart,
            onClick = { onSectionSelected(Section.Cart) }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.settings_title)) },
            selected = selectedSection == Section.Settings,
            onClick = { onSectionSelected(Section.Settings) }
        )
    }
}