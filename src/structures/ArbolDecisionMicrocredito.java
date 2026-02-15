import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 * Programa que implementa un árbol de decisión para evaluar solicitudes de microcrédito.
 * 
 * El árbol evalúa tres atributos del solicitante:
 * - Ingreso anual (en miles)
 * - Puntaje de crédito (0-1000)
 * - Estado de empleo (sí/no)
 * 
 * @author Sistema de Evaluación de Créditos
 * @version 1.0
 */
public class ArbolDecisionMicrocredito {
    
    // Constantes para umbrales de decisión
    private static final int UMBRAL_PUNTAJE_ALTO = 650;
    private static final int UMBRAL_INGRESO_BAJO = 40;
    private static final int UMBRAL_INGRESO_ALTO = 70;
    
    // Constantes para resultados
    private static final String APROBADO = "APROBADO";
    private static final String RECHAZADO = "RECHAZADO";
    
    /**
     * Clase interna que representa un nodo de decisión en el árbol.
     * Almacena la pregunta evaluada y el resultado de la comparación.
     */
    private static class NodoDecision {
        private final String pregunta;
        private final boolean resultado;
        
        /**
         * Constructor del nodo de decisión.
         * 
         * @param pregunta Descripción de la condición evaluada
         * @param resultado Resultado booleano de la evaluación
         */
        public NodoDecision(String pregunta, boolean resultado) {
            this.pregunta = pregunta;
            this.resultado = resultado;
        }
        
        /**
         * Convierte el nodo a formato String legible.
         * 
         * @return Representación en texto del nodo
         */
        @Override
        public String toString() {
            return String.format("[%s -> %s]", pregunta, resultado ? "sí" : "no");
        }
    }
    
    /**
     * Clase que encapsula los datos del solicitante.
     */
    private static class Solicitante {
        private final int ingresoAnual;
        private final int puntajeCredito;
        private final boolean tieneEmpleo;
        
        /**
         * Constructor del solicitante.
         * 
         * @param ingresoAnual Ingreso anual en miles
         * @param puntajeCredito Puntaje de crédito (0-1000)
         * @param tieneEmpleo Indica si tiene empleo
         */
        public Solicitante(int ingresoAnual, int puntajeCredito, boolean tieneEmpleo) {
            this.ingresoAnual = ingresoAnual;
            this.puntajeCredito = puntajeCredito;
            this.tieneEmpleo = tieneEmpleo;
        }
        
        public int getIngresoAnual() {
            return ingresoAnual;
        }
        
        public int getPuntajeCredito() {
            return puntajeCredito;
        }
        
        public boolean tieneEmpleo() {
            return tieneEmpleo;
        }
    }
    
    /**
     * Clase que representa el resultado de la evaluación del árbol.
     */
    private static class ResultadoEvaluacion {
        private final String decision;
        private final List<NodoDecision> ruta;
        
        /**
         * Constructor del resultado.
         * 
         * @param decision Decisión final (APROBADO/RECHAZADO)
         * @param ruta Lista de nodos evaluados en el recorrido
         */
        public ResultadoEvaluacion(String decision, List<NodoDecision> ruta) {
            this.decision = decision;
            this.ruta = ruta;
        }
        
        public String getDecision() {
            return decision;
        }
        
        public List<NodoDecision> getRuta() {
            return ruta;
        }
    }
    
    /**
     * Evalúa la solicitud de microcrédito usando el árbol de decisión.
     * 
     * Lógica del árbol:
     * 1. Si puntaje >= 650:
     *    - Si ingreso >= 40: APROBADO
     *    - Si ingreso < 40 y tiene empleo: APROBADO
     *    - De lo contrario: RECHAZADO
     * 2. Si puntaje < 650:
     *    - Si ingreso >= 70 y tiene empleo: APROBADO
     *    - De lo contrario: RECHAZADO
     * 
     * @param solicitante Objeto con los datos del solicitante
     * @return ResultadoEvaluacion con la decisión y la ruta tomada
     */
    private static ResultadoEvaluacion evaluarSolicitud(Solicitante solicitante) {
        List<NodoDecision> ruta = new ArrayList<>();
        String decision;
        
        // Nodo raíz: Evaluar puntaje de crédito
        boolean puntajeAlto = solicitante.getPuntajeCredito() >= UMBRAL_PUNTAJE_ALTO;
        String preguntaPuntaje = String.format(
            "¿Puntaje de crédito >= %d? (%d >= %d)",
            UMBRAL_PUNTAJE_ALTO,
            solicitante.getPuntajeCredito(),
            UMBRAL_PUNTAJE_ALTO
        );
        ruta.add(new NodoDecision(preguntaPuntaje, puntajeAlto));
        
        if (puntajeAlto) {
            // Rama izquierda: Puntaje alto
            boolean ingresoSuficiente = solicitante.getIngresoAnual() >= UMBRAL_INGRESO_BAJO;
            String preguntaIngreso = String.format(
                "¿Ingreso anual >= %d (miles)? (%d >= %d)",
                UMBRAL_INGRESO_BAJO,
                solicitante.getIngresoAnual(),
                UMBRAL_INGRESO_BAJO
            );
            ruta.add(new NodoDecision(preguntaIngreso, ingresoSuficiente));
            
            if (ingresoSuficiente) {
                decision = APROBADO;
            } else {
                // Evaluar si tiene empleo
                String preguntaEmpleo = String.format(
                    "¿Tiene empleo? (%s)",
                    solicitante.tieneEmpleo() ? "sí" : "no"
                );
                ruta.add(new NodoDecision(preguntaEmpleo, solicitante.tieneEmpleo()));
                decision = solicitante.tieneEmpleo() ? APROBADO : RECHAZADO;
            }
        } else {
            // Rama derecha: Puntaje bajo
            boolean ingresoMuyAlto = solicitante.getIngresoAnual() >= UMBRAL_INGRESO_ALTO;
            String preguntaIngreso = String.format(
                "¿Ingreso anual >= %d (miles)? (%d >= %d)",
                UMBRAL_INGRESO_ALTO,
                solicitante.getIngresoAnual(),
                UMBRAL_INGRESO_ALTO
            );
            ruta.add(new NodoDecision(preguntaIngreso, ingresoMuyAlto));
            
            if (ingresoMuyAlto) {
                // Evaluar si tiene empleo
                String preguntaEmpleo = String.format(
                    "¿Tiene empleo? (%s)",
                    solicitante.tieneEmpleo() ? "sí" : "no"
                );
                ruta.add(new NodoDecision(preguntaEmpleo, solicitante.tieneEmpleo()));
                decision = solicitante.tieneEmpleo() ? APROBADO : RECHAZADO;
            } else {
                decision = RECHAZADO;
            }
        }
        
        return new ResultadoEvaluacion(decision, ruta);
    }
    
