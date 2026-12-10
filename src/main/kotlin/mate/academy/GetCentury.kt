package mate.academy

private const val YEARS_IN_CENTURY = 100

fun getCentury(year: Int) : Int {
    return if (year % YEARS_IN_CENTURY == 0) {
        year / YEARS_IN_CENTURY
    } else {
        year / YEARS_IN_CENTURY + 1
    }
}
