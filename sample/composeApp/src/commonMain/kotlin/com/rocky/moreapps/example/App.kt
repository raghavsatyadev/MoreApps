@file:OptIn(ExperimentalMaterial3Api::class)

package com.rocky.moreapps.example

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.rocky.moreapps.example.resources.Res
import com.rocky.moreapps.example.resources.app_title
import com.rocky.moreapps.example.resources.ic_apps
import com.rocky.moreapps.example.resources.ic_system_update
import com.rocky.moreapps.example.resources.tab_more_apps
import com.rocky.moreapps.example.resources.tab_updater
import io.github.raghavsatyadev.moreapps.ui.UpdatePromptHost
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** The sample: one tab per library feature. Call `MoreApps.initialize(...)` before this. */
@Composable
public fun App() {
  SampleTheme {
    // One entry per tab; picking a tab swaps the entry, so Back leaves the app.
    val backStack = rememberNavBackStack(SampleNavConfig, MoreAppsRoute)
    val current: NavKey = backStack.last()
    val select: (NavKey) -> Unit = { route -> if (route != current) backStack[backStack.lastIndex] = route }
    val snackbar = remember { SnackbarHostState() }
    Scaffold(
      topBar = { TopAppBar(title = { Text(stringResource(Res.string.app_title)) }) },
      snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
      Column(Modifier.padding(padding)) {
        PrimaryTabRow(selectedTabIndex = if (current == UpdaterRoute) 1 else 0) {
          Tab(
            selected = current == MoreAppsRoute,
            onClick = { select(MoreAppsRoute) },
            text = { Text(stringResource(Res.string.tab_more_apps)) },
            icon = { Icon(painterResource(Res.drawable.ic_apps), contentDescription = null) },
          )
          Tab(
            selected = current == UpdaterRoute,
            onClick = { select(UpdaterRoute) },
            text = { Text(stringResource(Res.string.tab_updater)) },
            icon = { Icon(painterResource(Res.drawable.ic_system_update), contentDescription = null) },
          )
        }
        NavDisplay(
          backStack = backStack,
          onBack = { if (backStack.size > 1) backStack.removeAt(backStack.lastIndex) },
          entryDecorators =
            listOf(
              rememberSaveableStateHolderNavEntryDecorator(),
              rememberViewModelStoreNavEntryDecorator(),
            ),
          entryProvider =
            entryProvider {
              entry<MoreAppsRoute> { MoreAppsTab(snackbar) }
              entry<UpdaterRoute> { UpdaterTab() }
            },
        )
      }
    }
    // The real thing: shows whatever prompt the JSON asks for, on every start.
    UpdatePromptHost()
  }
}
