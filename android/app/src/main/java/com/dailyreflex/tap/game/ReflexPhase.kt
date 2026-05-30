package com.dailyreflex.tap.game

enum class ReflexPhase {
    /** Rojo: no tocar aún */
    Waiting,
    /** Verde: tap lo antes posible */
    Signal,
    /** Tap antes de verde */
    TooEarly,
    /** Muestra ms y botones */
    Result
}
