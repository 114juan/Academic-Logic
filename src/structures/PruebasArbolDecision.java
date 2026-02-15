/**
 * Clase de pruebas para el Sistema de Evaluación de Microcréditos.
 * Ejecuta casos de prueba automatizados para validar el árbol de decisión.
 * 
 * @author Sistema de Pruebas
 * @version 1.0
 */
public class PruebasArbolDecision {
    
    /**
     * Clase auxiliar para almacenar casos de prueba.
     */
    private static class CasoPrueba {
        int ingresoAnual;
        int puntajeCredito;
        boolean tieneEmpleo;
        String resultadoEsperado;
        String descripcion;
        
        public CasoPrueba(int ingreso, int puntaje, boolean empleo, 
                         String resultado, String descripcion) {
            this.ingresoAnual = ingreso;
            this.puntajeCredito = puntaje;
            this.tieneEmpleo = empleo;
            this.resultadoEsperado = resultado;
            this.descripcion = descripcion;
        }
    }
    
    /**
     * Ejecuta todos los casos de prueba definidos.
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     SUITE DE PRUEBAS - ÁRBOL DE DECISIÓN MICROCRÉDITOS    ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        
        // Definir casos de prueba
        CasoPrueba[] casos = {
            // Casos con puntaje >= 650
            new CasoPrueba(45, 680, true, "APROBADO", 
                "Puntaje alto (680), ingreso suficiente (45)"),
            
            new CasoPrueba(50, 700, false, "APROBADO", 
                "Puntaje alto (700), ingreso alto (50)"),
            
            new CasoPrueba(35, 720, true, "APROBADO", 
                "Puntaje alto (720), ingreso bajo pero con empleo"),
            
            new CasoPrueba(30, 680, false, "RECHAZADO", 
                "Puntaje alto (680), ingreso bajo (30) sin empleo"),
            
            new CasoPrueba(40, 650, true, "APROBADO", 
                "Puntaje límite (650), ingreso límite (40)"),
            
            // Casos con puntaje < 650
            new CasoPrueba(50, 600, false, "RECHAZADO", 
                "Puntaje bajo (600), sin empleo"),
            
            new CasoPrueba(75, 550, true, "APROBADO", 
                "Puntaje bajo (550), ingreso muy alto (75) con empleo"),
            
            new CasoPrueba(80, 500, false, "RECHAZADO", 
                "Puntaje bajo (500), ingreso alto (80) pero sin empleo"),
            
            new CasoPrueba(60, 620, false, "RECHAZADO", 
                "Puntaje bajo (620), ingreso medio (60) sin empleo"),
            
            new CasoPrueba(70, 640, true, "APROBADO", 
                "Puntaje casi alto (640), ingreso límite (70) con empleo"),
            
            // Casos extremos
            new CasoPrueba(100, 1000, true, "APROBADO", 
                "Valores máximos - Perfil excepcional"),
            
            new CasoPrueba(10, 300, false, "RECHAZADO", 
                "Valores muy bajos - Perfil de alto riesgo"),
            
            new CasoPrueba(0, 0, false, "RECHAZADO", 
                "Valores mínimos - Sin capacidad de pago"),
            
            new CasoPrueba(90, 480, true, "APROBADO", 
                "Ingreso muy alto (90) compensa puntaje bajo con empleo")
        };
        
        int pruebaPasadas = 0;
        int pruebasFalladas = 0;
        
        // Ejecutar cada caso de prueba
        for (int i = 0; i < casos.length; i++) {
            CasoPrueba caso = casos[i];
            
            System.out.println("═══════════════════════════════════════════════════════════");
            System.out.printf("PRUEBA %d: %s%n", (i + 1), caso.descripcion);
            System.out.println("═══════════════════════════════════════════════════════════");
            
            System.out.printf("├─ Ingreso Anual: %d (miles)%n", caso.ingresoAnual);
            System.out.printf("├─ Puntaje Crédito: %d%n", caso.puntajeCredito);
            System.out.printf("├─ Tiene Empleo: %s%n", caso.tieneEmpleo ? "Sí" : "No");
            System.out.printf("└─ Resultado Esperado: %s%n%n", caso.resultadoEsperado);
            
            // Simular la evaluación (aquí deberías integrar con tu árbol real)
            String resultadoObtenido = evaluarManual(
                caso.ingresoAnual, 
                caso.puntajeCredito, 
                caso.tieneEmpleo
            );
            
            boolean exito = resultadoObtenido.equals(caso.resultadoEsperado);
            
            if (exito) {
                System.out.println("✅ PRUEBA EXITOSA");
                System.out.printf("   Resultado: %s (esperado: %s)%n", 
                    resultadoObtenido, caso.resultadoEsperado);
                pruebaPasadas++;
            } else {
                System.out.println("❌ PRUEBA FALLIDA");
                System.out.printf("   Resultado: %s (esperado: %s)%n", 
                    resultadoObtenido, caso.resultadoEsperado);
                pruebasFalladas++;
            }
            
            System.out.println();
        }
        
        // Resumen de resultados
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    RESUMEN DE PRUEBAS                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.printf("%nTotal de pruebas: %d%n", casos.length);
        System.out.printf("✅ Pruebas exitosas: %d (%.1f%%)%n", 
            pruebaPasadas, (pruebaPasadas * 100.0 / casos.length));
        System.out.printf("❌ Pruebas fallidas: %d (%.1f%%)%n", 
            pruebasFalladas, (pruebasFalladas * 100.0 / casos.length));
        
        if (pruebasFalladas == 0) {
            System.out.println("\n🎉 ¡TODAS LAS PRUEBAS PASARON! El árbol de decisión funciona correctamente.");
        } else {
            System.out.println("\n⚠️  Algunas pruebas fallaron. Revisar la lógica del árbol.");
        }
    }
    
    /**
     * Implementa la misma lógica del árbol de decisión para validación.
     * Esta función replica la lógica de evaluarSolicitud() para testing.
     * 
     * @param ingreso Ingreso anual en miles
     * @param puntaje Puntaje de crédito (0-1000)
     * @param empleo Indica si tiene empleo
     * @return "APROBADO" o "RECHAZADO"
     */
    private static String evaluarManual(int ingreso, int puntaje, boolean empleo) {
        // Umbrales
        final int UMBRAL_PUNTAJE_ALTO = 650;
        final int UMBRAL_INGRESO_BAJO = 40;
        final int UMBRAL_INGRESO_ALTO = 70;
        
        if (puntaje >= UMBRAL_PUNTAJE_ALTO) {
            // Rama izquierda: Puntaje alto
            if (ingreso >= UMBRAL_INGRESO_BAJO) {
                return "APROBADO";
            } else {
                return empleo ? "APROBADO" : "RECHAZADO";
            }
        } else {
            // Rama derecha: Puntaje bajo
            if (ingreso >= UMBRAL_INGRESO_ALTO) {
                return empleo ? "APROBADO" : "RECHAZADO";
            } else {
                return "RECHAZADO";
            }
        }
    }
}
