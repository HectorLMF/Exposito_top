# Informe de Cambios - Correcciones de SonarQube

Este documento detalla las correcciones realizadas en el código basadas en el análisis de SonarQube, centrándose en los problemas de severidad High y Medium.

## Problemas Corregidos

### Severidad: BLOCKER/HIGH

1. **Resources should be closed (S2095)**
   - Archivo: `ExpositoUtilities.java`
   - Error: Los recursos como BufferedReader y BufferedWriter no se cerraban adecuadamente
   - Solución: Implementado try-with-resources para asegurar el cierre automático de recursos
   ```java
   try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
       // código aquí
   }
   ```

2. **Try-with-resources should be used (S2093)**
   - Archivo: `ExpositoUtilities.java`
   - Error: Uso de try-catch-finally manual para manejo de recursos
   - Solución: Convertido a try-with-resources para mejor manejo de recursos y menos código

3. **Cognitive Complexity (S3776)**
   - Archivo: `ExpositoUtilities.java`
   - Error: Algunos métodos tenían una complejidad cognitiva demasiado alta
   - Solución: Simplificados los métodos usando StringBuilder y mejores estructuras de datos

### Severidad: MAJOR/MEDIUM

1. **Utility class constructor (S1118)**
   - Archivo: `ExpositoUtilities.java`
   - Error: Constructor público implícito en clase de utilidades
   - Solución: Añadido constructor privado para evitar instanciación
   ```java
   private ExpositoUtilities() {
       // Utility class should not be instantiated
   }
   ```

2. **String concatenation in loops (S1643)**
   - Archivo: `ExpositoUtilities.java`
   - Error: Concatenación de strings usando + en bucles
   - Solución: Reemplazado por StringBuilder para mejor rendimiento
   ```java
   StringBuilder format = new StringBuilder();
   for (int i = 0; i < strings.size(); i++) {
       format.append("%").append(i + 1)...;
   }
   ```

3. **NullPointerException potential (S2259)**
   - Archivo: `ExpositoUtilities.java`
   - Error: Posible NPE al usar reader.close()
   - Solución: Implementado try-with-resources que maneja el cierre seguro

4. **Collection implementation in method signature (S1319)**
   - Error: Uso de ArrayList en firmas de método en lugar de List
   - Solución: Cambiado a interfaz List para mejor diseño
   ```java
   public static String getFormat(List<Integer> strings)
   ```


5. **Return null vs empty array (S1168)**
   - Error: Método multiplyMatrices retornaba null en caso de error
   - Solución: Devuelve array vacío en su lugar para evitar NPEs
   ```java
   if (a.length == 0 || a[0].length != b.length) {
       return new double[0][0];
   }
   ```

6. **Redundant String Operations (S1643)**
   - Error: Operaciones redundantes con strings y concatenación ineficiente
   - Solución: Simplificado usando StringBuilder y repeat()
   ```java
   StringBuilder formatBuilder = new StringBuilder("0.");
   formatBuilder.append("0".repeat(zeros));
   ```

7. **Empty catch blocks (S108)**
   - Error: Bloques catch vacíos
   - Solución: Añadido logging apropiado en todos los bloques catch

8. **Imports duplicados y no usados**
   - Error: Imports redundantes y algunos no utilizados
   - Solución: Limpieza y organización de imports

## Problemas Pendientes de Menor Severidad

Quedan solo problemas de severidad MINOR que podrían abordarse en futuras iteraciones:
- Convenciones de nombres de variables y métodos
- Mejoras en el orden de los modificadores
- Optimizaciones menores de formato