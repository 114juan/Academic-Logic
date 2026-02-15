# 🚀 Inicio Rápido - Sistema de Microcréditos

## ⚡ Compilar y Ejecutar en 3 Pasos

### Paso 1: Compilar el Programa
```bash
javac ArbolDecisionMicrocredito.java
```

### Paso 2: Ejecutar el Programa
```bash
java ArbolDecisionMicrocredito
```

### Paso 3: Ingresar Datos
Cuando el programa solicite información, ingresa:
- **Ingreso anual**: Número entre 0-1000 (en miles)
- **Puntaje crédito**: Número entre 0-1000
- **¿Tiene empleo?**: `s` para Sí, `n` para No

---

## 📋 Ejemplo de Ejecución Completa

```
$ java ArbolDecisionMicrocredito

╔════════════════════════════════════════════════════════╗
║  SISTEMA DE EVALUACIÓN DE MICROCRÉDITOS               ║
║  Árbol de Decisión Automatizado                      ║
╚════════════════════════════════════════════════════════╝

Ingrese el ingreso anual (en miles, ej: 45 para $45,000): 45
Ingrese el puntaje de crédito (0-1000): 680
¿Tiene empleo actualmente? (s/n): s

=== RESULTADO DE LA EVALUACIÓN ===
Ruta evaluada: [¿Puntaje de crédito >= 650? (680 >= 650) -> sí] 
               [¿Ingreso anual >= 40 (miles)? (45 >= 40) -> sí] 
               -> Resultado: APROBADO

Decisión final: APROBADO

¿Desea evaluar otro solicitante? (s/n): n

¡Gracias por usar el sistema de evaluación!
```

---

## 🧪 Ejecutar Pruebas Automatizadas

Para verificar que el árbol funciona correctamente:

```bash
javac PruebasArbolDecision.java
java PruebasArbolDecision
```

Esto ejecutará 14 casos de prueba automáticos y mostrará:
- ✅ Pruebas exitosas
- ❌ Pruebas fallidas
- 📊 Resumen estadístico

---

## 📁 Archivos Incluidos

| Archivo                            | Descripción                                    |
|------------------------------------|------------------------------------------------|
| `ArbolDecisionMicrocredito.java`   | 🎯 Programa principal (ejecutar este)         |
| `PruebasArbolDecision.java`        | 🧪 Suite de pruebas automatizadas             |
| `README.md`                        | 📖 Documentación completa del proyecto        |
| `GUIA_VISUAL_ARBOL.md`            | 📊 Guía visual con diagramas y análisis       |
| `INICIO_RAPIDO.md`                 | ⚡ Este archivo de inicio rápido              |

---

## 🎯 Casos de Prueba Rápidos

### Caso 1: Aprobación Típica
```
Ingreso: 45
Puntaje: 680
Empleo: s
Resultado esperado: APROBADO
```

### Caso 2: Rechazo por Puntaje Bajo
```
Ingreso: 50
Puntaje: 600
Empleo: n
Resultado esperado: RECHAZADO
```

### Caso 3: Aprobación con Empleo Compensatorio
```
Ingreso: 75
Puntaje: 550
Empleo: s
Resultado esperado: APROBADO
```

---

## ⚠️ Solución de Problemas

### Error: "javac: command not found"
**Solución**: Instala Java JDK
```bash
# Ubuntu/Debian
sudo apt-get update
sudo apt-get install default-jdk

# macOS (con Homebrew)
brew install openjdk

# Windows
Descarga JDK desde: https://www.oracle.com/java/technologies/downloads/
```

### Error: "Could not find or load main class"
**Solución**: Asegúrate de estar en el directorio correcto
```bash
# Verifica que los archivos .class existen
ls *.class

# Si no existen, compila primero
javac ArbolDecisionMicrocredito.java
```

### Error al Ingresar Datos
**Solución**: Verifica el formato de entrada
- Ingreso y Puntaje: Solo números enteros
- Empleo: Solo `s`, `si`, `n`, `no` (case-insensitive)

---

## 💡 Consejos de Uso

1. **Primera Ejecución**: Prueba con los valores del Caso 1 para familiarizarte
2. **Validación**: El programa no acepta valores fuera de rango
3. **Múltiples Evaluaciones**: Puedes evaluar varios solicitantes seguidos
4. **Historial**: Cada evaluación muestra la ruta completa de decisión

---

## 📞 Soporte

Si encuentras problemas:
1. Revisa la sección "Solución de Problemas" arriba
2. Consulta el `README.md` para documentación detallada
3. Verifica que tienes Java 8 o superior instalado: `java -version`

---

## 🎓 Conceptos Aprendidos

Este proyecto demuestra:
- ✅ Implementación de árboles de decisión
- ✅ Programación orientada a objetos
- ✅ Validación de entrada de usuario
- ✅ Documentación profesional
- ✅ Pruebas automatizadas
- ✅ Buenas prácticas de código

---

**¡Listo para comenzar! 🎉**

Ejecuta `javac ArbolDecisionMicrocredito.java` seguido de `java ArbolDecisionMicrocredito`
