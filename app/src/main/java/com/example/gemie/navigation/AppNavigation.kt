package com.example.gemie.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gemie.ui.screens.Screen1Login
import com.example.gemie.ui.screens.Screen2SignUp
import kotlinx.serialization.Serializable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.toRoute
import com.example.gemie.auth.AuthViewModel
import com.example.gemie.auth.AuthState
import com.example.gemie.ui.screens.Screen4Map
import com.example.gemie.ui.screens.Screen6GemDetails
import com.example.gemie.ui.screens.ScreenEditProfile
import com.example.gemie.ui.viewmodels.ProfileState
import com.example.gemie.ui.viewmodels.ProfileViewModel

@Serializable
object LoginRoute

@Serializable
object SignUpRoute

@Serializable
object MapRoute
@Serializable
object EditProfileRoute

@Serializable
data class GemDetailsRoute(val gemId: String)

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel = viewModel()
) {
    val navController = rememberNavController()
    val authState by authViewModel.authState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = LoginRoute
    ) {
        composable<LoginRoute> {
            // who: system
            // what: navigates to home screen automatically
            // when: auth state changes to authenticated
            LaunchedEffect(authState) {
                if (authState is AuthState.Authenticated) {
                    navController.navigate(MapRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            }

            Screen1Login(
                onLoginClick = { email, password ->
                    authViewModel.signIn(email, password)
                },
                onGoogleSignInClick = { idToken ->
                    authViewModel.signInWithGoogle(idToken)
                },
                onNavigateToSignUp = {
                    navController.navigate(SignUpRoute)
                },
                onForgotPasswordClick = { email, onResult ->
                    authViewModel.resetPassword(email, onResult)
                },
                errorMessage = (authState as? AuthState.Error)?.message
            )
        }

        composable<SignUpRoute> {
            LaunchedEffect(authState) {
                if (authState is AuthState.Authenticated) {
                    navController.navigate(MapRoute) {
                        popUpTo(SignUpRoute) { inclusive = true }
                    }
                }
            }

            Screen2SignUp(
                onSignUpClick = { email, password, fullName, username, university, interests ->
                    authViewModel.signUp(email, password, fullName, username, university, interests)
                },
                onBackClick = {
                    navController.popBackStack()
                },
                errorMessage = (authState as? AuthState.Error)?.message
            )
        }

        composable<MapRoute> {
            LaunchedEffect(authState) {
                if (authState !is AuthState.Authenticated && authState !is AuthState.Loading) {
                    navController.navigate(LoginRoute) {
                        popUpTo(MapRoute) { inclusive = true }
                    }
                }
            }

            Screen4Map(
                onGemClick = { gemId ->
                    navController.navigate(GemDetailsRoute(gemId))
                }
            )
        }

        composable<EditProfileRoute> {
            val profileViewModel: ProfileViewModel = viewModel()
            val profileState by profileViewModel.profileState.collectAsState()
            
            ScreenEditProfile(
                profileState = profileState,
                onSaveClick = { fullName, username, university, interests ->
                    if (profileState is ProfileState.Success) {
                        val currentUser = (profileState as ProfileState.Success).user
                        val updatedUser = currentUser.copy(
                            fullName = fullName,
                            username = username,
                            university = university,
                            interests = interests
                        )
                        profileViewModel.updateProfile(updatedUser) { success, _ ->
                            if (success) {
                                navController.popBackStack()
                            }
                        }
                    }
                },
                onBackClick = { navController.popBackStack() },
                errorMessage = (profileState as? ProfileState.Error)?.message
            )
        }
        composable<GemDetailsRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<GemDetailsRoute>()

            Screen6GemDetails(
                gemId = route.gemId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }

}
