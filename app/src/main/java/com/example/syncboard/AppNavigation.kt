package com.example.syncboard

import BoardScreen
import SignUpScreen
import StartupScreen
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.auth.screen.LoginScreen
import com.example.navigation.BoardRoute
import com.example.navigation.LoginRoute
import com.example.navigation.SignUpRoute
import com.example.navigation.StartupRoute
import com.example.navigation.WorkSpaceSelectionRoute
import com.example.navigation.WorkspaceRoute
import com.example.workspace.screen.MainWorkspaceScreen
import com.example.workspace.screen.WorkSpaceScreen

@Composable
fun AppNavigation (navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = StartupRoute, modifier = modifier) {

        composable<StartupRoute> {
            StartupScreen(onLoginClick = {
                navController.navigate(LoginRoute){
                    popUpTo<StartupRoute> {
                        inclusive = true
                    }
                }
            }, onHome = {
                navController.navigate(WorkspaceRoute){
                    popUpTo<StartupRoute> {
                        inclusive = true
                    }
                }
            })
        }
        composable<LoginRoute> {
            LoginScreen(onSignUpClick = {
                navController.navigate(SignUpRoute)
            }, onProceedClick = {
                navController.navigate(BoardRoute)
            })
            }


        composable<SignUpRoute> {
            SignUpScreen(onLoginClick = {
                navController.navigate(LoginRoute)
            }, onProceedClick = {
                navController.navigate(BoardRoute)
            })
        }

        composable<BoardRoute> {
            BoardScreen(onWorkSpaceClick = {
                navController.navigate(WorkSpaceSelectionRoute)
            })
        }

        composable<WorkspaceRoute> {
            MainWorkspaceScreen(navController = navController)
        }

        composable<WorkSpaceSelectionRoute> {
            WorkSpaceScreen()
        }
    }

    }
