package com.rocky.moreapps.example

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

/** The sample's two tabs, as Navigation 3 keys. */
@Serializable internal data object MoreAppsRoute : NavKey

@Serializable internal data object UpdaterRoute : NavKey

/** Lets the back stack be saved on every platform: Nav3 needs the [NavKey] subclasses listed. */
internal val SampleNavConfig = SavedStateConfiguration {
  serializersModule = SerializersModule {
    polymorphic(NavKey::class) {
      subclass(MoreAppsRoute::class, MoreAppsRoute.serializer())
      subclass(UpdaterRoute::class, UpdaterRoute.serializer())
    }
  }
}
