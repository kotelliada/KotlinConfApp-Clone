package io.kotelliada.kotlinconf

import android.app.Application
import dev.zacsweers.metro.createGraphFactory
import io.kotelliada.kotlinconf.di.AppGraph
import io.kotelliada.kotlinconf.di.DataStoreFactory
import kotlinx.coroutines.Dispatchers

class KotlinConfApplication : Application() {

    val appGraph: AppGraph by lazy(LazyThreadSafetyMode.NONE) {
        createGraphFactory<AppGraph.Factory>()
            .create(
                dataStoreFactory = DataStoreFactory(this),
                ioDispatcher = Dispatchers.IO,
                serverUrl = "http://192.168.100.86:8080", // A device in LAN
                // serverUrl = "http://10.0.2.2:8080", // Android Emulator
            )
    }
}
