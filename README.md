# Kata 4 - Ingeniería del Software II

En esta cuarta kata he pasado de consumir un *web service* (como en la Kata 3) a crear mi propio servidor web en Java utilizando **Javalin** para responder a peticiones HTTP, **Gson** para serializar la respuesta a JSON y una **arquitectura hexagonal** para mantener el código limpio y separado.

## Conceptos previos

* **Librería vs. framework:** con una librería (como **Gson**) es mi código el que la llama; con un framework (como **Javalin**) ocurre al revés, es el servidor quien llama a mi código cuando llega una petición HTTP.
* **Entorno real:** en producción, las peticiones suelen llegar por HTTPS a un balanceador de carga (como **NGINX**) en una red pública y se reparten por HTTP hacia servidores en red privada escuchando en puertos como el `8080`.

## ¿Qué he hecho en esta kata?

1. **Configuración inicial y primera prueba en `Main`:**

   * He añadido en el `pom.xml` las dependencias de **Javalin**, **Gson (`2.14.0`)** y **`slf4j-simple`** (para ver los *logs* del servidor por consola).
   * He levantado un servidor básico con `Javalin.create(Main::init).start(8080)` y he configurado directamente la ruta `/fibonacci`, leyendo el *query param* `n` y devolviendo la serie en formato JSON con Gson.

2. **Separación en arquitectura hexagonal (`architecture` e `infrastructure`):**

   * En `architecture.domain` he creado el `record Series(int[] values)` con `put()` para añadir nuevos elementos devolviendo una nueva serie y `last()` para consultar el último.
   * En `architecture.ports` he definido tres interfaces: `Input` (para leer parámetros como `String` o entero sin depender de Javalin), `Output` (para devolver el resultado como `String`) y `SeriesSerializer` (para serializar una `Series` sin meter Gson dentro de la arquitectura).
   * En `architecture.useCases` he creado la interfaz `UseCase` y su implementación `CalculateFibonacciSeriesUseCase`, que recibe `SeriesSerializer` por constructor (**inyección de dependencias**) y trabaja únicamente con Java puro, sin rastro de Javalin ni de Gson.
   * En `infrastructure.adapters` he implementado `ContextInput` (que adapta el `Context` de Javalin a la interfaz `Input`) y `JsonSeriesSerializer` (la única clase del proyecto que usa **Gson** para convertir la serie a JSON).

3. **Limpieza del `Main` y comprobación:**

   * He limpiado `Main.java` eliminando el cálculo antiguo y el `import` de Gson, dejando que solo cree `ContextInput`, ejecute `CalculateFibonacciSeriesUseCase(new JsonSeriesSerializer())` y devuelva `output.result()` mediante `context.result(...)`.
  

## Estructura del proyecto

* `software.ulpgc.katas.architecture.domain`: `Series`.
* `software.ulpgc.katas.architecture.ports`: `Input`, `Output` y `SeriesSerializer`.
* `software.ulpgc.katas.architecture.useCases`: `UseCase` y `CalculateFibonacciSeriesUseCase`.
* `software.ulpgc.katas.infrastructure.adapters`: `ContextInput` y `JsonSeriesSerializer`.
* `software.ulpgc.katas.Main`: punto de entrada que levanta el servidor Javalin en el puerto `8080` y registra la ruta `/fibonacci`.

## Cómo ejecutarlo

1. Abrir el proyecto en **IntelliJ IDEA**.
2. Dejar que **Maven** descargue las dependencias del `pom.xml` (Javalin, Gson y `slf4j-simple`).
3. Ejecutar `Main.java` para arrancar el servidor en el puerto `8080`.
4. Abrir en el navegador una URL como `http://localhost:8080/fibonacci?n=10` para obtener la serie en JSON (`[0,1,1,2,3,5,8,13,21,34]`).

## Vídeo 
Enlace al vídeo de la kata 4: https://youtu.be/u1k6OAeCMK0
