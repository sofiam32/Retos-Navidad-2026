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
| 01 | Deploy en Nochebuena | Filtrado, ordenación estable y algoritmo voraz (presupuesto) | [`DIA1.java`](DIA1.java) |
| 02 | El mensaje de los elfos | Cifrado y descifrado César / ROT13 | [`DIA2.java`](DIA2.java) |
| 03 | El ascensor de la casa rural | Recorrido de secuencia y seguimiento de estado | [`DIA3.java`](DIA3.java) |
| 04 | Las bandejas de polvorones | Agrupación por bloques, suma y top-3 | [`DIA4.java`](DIA4.java) |
| 05 | Los logs no mienten | Deduplicación, filtrado temporal, anulaciones y ordenación | [`DIA5.java`](DIA5.java) |
| 06 | Dos regalos por el precio de uno | Búsqueda de par con suma objetivo (*Two Sum*) | [`DIA6.java`](DIA6.java) |
| 07 | Rudolph en el lago helado | Simulación en matriz 2D con deslizamiento y conjunto de visitados | [`DIA7.java`](DIA7.java) |
| 08 | Las cestas del guachinche | Gestión de inventario, sustitutos y transacciones atómicas | [`DIA8.java`](DIA8.java) |
| 09 | Papel de regalo | Cálculo de área superficial y cara mínima por caja | [`DIA9.java`](DIA9.java) |
| 10 | Las etiquetas mojadas | Extracción de primera y última cifra por línea | [`DIA10.java`](DIA10.java) |
| 11 | La lista de traviesos | Referencias vs. copias profundas e historial reversible (`deshacer`) | [`DIA11.java`](DIA11.java) |
| 12 | Las maletas facturadas | Intersección de conjuntos (`Set`) y mapeo de prioridades | [`DIA12.java`](DIA12.java) |
| 13 | El árbol de la oficina | Cola de prioridad (`PriorityQueue` / min-heap) y enteros de 64 bits (`long`) | [`DIA13.java`](DIA13.java) |
| 14 | Las indicaciones de la servilleta | Navegación en cuadrícula 2D y distancia Manhattan | [`DIA14.java`](DIA14.java) |
| 15 | Los turnos de cocina | Comparación e inclusión total de intervalos | [`DIA15.java`](DIA15.java) |
| 16 | No podemos encenderlo todo | Problema de la mochila 0/1 (programación dinámica) | [`DIA16.java`](DIA16.java) |
| 17 | Las contraseñas del wifi | Validación de cadenas y conteo de caracteres | [`DIA17.java`](DIA17.java) |
| 18 | La señal del walkie | Frecuencia de caracteres por columnas | [`DIA18.java`](DIA18.java) |
| 19 | El temporal | Ventana deslizante (sumas de 3 horas) | [`DIA19.java`](DIA19.java) |
| 20 | El último turrón | Modelado con `enum` y `record` (Piedra, Papel o Tijera) | [`DIA20.java`](DIA20.java) |
| 21 | ¿Buena o traviesa? | Validación de reglas sobre cadenas | [`DIA21.java`](DIA21.java) |
| 22 | La Lotería de Navidad | Mapa de frecuencias de sufijos en $O(N + Q)$ | [`DIA22.java`](DIA22.java) |
| 23 | Los códigos de las cajas | Checksum por frecuencias exactas (2 y 3) | [`DIA23.java`](DIA23.java) |
| 24 | Las vacaciones de Navidad | Emparejamiento bipartito con capacidad (caminos aumentantes / DFS) | [`DIA24.java`](DIA24.java) |
