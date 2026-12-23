package com.acchao.interviewtemplate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.acchao.interviewtemplate.ui.main.MainScreen
import com.acchao.interviewtemplate.ui.theme.InterviewTemplateTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.Serializable

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InterviewTemplateTheme {
                // The back stack is plain state that you own: push a key to
                // navigate forward, remove the last one to go back.
                val backStack = rememberNavBackStack(ItemList)
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Interview Template") },
                            colors = TopAppBarDefaults.topAppBarColors()
                        )
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavDisplay(
                        backStack = backStack,
                        onBack = { backStack.removeLastOrNull() },
                        modifier = Modifier.padding(innerPadding),
                        // Scope saved state and ViewModels to each entry, so
                        // hiltViewModel() inside a screen is per-destination.
                        entryDecorators = listOf(
                            rememberSaveableStateHolderNavEntryDecorator(),
                            rememberViewModelStoreNavEntryDecorator()
                        ),
                        entryProvider = entryProvider {
                            entry<ItemList> {
                                MainScreen()
                            }
                            // Add further destinations here, e.g.
                            //   @Serializable data class ItemDetail(val id: Int) : NavKey
                            //   entry<ItemDetail> { key -> DetailScreen(key.id) }
                            // and navigate with backStack.add(ItemDetail(id)).
                        }
                    )
                }
            }
        }
    }
}

/** Navigation keys. Each destination is a serializable [NavKey]. */
@Serializable
data object ItemList : NavKey
