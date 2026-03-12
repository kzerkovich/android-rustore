package com.kzerk.android_rustore.utils

fun validatePhoneNumber(phone: String): ValidatorResult {

    if (phone.isBlank()) {
        return ValidatorResult.Invalid(
            "Номер телефона не может быть пустым"
        )
    }

    val regex = Regex("""^(\+7|8)\d{10}$""")

    if (!regex.matches(phone)) {
        return ValidatorResult.Invalid(
            "Неверный формат. Ожидается: +7XXXXXXXXXX или 8XXXXXXXXXX"
        )
    }

    return ValidatorResult.Valid

}

fun validateText(text: String): ValidatorResult {
    if (text.isBlank()) {
        return ValidatorResult.Invalid(
            "Для отправки сначала введите что-нибудь..."
        )
    }

    return ValidatorResult.Valid
}

sealed class ValidatorResult {
    data object Valid : ValidatorResult()
    data class Invalid(val error: String) : ValidatorResult()
}

