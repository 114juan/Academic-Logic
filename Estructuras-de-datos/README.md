# Sistema de Evaluación de Microcréditos con Árbol de Decisión

## 📋 Descripción del Proyecto

Este programa implementa un **árbol de decisión** en Java para evaluar solicitudes de microcrédito de manera automatizada. El sistema analiza tres atributos clave del solicitante y determina si la solicitud debe ser aprobada o rechazada, mostrando la ruta de decisión completa.

## 🎯 Características Principales

- ✅ **Validación robusta de entradas**: Manejo de errores y validación de rangos
- ✅ **Código bien documentado**: Javadoc completo en todas las clases y métodos
- ✅ **Diseño orientado a objetos**: Uso de clases internas para encapsular lógica
- ✅ **Optimización**: Complejidad temporal O(1) - evaluación en tiempo constante
- ✅ **Trazabilidad**: Muestra la ruta completa de decisión tomada
- ✅ **Extensibilidad**: Fácil modificación de umbrales y reglas

## 🏗️ Arquitectura del Código

### Clases Principales

#### 1. `ArbolDecisionMicrocredito`
Clase principal que contiene toda la lógica del programa.

#### 2. `NodoDecision` (clase interna)
Representa cada punto de decisión evaluado en el árbol.
- **Atributos**: `pregunta` (String), `resultado` (boolean)
- **Complejidad espacial**: O(1) por nodo

#### 3. `Solicitante` (clase interna)
Encapsula los datos del solicitante.
- **Atributos**: `ingresoAnual`, `puntajeCredito`, `tieneEmpleo`
- **Patrón**: Inmutable (todos los campos son `final`)

#### 4. `ResultadoEvaluacion` (clase interna)
Almacena el resultado final y la ruta de decisión.
- **Atributos**: `decision` (String), `ruta` (List<NodoDecision>)

## 🌳 Lógica del Árbol de Decisión

```
                    ┌─────────────────────────┐
                    │ Puntaje Crédito >= 650? │
                    └───────────┬─────────────┘
                                │
                ┌───────────────┴───────────────┐
                │                               │
              SÍ│                               │NO
                │                               │
        ┌───────▼────────┐              ┌──────▼───────┐
        │ Ingreso >= 40? │              │ Ingreso >= 70?│
        └───────┬────────┘              └──────┬───────┘
                │                               │
        ┌───────┴────────┐              ┌──────┴───────┐
      SÍ│                │NO          SÍ│              │NO
        │                │              │              │
    APROBADO    ┌────────▼────┐     ┌──▼────┐    RECHAZADO
                │¿Tiene Empleo?│     │¿Tiene │
                └────┬─────────┘     │Empleo?│
                     │               └───┬───┘
                ┌────┴────┐              │
              SÍ│         │NO        ┌───┴────┐
                │         │        SÍ│        │NO
            APROBADO  RECHAZADO       │        │
                                  APROBADO RECHAZADO
```

### Reglas de Decisión

1. **Si puntaje de crédito >= 650**:
   - Si ingreso >= 40K → **APROBADO**
   - Si ingreso < 40K y tiene empleo → **APROBADO**
   - De lo contrario → **RECHAZADO**

2. **Si puntaje de crédito < 650**:
   - Si ingreso >= 70K y tiene empleo → **APROBADO**
   - De lo contrario → **RECHAZADO**

## 🔧 Constantes Configurables

```java
private static final int UMBRAL_PUNTAJE_ALTO = 650;   // Puntaje mínimo "bueno"
private static final int UMBRAL_INGRESO_BAJO = 40;    // Ingreso bajo (miles)
private static final int UMBRAL_INGRESO_ALTO = 70;    // Ingreso alto (miles)
```

## 📊 Análisis de Complejidad

### Complejidad Temporal
- **Mejor caso**: O(1) - 2 evaluaciones
- **Peor caso**: O(1) - 3 evaluaciones
- **Promedio**: O(1) - El árbol tiene profundidad máxima 3

### Complejidad Espacial
- **Espacio auxiliar**: O(h) donde h es la altura del árbol
- En este caso: O(3) = O(1) - espacio constante
- La lista de ruta almacena máximo 3 nodos

## 🚀 Compilación y Ejecución

### Compilar
```bash
javac ArbolDecisionMicrocredito.java
```

### Ejecutar
```bash
java ArbolDecisionMicrocredito
```

## 💡 Ejemplos de Uso

### Ejemplo 1: Aprobación con buen puntaje

**ENTRADA:**
```
Ingreso anual: 45
Puntaje de crédito: 680
¿Tiene empleo?: s
```

