# Versión 2 — Evolución del juego de movimiento

## Estado actual

La primera versión ya tiene una base clara:

- `Character` representa al jugador.
- `Position` encapsula fila y columna.
- `Scene` contiene al personaje, el tamaño del plano y las reglas de movimiento.
- `Painter` representa la escena por consola.
- `Main` gestiona la entrada del usuario.

## Bloqueo actual: validación de la posición inicial

En `Scene`, la validación actual tiene dos problemas:

1. Se comprueba `initialPosition.getRow()` dos veces. La segunda comprobación debería validar la columna.
2. `validate(character, length)` se ejecuta antes de asignar `sceneLength`. Por tanto, `isValidMovement()` utiliza todavía el valor por defecto de `sceneLength`, que es `0`.

La validación inicial debe utilizar directamente el parámetro `length`, ya que el atributo `sceneLength` todavía no está inicializado en ese momento. También debe comprobar una vez la fila y una vez la columna.

## Inconsistencia actual entre fila y columna

`Position` define explícitamente `row` y `column`, pero los movimientos actuales no siguen esa convención de forma consistente:

- subir y bajar deberían modificar la fila;
- izquierda y derecha deberían modificar la columna;
- `Painter` debería comparar la fila con el índice de fila y la columna con el índice de columna.

Antes de añadir paredes o una meta conviene fijar esta convención en todo el proyecto. Si no se corrige primero, el personaje se moverá visualmente en una dirección distinta a la orden recibida.

Casos que conviene probar cuando se corrija:

- Posición `(0, 0)` en una escena de tamaño `5`: válida.
- Posición `(4, 4)` en una escena de tamaño `5`: válida.
- Posición `(5, 0)` en una escena de tamaño `5`: inválida.
- Posición `(0, 5)` en una escena de tamaño `5`: inválida.

## Objetivo de la versión 2

Convertir el ejercicio en un pequeño juego por turnos con un tablero, obstáculos, una meta y condiciones de victoria o derrota.

## Plan de mejoras

### 1. Completar y probar la validación

- Corregir la validación de fila y columna en `Scene`.
- Añadir tests para posiciones iniciales válidas e inválidas.
- Añadir tests para intentar salir por cada uno de los cuatro bordes.
- Mantener la regla de que la posición nunca puede quedar fuera de la escena.

### 2. Mejorar el modelo de movimiento

- Crear un `enum Direction` con `UP`, `DOWN`, `LEFT` y `RIGHT`.
- Centralizar el movimiento en una operación que reciba una dirección.
- Mantener los métodos actuales como una posible interfaz sencilla, si siguen siendo útiles.
- Evitar que los nombres de las coordenadas vuelvan a confundirse entre fila y columna.

### 3. Crear un tablero con casillas

Introducir una clase `Board` o `Map` que represente las casillas del plano.

Tipos iniciales de casilla:

- `EMPTY`: casilla transitable.
- `WALL`: bloquea el movimiento.
- `GOAL`: casilla de llegada.
- `TRAP`: casilla que puede provocar una penalización.

La responsabilidad de `Scene` sería coordinar personaje y tablero, mientras que `Board` se encargaría de conocer el contenido de cada casilla.

### 4. Añadir una condición de victoria

- Colocar una meta en una posición concreta.
- Comprobar si el personaje llega a ella.
- Añadir un estado de partida, por ejemplo `PLAYING`, `WON`, `LOST` y `EXITED`.
- Mostrar un mensaje diferente cuando la partida termina.

### 5. Añadir vidas y puntuación

Incluir datos básicos del jugador:

- Número de vidas.
- Puntuación.
- Número de movimientos realizados.

Las trampas podrían restar una vida y la meta podría conceder puntos.

### 6. Separar mejor la entrada de usuario

Crear un componente que traduzca teclas a comandos del juego.

Flujo propuesto:

```text
tecla del usuario
        ↓
Command o Direction
        ↓
Scene intenta ejecutar la acción
        ↓
se actualiza el estado de la partida
        ↓
Painter dibuja el resultado
```

Esto evitaría que `Main` creciera con muchos `if/else` a medida que se añadan acciones.

### 7. Mejorar la representación

- Usar símbolos diferentes para jugador, paredes, meta y trampas.
- Mostrar información adicional debajo del tablero:
  - vidas restantes;
  - puntuación;
  - movimientos;
  - estado de la partida.
- Considerar que `Painter` genere la representación a partir del estado actual, sin que otras clases modifiquen directamente la matriz visual.

### 8. Añadir tests automatizados

Casos recomendados:

- Crear un personaje con posición negativa.
- Crear una escena con tamaño inferior al mínimo.
- Crear una escena con personaje nulo.
- Crear una escena con personaje fuera de sus límites.
- Moverse dentro de los límites.
- Intentar atravesar una pared.
- Llegar a la meta.
- Activar una trampa.
- Ganar y perder la partida.

## Orden recomendado de implementación

1. Corregir la validación inicial de `Scene`.
2. Crear tests para `Position`, `Character` y `Scene`.
3. Crear `Direction`.
4. Crear `Board` y casillas transitables o bloqueadas.
5. Añadir una meta y el estado `WON`.
6. Añadir trampas, vidas y puntuación.
7. Mejorar los comandos y la interfaz de consola.

## Criterio de finalización de la versión 2

La versión 2 estará terminada cuando:

- el personaje no pueda salir del tablero ni atravesar paredes;
- exista una meta alcanzable;
- la partida tenga un estado claro;
- el usuario pueda ganar o perder;
- las reglas principales estén cubiertas por tests;
- `Main` coordine la aplicación sin contener toda la lógica del juego.
