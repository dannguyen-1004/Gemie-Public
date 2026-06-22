package com.example.gemie.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.gemie.auth.AuthState
import com.example.gemie.auth.AuthViewModel
import com.example.gemie.ui.screens.Screen1Login
import com.example.gemie.ui.screens.Screen2SignUp
import com.example.gemie.ui.screens.Screen4Map
import com.example.gemie.ui.screens.Screen5Leaderboard
import com.example.gemie.ui.screens.Screen5Profile
import com.example.gemie.ui.screens.Screen6GemDetails
import com.example.gemie.ui.screens.Screen7CreateGem
import com.example.gemie.ui.screens.ScreenEditProfile
import com.example.gemie.ui.viewmodels.ProfileState
import com.example.gemie.ui.viewmodels.ProfileViewModel
import kotlinx.serialization.Serializable


@Serializable
object LoginRoute

@Serializable
object SignUpRoute

@Serializable
object MapRoute

@Serializable
object LeaderboardRoute

@Serializable
object ProfileRoute

@Serializable
object EditProfileRoute

@Serializable
data class GemDetailsRoute(val gemId: String)

@Serializable
object CreateGemRoute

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

        val navigateToMap = {
            navController.navigate(MapRoute) {
                popUpTo(MapRoute) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        val navigateToLeaderboard = {
            navController.navigate(LeaderboardRoute) {
                popUpTo(MapRoute) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        val navigateToProfile = {
            navController.navigate(ProfileRoute) {
                popUpTo(MapRoute) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        composable<MapRoute> {
            LaunchedEffect(authState) {
                if (authState !is AuthState.Authenticated && authState !is AuthState.Loading) {
                    navController.navigate(LoginRoute) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            Screen4Map(
                onGemClick = { gemId ->
                    navController.navigate(GemDetailsRoute(gemId))
                },
                onCreateGemClick = {
                    navController.navigate(CreateGemRoute)
                },
                onNavigateToLeaderboard = navigateToLeaderboard,
                onNavigateToProfile = navigateToProfile
            )
        }

        composable<LeaderboardRoute> {
            LaunchedEffect(authState) {
                if (authState !is AuthState.Authenticated && authState !is AuthState.Loading) {
                    navController.navigate(LoginRoute) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            Screen5Leaderboard(
                onNavigateToMap = navigateToMap,
                onNavigateToProfile = navigateToProfile
            )
        }

        composable<ProfileRoute> {
            LaunchedEffect(authState) {
                if (authState !is AuthState.Authenticated && authState !is AuthState.Loading) {
                    navController.navigate(LoginRoute) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            val profileViewModel: ProfileViewModel = viewModel()
            val profileState by profileViewModel.profileState.collectAsState()

            Screen5Profile(
                profileState = profileState,
                onEditProfileClick = {
                    navController.navigate(EditProfileRoute)
                },
                onLogoutClick = {
                    authViewModel.signOut()
                },
                onNavigateToMap = navigateToMap,
                onNavigateToLeaderboard = navigateToLeaderboard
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
                onBackClick = {
                    navController.popBackStack()
                },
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
        composable<CreateGemRoute> {
            Screen7CreateGem(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}