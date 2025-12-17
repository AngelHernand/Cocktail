package com.mobile.cocktailapp.data.model

enum class SearchType(val queryParam: String, val isFilter: Boolean) {
    NAME("s", false),       // search.php?s=... (Devuelve detalles completos)
    LETTER("f", false),     // search.php?f=... (Detalles completos)
    INGREDIENT("i", true),  // filter.php?i=... (Solo ID, Nombre, Foto)
    ALCOHOLIC("a", true),   // filter.php?a=...
    CATEGORY("c", true),    // filter.php?c=...
    GLASS("g", true),       // filter.php?g=...
    RANDOM("", false)       // random.php (Detalles completos)
}
