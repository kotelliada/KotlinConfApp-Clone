package io.kotelliada.kotlinconf.di

import dev.zacsweers.metro.GraphExtension
import dev.zacsweers.metro.Provides
import io.kotelliada.kotlinconf.YearlyService

@GraphExtension(YearlyScope::class)
interface YearlyGraph {
    val yearlyService: YearlyService

    @GraphExtension.Factory
    interface Factory {
        fun createYearlyGraph(@Provides @Year year: Int): YearlyGraph
    }
}
