package com.phoneuse.i18n

/**
 * Russian translations keyed by the exact English source passed to tr().
 * Unknown strings fall back to English so the interface remains usable.
 */
object RussianStrings {
    private val exact = mapOf(
        "Chat" to "Чат",
        "Routines" to "Сценарии",
        "Memory" to "Память",
        "Settings" to "Настройки",
        "Signed in" to "Вход выполнен",
        "Signed in. Allow ChatGPT plan use in Settings." to "Вход выполнен. Разрешите использование тарифа ChatGPT в настройках.",
        "Couldn't change the memory" to "Не удалось изменить память",
        " connected" to " подключено",
        "Make a routine: $text" to "Создай сценарий: $text",
        "You can do that when the current task finishes" to "Это можно сделать после завершения текущей задачи",
        "You can do that when the current task finishes" to "Это можно сделать после завершения текущей задачи",
        "New chat" to "Новый чат",
        "Today" to "Сегодня",
        "Cancel" to "Отмена",
        "Save" to "Сохранить",
        "Delete" to "Удалить",
        "Done" to "Готово",
        "Back" to "Назад",
        "Close" to "Закрыть",
        "Continue" to "Продолжить",
        "Stop" to "Остановить",
        "Search" to "Поиск",
        "Copy" to "Копировать",
        "Retry" to "Повторить",
        "Loading" to "Загрузка",
        "Error" to "Ошибка",
        "Allow" to "Разрешить",
        "Deny" to "Запретить",
        "Permissions" to "Разрешения",
        "Connect" to "Подключить",
        "Disconnect" to "Отключить",
        "Model" to "Модель",
        "Choose a model" to "Выберите модель",
        "Web search" to "Поиск в интернете",
        "Export" to "Экспорт",
        "Import" to "Импорт",
        "Clear" to "Очистить",
        "Clear all" to "Очистить всё",
        "Are you sure?" to "Вы уверены?",
        "No results" to "Нет результатов",
        "Try again" to "Попробовать снова"
    )

    fun translate(en: String): String = exact[en] ?: en
}
