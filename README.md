# Examen Práctico Extra — Unidad 2 (Java, Consola)

## Duración
2 horas 30 minutos.

## Objetivo
Evaluar:
- Estructuras de control (if/else, while)
- Validación de entradas con Scanner.hasNextInt / hasNextDouble / hasNextBoolean
- Métodos static
- Control de flujo con continue, break y return
- Contadores y acumuladores (sin arreglos)

## Restricciones
1) Prohibido usar arreglos (arrays), colecciones (List, Set, Map) o streams.
2) Prohibido usar archivos, bases de datos o librerías externas.
3) Todo debe ser por consola.
4) No se acepta trabajo en la rama main. Si haces push a main, el examen queda reprobado.

## Dinámica (Git)
1) Clonar repositorio:
   git clone <URL_DEL_REPO>
2) Entrar al repositorio:
   cd <carpeta_del_repo>
3) Crear tu rama con la nomenclatura:
   nombre-apellido-gradoygrupo
   Ejemplo: juan-perez-2c
4) Cambiarte a tu rama:
   git checkout -b juan-perez-2c
5) Resolver el examen en tu rama. Haz commits.
6) Cuando el profesor autorice el push (ventana de 5 minutos):
   git push -u origin juan-perez-2c

## Estructura del proyecto
- src/Main.java
- src/ExtraU2Service.java
- RESPUESTAS.md

## Compilar y ejecutar (sin Maven/Gradle)
1) Compilar:
   javac -d out src/*.java
2) Ejecutar:
   java -cp out Main

## Problema: Consola de Control de Incidencias
El programa registra incidencias. Cada incidencia tiene:
1) Folio (String)
2) Tipo (int): 1) Red  2) Hardware  3) Software
3) Severidad (int): 1 a 5
4) Requiere visita (boolean): true/false
5) Minutos estimados (int): 5 a 240

El programa se ejecuta en ciclo y termina cuando el folio sea FIN (sin importar mayúsculas).

### Validaciones obligatorias
A) Folio
- No null / no vacío / no en blanco.
- Longitud exacta 6.
Si es inválido: imprimir "Folio inválido" y usar continue.

B) Tipo
- Debe ser entero (usar hasNextInt). Si NO es int: imprimir "Tipo inválido" y terminar con return.
- Debe estar entre 1..3. Si no: imprimir "Tipo inválido" y usar continue.

C) Severidad
- Debe ser entero (usar hasNextInt). Si NO es int: imprimir "Severidad inválida" y terminar con return.
- Debe estar entre 1..5. Si no: imprimir "Severidad inválida" y usar continue.

D) Requiere visita
- Debe ser boolean (usar hasNextBoolean). Si NO es boolean: imprimir "Visita inválida" y terminar con return.

E) Minutos
- Debe ser entero (usar hasNextInt). Si NO es int: imprimir "Minutos inválidos" y terminar con return.
- Debe estar entre 5..240. Si no: imprimir "Minutos inválidos" y usar continue.

### Reglas de negocio
1) Si tipo = Red (1) y severidad = 5 y requiereVisita = true:
   - Imprimir "ALERTA CRÍTICA"
   - Terminar el ciclo con break
2) Clasificar prioridad (método static):
   - P1 si severidad = 5
   - P2 si severidad = 3 o 4
   - P3 si severidad = 1 o 2
3) Clasificar tiempo (método static):
   - CORTO si minutos <= 30
   - MEDIO si 31..120
   - LARGO si > 120

### Salida final (resumen)
Al finalizar por FIN o por ALERTA CRÍTICA, imprimir:
- totalIncidenciasValidas
- conteo por tipo: red, hardware, software
- conteo por prioridad: P1, P2, P3
- conteo por tiempo: corto, medio, largo
- promedioMinutos (2 decimales)
- indicador de alertaCritica (SÍ/NO)

Nota: todo con contadores y acumuladores, sin arreglos.

## Métodos obligatorios (ExtraU2Service)
Implementa estos métodos static:
- boolean esFolioValido(String folio)
- boolean esTipoValido(int tipo)
- boolean esSeveridadValida(int sev)
- boolean esMinutoValido(int min)
- String prioridad(int sev)
- String clasificarTiempo(int min)
- boolean esAlertaCritica(int tipo, int sev, boolean visita)

## Sección teórica breve (responder en RESPUESTAS.md)
1) ¿Cuál es la diferencia práctica entre break y continue dentro de un ciclo?
2) ¿Qué hace return dentro de un método void y qué efecto tiene sobre la ejecución?
3) ¿Qué significa que un método sea static y cómo afecta la forma de invocarlo?
4) ¿Por qué conviene usar hasNextInt() antes de nextInt()? Describe el error que evita.
5) Explica la diferencia entre String.isEmpty() y String.isBlank() y cuándo usarías cada una.
6) ¿Qué es el paso por valor en Java para tipos primitivos? Da un ejemplo corto en palabras (sin código).
