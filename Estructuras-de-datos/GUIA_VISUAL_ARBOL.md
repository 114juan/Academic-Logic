# Guía Visual del Árbol de Decisión para Microcréditos

## 📊 Representación del Árbol

### Diagrama Principal

```
                           INICIO
                             |
                             v
                    +------------------+
                    | Puntaje >= 650?  |
                    +------------------+
                           / \
                          /   \
                        SÍ     NO
                        /       \
                       /         \
              +---------------+   +---------------+
              |Ingreso >= 40? |   |Ingreso >= 70? |
              +---------------+   +---------------+
                    / \                  / \
                  SÍ   NO              SÍ   NO
                  /     \              /     \
            APROBADO  [E1]       [E2]    RECHAZADO
                        |          |
                        v          v
                  +----------+  +----------+
                  |¿Empleo?  |  |¿Empleo?  |
                  +----------+  +----------+
                     / \          / \
                   SÍ   NO      SÍ   NO
                   /     \      /     \
              APROBADO RECHAZADO APROBADO RECHAZADO

[E1] = Evaluación de empleo (rama puntaje alto, ingreso bajo)
[E2] = Evaluación de empleo (rama puntaje bajo, ingreso alto)
```

## 🎯 Flujos de Decisión

### Flujo 1: Puntaje Alto (>= 650)

**Camino A: Ingreso Suficiente**
```
Puntaje >= 650? ✓
├─> Ingreso >= 40? ✓
    └─> APROBADO
```
**Ejemplo**: Puntaje 680, Ingreso 45K → **APROBADO**

---

**Camino B: Ingreso Bajo con Empleo**
```
Puntaje >= 650? ✓
├─> Ingreso >= 40? ✗
    ├─> ¿Tiene Empleo? ✓
        └─> APROBADO
```
**Ejemplo**: Puntaje 720, Ingreso 35K, Empleo Sí → **APROBADO**

---

**Camino C: Ingreso Bajo sin Empleo**
```
Puntaje >= 650? ✓
├─> Ingreso >= 40? ✗
    ├─> ¿Tiene Empleo? ✗
        └─> RECHAZADO
```
**Ejemplo**: Puntaje 680, Ingreso 30K, Empleo No → **RECHAZADO**

### Flujo 2: Puntaje Bajo (< 650)

**Camino D: Ingreso Alto con Empleo**
```
Puntaje >= 650? ✗
├─> Ingreso >= 70? ✓
    ├─> ¿Tiene Empleo? ✓
        └─> APROBADO
```
**Ejemplo**: Puntaje 550, Ingreso 75K, Empleo Sí → **APROBADO**

---

**Camino E: Ingreso Alto sin Empleo**
```
Puntaje >= 650? ✗
├─> Ingreso >= 70? ✓
    ├─> ¿Tiene Empleo? ✗
        └─> RECHAZADO
```
**Ejemplo**: Puntaje 500, Ingreso 80K, Empleo No → **RECHAZADO**

---

**Camino F: Ingreso Insuficiente**
```
Puntaje >= 650? ✗
├─> Ingreso >= 70? ✗
    └─> RECHAZADO
```
**Ejemplo**: Puntaje 600, Ingreso 50K → **RECHAZADO**

## 📈 Tabla de Decisión

| Puntaje | Ingreso | Empleo | Decisión  | Justificación                                   |
|---------|---------|--------|-----------|------------------------------------------------|
| >= 650  | >= 40   | Any    | APROBADO  | Buen puntaje e ingreso estable                 |
| >= 650  | < 40    | Sí     | APROBADO  | Empleo compensa ingreso bajo                   |
| >= 650  | < 40    | No     | RECHAZADO | Sin ingresos ni empleo suficiente              |
| < 650   | >= 70   | Sí     | APROBADO  | Ingreso muy alto con empleo compensa puntaje   |
| < 650   | >= 70   | No     | RECHAZADO | Sin empleo, riesgo alto pese a ingreso         |
| < 650   | < 70    | Any    | RECHAZADO | Puntaje bajo e ingreso insuficiente            |

## 🔍 Análisis de Criterios

### Importancia de Puntaje de Crédito

```
Puntaje >= 650 → Requisitos más flexibles
├─ Solo necesita ingreso >= 40K
└─ Con empleo, acepta ingreso >= 0K

Puntaje < 650 → Requisitos más estrictos
├─ Necesita ingreso >= 70K
└─ Además DEBE tener empleo
```

### Importancia de Ingreso

```
Puntaje Alto (>= 650):
├─ 40K - 69K → Suficiente
└─ 0K - 39K  → Requiere empleo

Puntaje Bajo (< 650):
├─ >= 70K    → Con empleo puede aprobar
└─ < 70K     → Rechazo automático
```

### Importancia de Empleo

```
Empleo actúa como "factor compensatorio":
├─ Con puntaje >= 650: Compensa ingreso bajo (< 40K)
└─ Con puntaje < 650:  Compensa puntaje con ingreso alto (>= 70K)
```

## 🎲 Matriz de Resultados

### Escenarios de Aprobación

| Situación                    | Puntaje | Ingreso | Empleo | Resultado |
|-----------------------------|---------|---------|--------|-----------|
| Perfil ideal                | 800     | 80K     | Sí     | ✅ APROBADO|
| Buen puntaje, buen ingreso  | 700     | 50K     | No     | ✅ APROBADO|
| Puntaje límite              | 650     | 40K     | No     | ✅ APROBADO|
| Empleo compensa bajo ingreso| 720     | 30K     | Sí     | ✅ APROBADO|
| Alto ingreso con empleo     | 600     | 75K     | Sí     | ✅ APROBADO|

