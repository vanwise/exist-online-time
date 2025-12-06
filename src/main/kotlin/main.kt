fun main() {
    val seconds = 60;
    val timeAgo = agoToText(seconds)

    println(timeAgo)
}

fun agoToText(seconds: Int): String {
    val oneMinute = 60
    val oneHour = oneMinute * 60
    val oneDay = oneHour * 24

    return when {
        seconds <= oneMinute -> "был(а) только что"
        seconds <= oneHour -> {
            val minutes = seconds / oneMinute
            "был(а) $minutes ${pluralizeMinutes(minutes)} назад"
        }

        seconds <= oneDay -> {
            val hours = seconds / oneHour
            "был(а) $hours ${pluralizeHours(hours)} назад"
        }

        seconds <= oneDay * 2 -> "был(а) вчера"
        seconds <= oneDay * 3 -> "был(а) позавчера"
        else -> "был(а) давно"
    }
}

fun pluralizeMinutes(minutes: Int) = pluralize(minutes, "минуту", "минуты", "минут")

fun pluralizeHours(hours: Int) = pluralize(hours, "час", "часа", "часов")

fun pluralize(count: Int, one: String, two: String, many: String): String {
    var rest = count % 100;

    if (rest > 10 && rest < 20) {
        return many
    }

    rest %= 10

    return when {
        rest > 1 && rest < 5 -> two
        rest == 1 -> one
        else -> many
    }
}