# 🏆 Retos de Navidad 2026 — 1.ª Clasificada Global

Soluciones limpias, modulares y sin dependencias externas en **Java 21** para los **24 Retos de Navidad 2026**, organizados por **Next Digital, Lean Mind y sirviendo código**.

---

## 🥇 Resultado final

* **Clasificación:** **1.º puesto global** (mejor tiempo entre las 7 personas empatadas a puntuación máxima)
* **Retos completados:** 24 / 24
* **Puntuación total:** **82 puntos** (máxima puntuación posible, incluyendo el acierto en la acusación final)
* **Tiempo total (desempate):** **22 horas y 40 minutos**
* **Premio:** Altavoz **Marshall Emberton III**

---

## 🛠️ Requisitos y ejecución

* **Java 21** (solo biblioteca estándar del JDK, sin librerías de terceros).
* Cada programa recibe la ruta del fichero de entrada como argumento por línea de comandos (si no se indica, busca el archivo por defecto correspondiente al día).

```bash
# Ejemplo: compilar y ejecutar el Día 1
javac src/DIA1.java
java -cp src DIA1 ruta/al/dia-1.txt
```

## 📅 Índice de retos

| Día | Título | Enfoque / Técnica principal | Solución |
| :---: | :--- | :--- | :---: |
| 01 | Deploy en Nochebuena | Filtrado, ordenación estable y algoritmo voraz (presupuesto) | [`DIA01.java`](src/DIA01.java) |
| 02 | El mensaje de los elfos | Cifrado y descifrado César / ROT13 | [`DIA02.java`](src/DIA02.java) |
| 03 | El ascensor de la casa rural | Recorrido de secuencia y seguimiento de estado | [`DIA03.java`](src/DIA03.java) |
| 04 | Las bandejas de polvorones | Agrupación por bloques, suma y top-3 | [`DIA04.java`](src/DIA04.java) |
| 05 | Los logs no mienten | Deduplicación, filtrado temporal, anulaciones y ordenación | [`DIA05.java`](src/DIA05.java) |
| 06 | Dos regalos por el precio de uno | Búsqueda de par con suma objetivo (*Two Sum*) | [`DIA06.java`](src/DIA06.java) |
| 07 | Rudolph en el lago helado | Simulación en matriz 2D con deslizamiento y conjunto de visitados | [`DIA07.java`](src/DIA07.java) |
| 08 | Las cestas del guachinche | Gestión de inventario, sustitutos y transacciones atómicas | [`DIA08.java`](src/DIA08.java) |
| 09 | Papel de regalo | Cálculo de área superficial y cara mínima por caja | [`DIA09.java`](src/DIA09.java) |
| 10 | Las etiquetas mojadas | Extracción de primera y última cifra por línea | [`DIA10.java`](src/DIA10.java) |
| 11 | La lista de traviesos | Referencias vs. copias profundas e historial reversible (`deshacer`) | [`DIA11.java`](src/DIA11.java) |
| 12 | Las maletas facturadas | Intersección de conjuntos (`Set`) y mapeo de prioridades | [`DIA12.java`](src/DIA12.java) |
| 13 | El árbol de la oficina | Cola de prioridad (`PriorityQueue` / min-heap) y enteros de 64 bits (`long`) | [`DIA13.java`](src/DIA13.java) |
| 14 | Las indicaciones de la servilleta | Navegación en cuadrícula 2D y distancia Manhattan | [`DIA14.java`](src/DIA14.java) |
| 15 | Los turnos de cocina | Comparación e inclusión total de intervalos | [`DIA15.java`](src/DIA15.java) |
| 16 | No podemos encenderlo todo | Problema de la mochila 0/1 (programación dinámica) | [`DIA16.java`](src/DIA16.java) |
| 17 | Las contraseñas del wifi | Validación de cadenas y conteo de caracteres | [`DIA17.java`](src/DIA17.java) |
| 18 | La señal del walkie | Frecuencia de caracteres por columnas | [`DIA18.java`](src/DIA18.java) |
| 19 | El temporal | Ventana deslizante (sumas de 3 horas) | [`DIA19.java`](src/DIA19.java) |
| 20 | El último turrón | Modelado con `enum` y `record` (Piedra, Papel o Tijera) | [`DIA20.java`](src/DIA20.java) |
| 21 | ¿Buena o traviesa? | Validación de reglas sobre cadenas | [`DIA21.java`](src/DIA21.java) |
| 22 | La Lotería de Navidad | Mapa de frecuencias de sufijos en $O(N + Q)$ | [`DIA22.java`](src/DIA22.java) |
| 23 | Los códigos de las cajas | Checksum por frecuencias exactas (2 y 3) | [`DIA23.java`](src/DIA23.java) |
| 24 | Las vacaciones de Navidad | Emparejamiento bipartito con capacidad (caminos aumentantes / DFS) | [`DIA24.java`](src/DIA24.java) |
