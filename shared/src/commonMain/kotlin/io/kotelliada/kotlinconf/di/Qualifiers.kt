package io.kotelliada.kotlinconf.di

import dev.zacsweers.metro.Qualifier

@Qualifier
annotation class IoDispatcher

@Qualifier
annotation class DefaultDispatcher

@Qualifier
annotation class ServerUrl

@Qualifier
annotation class Year
