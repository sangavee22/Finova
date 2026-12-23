//This file is for the navigation control

package com.finova.banking.core.navigation

import kotlinx.serialization.Serializable

//@Serializable allows the navigation library to serialize the route.
//Represent the splash destination

object Screen {
    const val SPLASH = "splash"
    const val LOGIN = "login"
}