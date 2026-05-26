package com.common.domain.navigation

import androidx.navigation.NavHostController
import com.common.domain.navigation.destination.AuthorisationNavigationDestination
import com.common.domain.navigation.destination.DeviceDetailsNavigationDestination
import com.common.domain.navigation.destination.PlantListNavigationDestination
import com.plantdetails.domain.navigation.destination.PlantDetailsNavigationDestination
import com.settings.domain.navigation.destination.SettingsNavigationDestination
import com.web.domain.navigation.destination.WebNavigationDestination

class FeatureNavigation(
    private val navController: NavHostController,
) {
    fun canNavigateBack(): Boolean = navController.previousBackStackEntry != null

    fun navigateBack() {
        if (canNavigateBack()) {
            navController.navigateUp()
        }
    }

    fun navigateToPlantDetails(
        plantId: String,
        plantName: String,
    ) {
        navController.navigate(PlantDetailsNavigationDestination(plantId, plantName))
    }

    fun navigateToAuthorisation(clearBackStack: Boolean = false) {
        if (clearBackStack) {
            navController.navigate(AuthorisationNavigationDestination) {
                popUpTo(0)
                launchSingleTop = true
            }

            return
        }
        navController.navigate(AuthorisationNavigationDestination)
    }

    fun navigateToSettings() {
        navController.navigate(SettingsNavigationDestination)
    }

    fun navigateToPlants() {
        navController.navigate(PlantListNavigationDestination) {
            popUpTo(navController.graph.id) { inclusive = true }
            launchSingleTop = true
        }
    }

    fun navigateToDeviceDetails(
        plantId: String,
        deviceId: Long,
        deviceName: String,
    ) {
        navController.navigate(DeviceDetailsNavigationDestination(plantId, deviceId, deviceName))
    }

    fun navigateToWebScreen(
        url: String,
        title: String?,
        token: String? = null,
        jsSnippet: String? = null,
        isHtml: Boolean = false,
    ) {
        navController.navigate(
            WebNavigationDestination(
                url = url,
                title = title,
                token = token,
                jsSnippet = jsSnippet,
                isHtml = isHtml,
            ),
        )
    }
}
