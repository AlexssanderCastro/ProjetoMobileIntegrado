package com.atividadeum.appgestaoacademica.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.atividadeum.appgestaoacademica.ui.screens.CadastroEventoScreen
import com.atividadeum.appgestaoacademica.ui.screens.ListaEventosScreen
import com.atividadeum.appgestaoacademica.viewmodel.CadastroViewModel
import com.atividadeum.appgestaoacademica.viewmodel.EventosViewModel
import com.atividadeum.appgestaoacademica.viewmodel.ViewModelFactory

private object Rotas {
    const val LISTA = "lista"
    const val CADASTRO = "cadastro"
    const val ARG_EVENTO_ID = "eventoId"
    const val CADASTRO_COM_ARG = "$CADASTRO?$ARG_EVENTO_ID={$ARG_EVENTO_ID}"

    fun cadastro(eventoId: Long = 0L) = "$CADASTRO?$ARG_EVENTO_ID=$eventoId"
}

@Composable
fun AppNavigation(factory: ViewModelFactory) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Rotas.LISTA) {
        composable(Rotas.LISTA) {
            val viewModel: EventosViewModel = viewModel(factory = factory)
            ListaEventosScreen(
                viewModel = viewModel,
                onNovoEvento = { navController.navigate(Rotas.cadastro()) },
                onEditarEvento = { id -> navController.navigate(Rotas.cadastro(id)) }
            )
        }

        composable(
            route = Rotas.CADASTRO_COM_ARG,
            arguments = listOf(
                navArgument(Rotas.ARG_EVENTO_ID) {
                    type = NavType.LongType
                    defaultValue = 0L
                }
            )
        ) { backStackEntry ->
            val eventoId = backStackEntry.arguments?.getLong(Rotas.ARG_EVENTO_ID) ?: 0L
            val viewModel: CadastroViewModel = viewModel(factory = factory)
            CadastroEventoScreen(
                viewModel = viewModel,
                eventoId = eventoId,
                onVoltar = { navController.popBackStack() },
                onSalvo = { navController.popBackStack() }
            )
        }
    }
}
