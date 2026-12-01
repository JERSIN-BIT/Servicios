# Implementación de los 8 Ejercicios Prácticos de Servicios (Guía SENA) - Sin Menú Central

Este plan detalla la implementación de los 8 ejercicios prácticos sobre Servicios, Notificaciones y Receptores de Anuncios (BroadcastReceivers). Cada ejercicio funcionará de manera totalmente independiente en su propia pantalla (fragmento o actividad), accesibles mediante una barra de navegación inferior (`BottomNavigationView`) o pestañas fluidas sin necesidad de un menú central de selección.

## User Review Required

> [!IMPORTANT]
> - **Independencia**: Cada ejercicio encapsulará su propia lógica (Servicios, Threads, WorkManager, Notificaciones o BroadcastReceivers) de forma aislada tal como indica la guía del SENA.
> - **Permisos (API 33+)**: Solicitud automática de `POST_NOTIFICATIONS` para los ejercicios de notificaciones.

## Proposed Changes

### Estructura de Componentes

#### [NEW] [Servicios y Workers]
- `ServicioContador.kt` (Ejercicio 1)
- `ServicioFactorial.kt` (Ejercicio 2)
- `ServicioDescarga.kt` (Ejercicio 3)
- `ServicioCuadrado.kt` (Ejercicio 4)
- `ReceptorCargador.kt` (Ejercicio 7)
- `ReceptorModoAvion.kt` (Ejercicio 8)

#### [NEW] [Pantallas / Fragments o Activities para los 8 Ejercicios]
- `Ejercicio1Fragment` / `Ejercicio1Activity`: Contador en segundo plano.
- `Ejercicio2Fragment` / `Ejercicio2Activity`: Cálculo de factorial con Intent.
- `Ejercicio3Fragment` / `Ejercicio3Activity`: Simulación de descarga de archivos.
- `Ejercicio4Fragment` / `Ejercicio4Activity`: Cálculo de cuadrado con EditText.
- `Ejercicio5Fragment` / `Ejercicio5Activity`: Notificación con botones de acción y `DetalleActivity`.
- `Ejercicio6Fragment` / `Ejercicio6Activity`: Notificación con `BigPictureStyle`.
- `Ejercicio7Fragment` / `Ejercicio7Activity`: BroadcastReceiver de cargador.
- `Ejercicio8Fragment` / `Ejercicio8Activity`: BroadcastReceiver de modo avión.
- `DetalleActivity.kt`: Actividad de destino para la notificación del Ejercicio 5.

#### [MODIFY] [MainActivity.kt & activity_main.xml]
- Configuración con `ViewPager2` y `BottomNavigationView` para alternar fluidamente entre los 8 ejercicios sin requerir un menú principal previo.

#### [MODIFY] [AndroidManifest.xml]
- Declaración de todos los servicios, receptores y actividades.

## Verification Plan

### Automated Tests
- Compilación y ejecución de gradle build.

### Manual Verification
- Pruebas interactuando con cada una de las pestañas correspondientes a los 8 ejercicios.
