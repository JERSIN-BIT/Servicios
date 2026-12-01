# Walkthrough - Implementación de los 8 Ejercicios Prácticos de Servicios

Se han implementado con éxito los 8 ejercicios prácticos de la guía del SENA sobre Servicios, Notificaciones y Receptores de Anuncios. Cada ejercicio funciona de manera independiente y se puede navegar de forma fluida mediante pestañas superiores (`TabLayout` + `ViewPager2`) sin necesidad de un menú central.

## Cambios Realizados

### 1. Servicios en Segundo Plano y Procesamiento
- **Ejercicio 1 (`ServicioContador`)**: Cuenta del 1 al 10 en un hilo secundario con pausas de 1 segundo e imprime en Logcat (`ServicioContador`).
- **Ejercicio 2 (`ServicioFactorial`)**: Recibe un número entero (`n = 5`) por Intent y calcula su factorial en segundo plano.
- **Ejercicio 3 (`ServicioDescarga`)**: Simula la descarga de 10 archivos paso a paso con registro en Logcat (`ServicioDescarga`).
- **Ejercicio 4 (`ServicioCuadrado`)**: Recibe un número ingresado por el usuario mediante `EditText` y calcula su cuadrado.

### 2. Notificaciones Avanzadas
- **Ejercicio 5 (`ServicioNotificacionAccion`)**: Notificación interactiva con botones de acción ("Ver detalles" que abre `DetalleActivity` y "Cancelar" que cierra la notificación).
- **Ejercicio 6 (`ServicioNotificacionImagen`)**: Notificación enriquecida con estilo `BigPictureStyle`.

### 3. Receptores de Anuncios (BroadcastReceivers)
- **Ejercicio 7 (`ReceptorCargador`)**: Detecta cuando el dispositivo es conectado o desconectado del cargador (`ACTION_POWER_CONNECTED` / `ACTION_POWER_DISCONNECTED`) mostrando un Toast.
- **Ejercicio 8 (`ReceptorModoAvion`)**: Detecta cambios en el modo avión (`ACTION_AIRPLANE_MODE_CHANGED`) y notifica el estado actual.

### 4. Navegación Principal
- **`MainActivity` & `EjerciciosPagerAdapter`**: Proporciona una interfaz basada en pestañas horizontales (`Ej 1` a `Ej 8`) para acceder de manera directa e independiente a cada ejercicio.

## Resultados de Verificación

- **Compilación**: El proyecto compila correctamente (`BUILD SUCCESSFUL`).
- **Independencia**: Cada ejercicio encapsula su propia lógica y componentes de Android.
