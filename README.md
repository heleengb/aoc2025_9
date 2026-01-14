# Reto de Geometría Computacional - 1.0

**Arquitectura, estilo MVC (Model-View-Controller) con Patrón Command:**
El proyecto está estructurado para separar la lógica geométrica de la visualización y el control. En el paquete **model**, `Point` y `PointSpace` representan las estructuras geométricas y encapsulan las reglas de interacción espacial (como intersecciones y contención en polígonos). En el paquete **view**, `ConsoleResultPrinter` se encarga de la salida. En el **controller**, `GeometryController` orquesta el flujo: convierte el texto crudo en un espacio de puntos y delega el cálculo de áreas a comandos específicos.

**Principios aplicados:**
* **Responsabilidad Única (SRP):** Cada clase tiene una tarea única. `FileInputReader` solo lee datos, `PointSpace` gestiona la topología del espacio (muros y polígonos), y los comandos (`BoundingBoxAreaCommand`, `ValidRectangleAreaCommand`) encapsulan algoritmos específicos de cálculo de áreas.
* **Inversión de Dependencias (DIP):** El controlador y el main dependen de abstracciones (`InputReader`, `ResultPrinter`, `AreaCommand`), lo que permite cambiar la fuente de datos o la lógica de cálculo sin alterar el flujo principal.
* **Abierto-Cerrado (OCP):** El sistema es extensible. Si se necesita un nuevo cálculo de área (ej. "Área de triángulo mínimo"), basta con implementar una nueva clase `AreaCommand` sin modificar `PointSpace` ni el controlador.

**Extras:**
* **Patrón Command:** Permite aislar la lógica simple (Parte 1) de la lógica compleja con validaciones geométricas (Parte 2).
* **Optimización Geométrica:** Uso de `java.awt.Polygon` en el modelo para resolver eficientemente el problema de "Punto en Polígono" (Ray Casting) y lógica personalizada para detección de colisiones con muros.
* **Java Records:** Uso de `Point` para datos inmutables y de records internos (`Candidate`) para transportar datos temporales dentro de los comandos.
* **Streams Paralelos:** Uso de `parallel()` y `flatMap` para procesar todas las combinaciones de pares de puntos ($N^2$) de manera eficiente.
