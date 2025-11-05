package com.mau.superheroes

import com.mau.superheroes.SuperHero

class SuperHeroProvider {
    companion object {
        val superheroes = listOf(
            SuperHero(
                superheroName = "Thor",
                realName = "Thor Odinson",
                photo = R.drawable.thor,
                description = "s un guerrero temido y violento, mientras que en las versiones modernas como las de Marvel, se le presenta con una personalidad más afable y justa."
            ),
            SuperHero(
                "Batman",
                "Bruce Wayne",
                photo = R.drawable.batman,
                description = "Descripción: Tras presenciar el asesinato de sus padres, Bruce Wayne juró venganza contra los criminales. Se entrena física e intelectualmente y crea un alter ego inspirado en los murciélagos para sembrar el miedo en los corazones de los malhechores en Gotham City."
            ),
            SuperHero(
                "Deadpool",
                "Kal-El",
                photo = R.drawable.deadpool,
                description = "es un mercenario antihéroe de Marvel conocido por su humor negro, su capacidad para romper la cuarta pared y su factor de curación que le permite regenerarse de heridas graves"
            ),
            SuperHero(
                "Super-Man",
                "Wade Wilson",
                photo = R.drawable.superman,
                description = "Posee poderes como super fuerza, velocidad, invulnerabilidad y la capacidad de volar, derivados de la energía solar de la Tierra."
            ),
            SuperHero(
                "Flash",
                "Barry Allen",
                photo = R.drawable.flash,
                description = " Descripción: Un científico forense que obtiene supervelocidad tras ser alcanzado por un rayo en su laboratorio. Usa sus poderes para luchar contra el crimen como 'el hombre más rápido del mundo'."
            ),
            SuperHero(
                "Spider-Man",
                "Peter Parker",
                photo = R.drawable.spiderman,
                description = "Descripción: Un adolescente huérfano que fue mordido por una araña radiactiva, otorgándole habilidades arácnidas. Aprende que un gran poder conlleva una gran responsabilidad."
            ),
            SuperHero(
                "Iron-Man",
                "Tony Stark",
                photo = R.drawable.ironman,
                description = "Descripción: Un genio, multimillonario, playboy y filántropo que construye una armadura de alta tecnología para escapar de sus captores. Desde entonces, usa la armadura para proteger al mundo."
            ),
            SuperHero(
                "Silver Surfer",
                "Hal Jordan",
                photo = R.drawable.silversurfer,
                description = "Descripción: Posee poderes como super fuerza, velocidad, invulnerabilidad y la capacidad de volar, derivados de la energía solar de la Tierra."
            ),
            SuperHero(
                "Star-Lord",
                "Peter Quill",
                photo = R.drawable.stardlord,
                description = "Descripción: Un aventurero mitad humano, mitad celestial, que fue abducido de la Tierra cuando era niño. Lidera a los Guardianes de la Galaxia y es conocido por su amor por la música de los 80."
            ),
            SuperHero(
                "Bruja Escarlata",
                "Diana Prince",
                photo = R.drawable.brujaescarlata,
                description = "Descripción: uperheroína de Marvel con poderes que incluyen manipulación de la realidad, telequinesis y magia del caos."
            )
        )
    }

}