# Informe SmartGym (sencillo)

## 1) Introducción
En este proyecto implemento un núcleo de reservas para SmartGym en Java aplicando POO. La idea es evitar errores comunes (reservas duplicadas y clientes sin registro) y tener reglas claras para horarios de entrenadores.

## 2) Diseño general
Usé cuatro clases:
- **Cliente**: datos básicos del cliente.
- **Entrenador**: datos del entrenador y su especialidad.
- **Reserva**: une cliente + entrenador + un **Horario** (clase anidada con fecha y hora). Incluye un contador `static` de reservas.
- **SmartGymService**: servicio que registra clientes/entrenadores, valida y crea reservas. También guarda un historial y un registro de errores.

## 3) Encapsulamiento y modificadores
Los atributos son `private` y se acceden con `get/set` públicos. La clase anidada `Reserva.Horario` es `public static` para usarla fácilmente.

## 4) Sobrecarga de métodos
Hay sobrecarga en `reservar(...)` y en el constructor de `Reserva`: puedo crear una reserva con o sin comentario adicional. Esto hace el uso más flexible.

## 5) Estático y anidada
`Reserva.TOTAL_RESERVAS` cuenta cuántas reservas se han creado. La clase anidada `Horario` modela fecha y hora como una sola unidad lógica.

## 6) Manejo de errores
En `SmartGymApp` uso `try/catch` para capturar y registrar errores (cliente inexistente, entrenador ocupado o reserva duplicada). El programa no se detiene; solo imprime el log y sigue.

## 7) Colecciones
Uso `HashMap` para clientes/entrenadores (búsquedas por id) y `ArrayList` para reservas (listado). Esto es más flexible que un arreglo fijo.

## 8) Escenarios probados
- Reserva correcta.
- Reserva duplicada (mismo entrenador y mismo horario).
- Reserva con cliente inexistente.
También muestro el historial por cliente y el total de reservas creadas.

## 9) Conclusión personal
Este caso me ayudó a practicar POO con un ejemplo cercano. Sentí que separar responsabilidades en clases y usar colecciones hizo que las reglas de negocio fueran claras. La sobrecarga simplifica la API y el contador estático me da una visión rápida del sistema.