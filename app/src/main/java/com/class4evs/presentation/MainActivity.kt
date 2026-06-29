package com.class4evs.presentation

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.class4evs.ads.AdManager
import com.class4evs.analytics.AnalyticsManager
import com.class4evs.domain.model.UserPreferences
import com.class4evs.domain.repository.PreferencesRepository
import com.class4evs.presentation.navigation.Class4EVSNavHost
import com.class4evs.presentation.navigation.Screen
import com.class4evs.presentation.ui.theme.Class4EVSTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    @Inject lateinit var adManager: AdManager
    @Inject lateinit var analyticsManager: AnalyticsManager
    @Inject lateinit var preferencesRepository: PreferencesRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        adManager.initialize()

        setContent {
            val prefs by preferencesRepository.getUserPreferences()
                .collectAsStateWithLifecycle(initialValue = null)

            if (prefs == null) {
                LoadingShell()
                return@setContent
            }

            Class4EVSRoot(
                prefs = prefs!!,
                adManager = adManager,
                analyticsManager = analyticsManager
            )
        }
    }
}

@Composable
private fun LoadingShell() {
    Class4EVSTheme {
        Box(Modifier.fillMaxSize())
    }
}

@Composable
private fun Class4EVSRoot(
    prefs: UserPreferences,
    adManager: AdManager,
    analyticsManager: AnalyticsManager
) {
    LaunchedEffect(prefs.analyticsEnabled) {
        analyticsManager.setCollectionEnabled(prefs.analyticsEnabled)
    }

    LaunchedEffect(prefs.adsEnabled, prefs.personalizedAds) {
        adManager.updateAdPolicy(prefs.adsEnabled, prefs.personalizedAds)
    }

    val startDestination = when {
        !prefs.consentGiven -> Screen.Consent.route
        !prefs.onboardingCompleted -> Screen.Onboarding.route
        else -> Screen.Home.route
    }

    Class4EVSTheme(
        appTheme = prefs.appTheme,
        highContrast = prefs.highContrastMode,
        colorBlindMode = prefs.colorBlindMode,
        fontScale = prefs.fontScale
    ) {
        val navController = rememberNavController()
        Class4EVSNavHost(
            navController = navController,
            adManager = adManager,
            analyticsManager = analyticsManager,
            preferences = prefs,
            startDestination = startDestination
        )
    }
}