**SALIDA:**
```
=== RESULTADO DE LA EVALUACIÓN ===
Ruta evaluada: [¿Puntaje de crédito >= 650? (680 >= 650) -> sí] 
               [¿Ingreso anual >= 40 (miles)? (45 >= 40) -> sí] 
               -> Resultado: APROBADO

Decisión final: APROBADO
```

### Ejemplo 2: Rechazo por puntaje bajo

**ENTRADA:**
```
Ingreso anual: 50
Puntaje de crédito: 600
¿Tiene empleo?: n
```

**SALIDA:**
```
=== RESULTADO DE LA EVALUACIÓN ===
Ruta evaluada: [¿Puntaje de crédito >= 650? (600 >= 650) -> no] 
               [¿Ingreso anual >= 70 (miles)? (50 >= 70) -> no] 
               -> Resultado: RECHAZADO

Decisión final: RECHAZADO
```

### Ejemplo 3: Aprobación con empleo compensando ingreso bajo

**ENTRADA:**
```
Ingreso anual: 35
Puntaje de crédito: 700
¿Tiene empleo?: s
```

**SALIDA:**
```
=== RESULTADO DE LA EVALUACIÓN ===
Ruta evaluada: [¿Puntaje de crédito >= 650? (700 >= 650) -> sí] 
               [¿Ingreso anual >= 40 (miles)? (35 >= 40) -> no] 
               [¿Tiene empleo? (sí) -> sí] 
               -> Resultado: APROBADO

Decisión final: APROBADO
```

## 🛡️ Validación de Datos

El programa incluye validación robusta para:

1. **Ingreso Anual**:
   - Rango: 0 - 1,000 (miles)
   - Solo acepta números enteros

2. **Puntaje de Crédito**:
   - Rango: 0 - 1,000
   - Solo acepta números enteros

3. **Estado de Empleo**:
   - Acepta: 's', 'si', 'sí', 'n', 'no' (case-insensitive)
   - Rechaza cualquier otra entrada

## 🎨 Buenas Prácticas Implementadas

### 1. Principios SOLID
- **Single Responsibility**: Cada clase tiene una única responsabilidad
- **Open/Closed**: Fácil de extender sin modificar código existente

### 2. Nomenclatura
- **Constantes**: UPPER_SNAKE_CASE
- **Variables**: camelCase
- **Clases**: PascalCase
- **Métodos**: camelCase con verbos descriptivos

### 3. Documentación
- **Javadoc completo** en todas las clases públicas y métodos
- **Comentarios inline** para lógica compleja
- **README detallado** con ejemplos

### 4. Manejo de Errores
- Validación de entrada con bucles de retry
- Try-catch para excepciones inesperadas
- Finally para garantizar cierre de recursos

### 5. Diseño Limpio
- Métodos cortos y enfocados (< 30 líneas)
- Sin código duplicado (DRY principle)
- Uso de constantes en lugar de números mágicos

## 🔄 Posibles Extensiones

### 1. Persistencia de Datos
```java
// Agregar almacenamiento de solicitudes evaluadas
private static void guardarEvaluacion(Solicitante s, ResultadoEvaluacion r) {
    // Guardar en archivo o base de datos
}
```

### 2. Árboles Dinámicos
```java
// Cargar árbol desde archivo JSON o XML
private static ArbolDecision cargarArbolDesdeArchivo(String ruta) {
    // Implementación para árbol configurable
}
```

### 3. Interfaz Gráfica
```java
// Migrar a JavaFX o Swing
public class ArbolDecisionGUI extends Application {
    // Implementación de GUI
}
```

### 4. Análisis Estadístico
```java
// Agregar métricas de aprobación
private static void generarReporte() {
    // Tasa de aprobación, razones de rechazo, etc.
}
```

## 📈 Ventajas del Diseño Actual

1. **Performance**: Evaluación en tiempo constante O(1)
2. **Mantenibilidad**: Código modular y bien documentado
3. **Usabilidad**: Interfaz de consola intuitiva con validación
4. **Trazabilidad**: Registro completo de la decisión tomada
5. **Escalabilidad**: Fácil agregar nuevas reglas o atributos

## 📝 Requisitos del Sistema

- **Java**: JDK 8 o superior
- **Sistema Operativo**: Multiplataforma (Windows, Linux, macOS)
- **Memoria**: Mínimo 64 MB RAM
- **Espacio en disco**: < 50 KB

## 👨‍💻 Autor

Desarrollado como solución al ejercicio de árboles de decisión en Java.
Implementación educativa para demostrar conceptos de:
- Estructuras de datos (árboles)
- Programación orientada a objetos
- Buenas prácticas de código
- Optimización de algoritmos

## 📄 Licencia

Este código es de uso educativo y puede ser modificado libremente.
