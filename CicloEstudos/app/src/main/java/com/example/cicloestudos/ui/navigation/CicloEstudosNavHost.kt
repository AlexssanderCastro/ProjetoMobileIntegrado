package com.example.cicloestudos.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cicloestudos.ui.screens.CadastroEstudoScreen
import com.example.cicloestudos.ui.screens.HistoricoScreen
import com.example.cicloestudos.ui.screens.RevisoesScreen

@Composable
fun CicloEstudosNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Rotas.REVISOES) {

        composable(Rotas.REVISOES) {
            RevisoesScreen(
                aoNavegarParaCadastro = { id -> navController.navigate(Rotas.cadastro(id)) },
                aoTrocarAba = navController::navegarParaAba,
                rotaAtual = Rotas.REVISOES
            )
        }

        composable(Rotas.HISTORICO) {
            HistoricoScreen(
                aoNavegarParaCadastro = { id -> navController.navigate(Rotas.cadastro(id)) },
                aoTrocarAba = navController::navegarParaAba,
                rotaAtual = Rotas.HISTORICO
            )
        }

        composable(
            route = "${Rotas.CADASTRO}?${Rotas.ARG_ESTUDO_ID}={${Rotas.ARG_ESTUDO_ID}}",
            arguments = listOf(
                navArgument(Rotas.ARG_ESTUDO_ID) {
                    type = NavType.LongType
                    defaultValue = Rotas.NOVO_ID
                }
            )
        ) {
            CadastroEstudoScreen(aoVoltar = { navController.popBackStack() })
        }
    }
}

/** Navegação entre abas da barra inferior preservando estado e evitando empilhar telas. */
fun NavHostController.navegarParaAba(rota: String) {
    navigate(rota) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
