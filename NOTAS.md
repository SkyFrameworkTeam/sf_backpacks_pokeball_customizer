# sf_backpacks_pokeball_customizer — "Sophisticated Backpacks: Pokéball Customizer"

Integración con **Cobblemon Firework Capsules** (elegido por el usuario el 2026-11-08).

## Versión de Firework Capsules
La última (2.2.0) exige Cobblemon >= 1.8.0. Tu pack tiene Cobblemon 1.7.3, así que se compila y se prueba contra
**Firework Capsules 2.1.3** (última compatible con Cobblemon 1.7.x). Si actualizas a Cobblemon 1.8 habría que
revisar contra FC 2.2.

## Qué hace
Mejora con pestaña "Cápsulas": una **Capsule Station portátil** dentro de la mochila. 6 ranuras = tu equipo (al pasar el
ratón dice qué Pokémon es; hueco sin Pokémon en gris). Pones o quitas Ball Capsules (con sus estrellas de fuegos
artificiales y stickers) a cada Pokémon sin tener que ir al bloque Capsule Station.
Una por mochila. Receta: Capsule Station encima de la base de mejora de Backpacks.

## Diseño técnico
- Reutiliza **tal cual** las clases de Firework Capsules (`CapsuleContainer.create(player)` + `CapsuleSlot`): poner/quitar
  hace exactamente lo mismo que el bloque (la cápsula se guarda en los datos persistentes del Pokémon y se sincroniza).
  La mejora no guarda nada propio.
- Las cápsulas se fabrican/combinan con las recetas normales de Firework Capsules (la mejora de crafteo de Sophisticated
  también sirve).

## Pruebas
- NeoForge (dev) y **Fabric de producción** con Firework Capsules 2.1.3 real: el hueco del Pokémon acepta Ball Capsule y
  rechaza otros ítems y los huecos vacíos, la cápsula queda en el Pokémon, se ve al reabrir (también desde la versión
  del otro almacén) y al quitarla el Pokémon se queda sin cápsula. Todo OK.
- No se ha visto con un cliente real (falta comprobar el efecto visual al lanzar la Poké Ball, que es cosa de FC).

## Prueba de cliente (2026-11-08)
Cliente NeoForge automatizado (`sf_mods/_neoforge_clienttest`) con capturas: la pestaña se dibuja bien y el tooltip muestra el nombre del Pokémon de cada hueco.