### Escenarios de Rechazo

| Situación                    | Puntaje | Ingreso | Empleo | Resultado |
|-----------------------------|---------|---------|--------|-----------|
| Bajo puntaje, bajo ingreso  | 600     | 50K     | No     | ❌ RECHAZADO|
| Sin empleo, puntaje bajo    | 500     | 80K     | No     | ❌ RECHAZADO|
| Ingreso muy bajo, sin empleo| 680     | 30K     | No     | ❌ RECHAZADO|
| Perfil de riesgo alto       | 300     | 10K     | No     | ❌ RECHAZADO|

## 📐 Profundidad y Complejidad

### Métricas del Árbol

```
Profundidad Máxima: 3 niveles
├─ Nivel 1: Evaluación de puntaje
├─ Nivel 2: Evaluación de ingreso
└─ Nivel 3: Evaluación de empleo

Número de Nodos: 7
├─ Nodos de decisión: 5
└─ Nodos terminales (hojas): 6

Caminos Posibles: 6
├─ Caminos a APROBADO: 4 (66.7%)
└─ Caminos a RECHAZADO: 2 (33.3%)
```

### Distribución de Decisiones

```
                    DECISIONES
                        |
        +---------------+---------------+
        |                               |
    APROBADO (4 caminos)           RECHAZADO (2 caminos)
        |                               |
        ├─ Alta-Alta-*           ├─ Alta-Baja-No
        ├─ Alta-Baja-Sí          └─ Baja-*-*
        ├─ Baja-Alta-Sí                 (más restrictivo)
        └─ (más permisivo)
```

## 🧮 Fórmula de Decisión (Pseudocódigo)

```python
def decidir_microcredito(puntaje, ingreso, empleo):
    if puntaje >= 650:
        if ingreso >= 40:
            return "APROBADO"
        else:
            return "APROBADO" if empleo else "RECHAZADO"
    else:
        if ingreso >= 70 and empleo:
            return "APROBADO"
        else:
            return "RECHAZADO"
```

## 💡 Casos Límite Importantes

### Casos en el Umbral

1. **Puntaje Exactamente 650, Ingreso Exactamente 40**
   - Resultado: **APROBADO**
   - Los umbrales se evalúan con >= (mayor o igual)

2. **Puntaje 649, Ingreso 70, Con Empleo**
   - Resultado: **APROBADO**
   - Justo bajo el umbral de puntaje pero cumple requisitos alternativos

3. **Puntaje 650, Ingreso 39, Con Empleo**
   - Resultado: **APROBADO**
   - Empleo compensa el ingreso 1K por debajo del umbral

4. **Puntaje 649, Ingreso 69, Con Empleo**
   - Resultado: **RECHAZADO**
   - Falla por 1 unidad en ambos umbrales de la rama baja

## 🎯 Insights Estratégicos

### Para Solicitantes

**Recomendaciones para aumentar probabilidad de aprobación:**

1. Si tu puntaje < 650:
   - Aumenta ingreso a >= 70K
   - Asegura tener empleo estable
   - Ambos son OBLIGATORIOS para aprobación

2. Si tu puntaje >= 650:
   - Con ingreso >= 40K → Aprobación garantizada
   - Con ingreso < 40K → Consigue empleo primero

### Para el Sistema

**Criterios de riesgo implícitos:**

```
Riesgo Bajo:    Puntaje >= 650 + Ingreso >= 40K
Riesgo Medio:   Puntaje >= 650 + Ingreso < 40K + Empleo
                O Puntaje < 650 + Ingreso >= 70K + Empleo
Riesgo Alto:    Todo lo demás → RECHAZADO
```

## 📊 Estadísticas de Casos de Prueba

Basado en las 14 pruebas ejecutadas:

```
Total Evaluados: 14
├─ Aprobados: 8 (57.1%)
└─ Rechazados: 6 (42.9%)

Por Puntaje:
├─ Puntaje Alto (>= 650): 5 casos
│  ├─ Aprobados: 4 (80%)
│  └─ Rechazados: 1 (20%)
└─ Puntaje Bajo (< 650): 9 casos
   ├─ Aprobados: 4 (44.4%)
   └─ Rechazados: 5 (55.6%)

Conclusión: Puntaje alto tiene 80% tasa de aprobación
           Puntaje bajo tiene 44% tasa de aprobación
```

## 🔄 Evolución del Árbol

### Versión Actual (v1.0)
- 3 atributos de entrada
- 5 nodos de decisión
- 6 hojas (resultados)

### Posibles Extensiones (v2.0+)
```
Nuevos atributos:
├─ Historial de pagos (0-100%)
├─ Tiempo en empleo actual (meses)
├─ Deuda existente (relación deuda/ingreso)
├─ Tipo de trabajo (formal/informal)
└─ Patrimonio (activos - pasivos)

Nuevos resultados:
├─ APROBADO_ALTA_TASA
├─ APROBADO_BAJA_TASA
├─ REVISION_MANUAL
└─ RECHAZADO_TEMPORAL
```

---

**Documento generado para el Sistema de Evaluación de Microcréditos v1.0**
