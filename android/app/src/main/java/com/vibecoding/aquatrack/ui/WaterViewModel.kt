дпpackage com.vibecoding.aquatrack.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.vibecoding.aquatrack.AquaTrackApp
import com.vibecoding.aquatrack.data.WaterRepository
import com.vibecoding.aquatrack.data.WaterIntake
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import java.util.Calendar

class WaterViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = WaterRepository((app as AquaTrackApp).database.waterDao())
    private val _items = MutableStateFlow<List<WaterIntake>>(emptyList())
    private val _dailyTotal = MutableStateFlow(0)

    val items: StateFlow<List<WaterIntake>> = _items.asStateFlow()
    val dailyTotal: StateFlow<Int> = _dailyTotal.asStateFlow()

    init {
        viewModelScope.launch {
            val cal = Calendar.getInstance()
            cal.set(Calendar.HOUR_OF_DAY, 0)
            cal.set(Calendar.MINUTE, 0)
            cal.set(Calendar.SECOND, 0)
            cal.set(Calendar.MILLISECOND, 0)
            val start = cal.timeInMillis
            val end = start + 24 * 60 * 60 * 1000 - 1

            combine(repo.all(), repo.totalBetween(start, end)) { list, total ->
                Pair(list, total)
            }.collect { (list, total) ->
                _items.value = list
                _dailyTotal.value = total
            }
        }
    }

    fun add(amountMl: Int) {
        viewModelScope.launch { repo.add(amountMl, System.currentTimeMillis()) }
    }

    fun remove(item: WaterIntake) {
        viewModelScope.launch { repo.remove(item) }
    }
}
