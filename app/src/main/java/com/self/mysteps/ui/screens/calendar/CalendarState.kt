import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import java.util.Calendar
import java.util.Date

import androidx.compose.runtime.*
import com.self.mysteps.ui.screens.calendar.CalendarDay
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

@Stable
class CalendarState @RequiresApi(Build.VERSION_CODES.O) constructor(
    initialMonth: YearMonth = YearMonth.now()
) {

    var currentMonth by mutableStateOf(initialMonth)
        private set

    var selectedDate by mutableStateOf<LocalDate?>(null)
        private set

    val monthYear: String
        @RequiresApi(Build.VERSION_CODES.O)
        get() = currentMonth.format(
            DateTimeFormatter.ofPattern("MMMM yyyy")
        )

    val days: List<CalendarDay>
        @RequiresApi(Build.VERSION_CODES.O)
        get() = generateDays(currentMonth)

    @RequiresApi(Build.VERSION_CODES.O)
    fun previousMonth() {
        currentMonth = currentMonth.minusMonths(1)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun nextMonth() {
        currentMonth = currentMonth.plusMonths(1)
    }

    fun selectDate(date: LocalDate) {
        selectedDate = date
    }

}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun rememberCalendarState(
    initialMonth: YearMonth = YearMonth.now()
): CalendarState {
    return remember {
        CalendarState(initialMonth)
    }
}





data class CalendarDay(
    val date: LocalDate,
    val isCurrentMonth: Boolean
)

@RequiresApi(Build.VERSION_CODES.O)
private fun generateDays(month: YearMonth): List<CalendarDay> {
    val firstDayOfMonth = month.atDay(1)
    val lastDayOfMonth = month.atEndOfMonth()

    val startDayOfWeek = firstDayOfMonth.dayOfWeek.value % 7
    val totalCells = 42 // 6 rows × 7 days

    val startDate = firstDayOfMonth.minusDays(startDayOfWeek.toLong())

    return (0 until totalCells).map { index ->
        val date = startDate.plusDays(index.toLong())
        CalendarDay(
            date = date,
            isCurrentMonth = date.month == month.month
        )
    }
}