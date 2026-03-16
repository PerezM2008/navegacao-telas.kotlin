package com.nomedaempresa.navegacao_fluxo_telas

import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
                        startDestination = "login"
                    ){
                        composable(route = "login" ){ LoginScreen(navController = navController) }
                        composable(route = "menu" ){ MenuScreen(navController = navController) }
                        composable(route = "perfil/{nome}" ){ rota ->
                            val nome = rota .arguments?.getString("nome")
                            PerfilScreen(
                            navController = navController,
                            nome = nome!!)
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



