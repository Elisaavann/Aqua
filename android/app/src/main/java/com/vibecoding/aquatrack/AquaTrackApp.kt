package com.vibecoding.aquatrack

import android.app.Application
import com.vibecoding.aquatrack.data.WaterDatabase

class AquaTrackApp : Application() {
    val database: WaterDatabase by lazy { WaterDatabase.getInstance(this) }
}
