package com.nomedaempresa.navegacao_fluxo_telas

import android.R.attr.text
import android.R.attr.type
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.nomedaempresa.navegacao_fluxo_telas.screen.LoginScreen
import com.nomedaempresa.navegacao_fluxo_telas.screen.MenuScreen
import com.nomedaempresa.navegacao_fluxo_telas.screen.PedidoScreen
import com.nomedaempresa.navegacao_fluxo_telas.screen.PerfilScreen
import com.nomedaempresa.navegacao_fluxo_telas.ui.theme.Navegacao_fluxo_telasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navegacao_fluxo_telasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val navController = rememberNavController() //Controlador de Estado da BackStack

                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        exitTransition = {
                            slideOutOfContainer(
                                towards = AnimatedContentTransitionScope
                                    .SlideDirection.Left,
                                animationSpec = tween (2000)
                            )
                        },
                        enterTransition = {
                            slideIntoContainer(
                                towards = AnimatedContentTransitionScope
                                    .SlideDirection.Left,
                                animationSpec = tween(1000)
                            )
                        }
                    ){
                        composable(
                            route = "login",
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope
                                        .SlideDirection.Up,
                                    animationSpec = tween (2000)
                                ) + fadeOut(animationSpec = tween (2000))
                            }
                        ){ LoginScreen(navController = navController) }
                        composable(route = "menu" ){ MenuScreen(navController = navController) }
                        composable(
                            route = "perfil/{nome}/{idade}",
                            arguments = listOf(     //Arguments - Espera uma lista de navArguments onde cada navArgument espera uma propriedade da rota, onde ele pode educar certos comportamntos
                                navArgument("nome") {
                                    type = NavType.StringType
                                },
                                navArgument("idade"){
                                    type = NavType.IntType
                                }
                            )
                        ){
                            val nome = it.arguments?.getString("nome")
                            val idade = it.arguments?.getInt("idade")
                            PerfilScreen(
                            navController = navController,
                            nome = nome!!,
                            idade = idade!!
                            )
                        }
                        composable(
                            route = "pedidos?numeroPedido={numeroPedido}",
                            arguments = listOf(
                                navArgument(name = "numeroPedido"){
                                    defaultValue = "Sem pedidos"
                                }
                            )){

                            val numeroPedido = it.arguments?.getString("numeroPedido")

                            PedidoScreen(
                                navController = navController,
                                numeroPedido = numeroPedido!!
                            )
                        }
                    }



                }
            }
        }
    }
}