    /**
     * Muestra el resultado de la evaluación en formato legible.
     * 
     * @param resultado Objeto con la decisión y la ruta del árbol
     */
    private static void mostrarResultado(ResultadoEvaluacion resultado) {
        System.out.println("\n=== RESULTADO DE LA EVALUACIÓN ===");
        System.out.print("Ruta evaluada: ");
        
        // Imprimir cada nodo de la ruta
        for (NodoDecision nodo : resultado.getRuta()) {
            System.out.print(nodo + " ");
        }
        
        System.out.println("-> Resultado: " + resultado.getDecision());
        System.out.println("\nDecisión final: " + resultado.getDecision());
    }
    
    /**
     * Solicita y valida la entrada de un valor entero.
     * 
     * @param scanner Scanner para leer la entrada
     * @param mensaje Mensaje a mostrar al usuario
     * @param min Valor mínimo permitido
     * @param max Valor máximo permitido
     * @return Valor entero validado
     */
    private static int leerEntero(Scanner scanner, String mensaje, int min, int max) {
        int valor;
        while (true) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();
                if (valor >= min && valor <= max) {
                    scanner.nextLine(); // Limpiar buffer
                    return valor;
                } else {
                    System.out.printf("Error: El valor debe estar entre %d y %d%n", min, max);
                }
            } else {
                System.out.println("Error: Debe ingresar un número entero válido");
                scanner.next(); // Limpiar entrada inválida
            }
        }
    }
    
    /**
     * Solicita y valida la entrada de un valor booleano (s/n).
     * 
     * @param scanner Scanner para leer la entrada
     * @param mensaje Mensaje a mostrar al usuario
     * @return true si la respuesta es 's', false si es 'n'
     */
    private static boolean leerBooleano(Scanner scanner, String mensaje) {
        String respuesta;
        while (true) {
            System.out.print(mensaje);
            respuesta = scanner.nextLine().trim().toLowerCase();
            
            if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")) {
                return true;
            } else if (respuesta.equals("n") || respuesta.equals("no")) {
                return false;
            } else {
                System.out.println("Error: Debe ingresar 's' para sí o 'n' para no");
            }
        }
    }
    
    /**
     * Método principal que ejecuta el programa.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE EVALUACIÓN DE MICROCRÉDITOS               ║");
        System.out.println("║  Árbol de Decisión Automatizado                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
        
        try {
            // Solicitar datos del solicitante con validación
            int ingresoAnual = leerEntero(
                scanner,
                "Ingrese el ingreso anual (en miles, ej: 45 para $45,000): ",
                0,
                1000
            );
            
            int puntajeCredito = leerEntero(
                scanner,
                "Ingrese el puntaje de crédito (0-1000): ",
                0,
                1000
            );
            
            boolean tieneEmpleo = leerBooleano(
                scanner,
                "¿Tiene empleo actualmente? (s/n): "
            );
            
            // Crear objeto solicitante
            Solicitante solicitante = new Solicitante(ingresoAnual, puntajeCredito, tieneEmpleo);
            
            // Evaluar solicitud
            ResultadoEvaluacion resultado = evaluarSolicitud(solicitante);
            
            // Mostrar resultado
            mostrarResultado(resultado);
            
            // Opción para evaluar otro solicitante
            System.out.print("\n¿Desea evaluar otro solicitante? (s/n): ");
            String continuar = scanner.nextLine().trim().toLowerCase();
            
            if (continuar.equals("s") || continuar.equals("si") || continuar.equals("sí")) {
                System.out.println("\n" + "=".repeat(56) + "\n");
                main(args); // Recursión para nuevo solicitante
            } else {
                System.out.println("\n¡Gracias por usar el sistema de evaluación!");
            }
            
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
