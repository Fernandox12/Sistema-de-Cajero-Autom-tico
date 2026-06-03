Markdown
# Sistema de Cajero Automático (ATM Simple)

Este proyecto es una aplicación de consola en Java que simula el funcionamiento de un Cajero Automático (ATM). Fue desarrollado como parte de la **Evaluación Formativa de Programación** para la asignatura impartida por la docente Fabiola Díaz en el Colegio El Belloto.

Nombre: Fernando Flores Sánchez
Curso : 4°Medio A

## 📋 Descripción del Proyecto

El programa permite interactuar con un menú financiero básico totalmente controlado desde el método `main`. Cuenta con validaciones de seguridad para evitar giros superiores al saldo disponible y cumple con los requerimientos de la actividad.

### Características Principales:
*   **Saldo Inicial:** El cajero inicia con un fondo preconfigurado.
*   **Consulta de Saldo:** Muestra el dinero disponible en tiempo real.
*   **Depósito de Dinero:** Permite sumar fondos a la cuenta.
*   **Retiro de Dinero:** Permite extraer fondos previa validación de saldo existente.
*   **Mejoras del Sistema:** Se incorporó un sistema de seguridad mediante **Contraseña PIN** y un registro de **Historial de Movimientos**.

---

## 🛠️ Tecnologías Utilizadas

*   **Lenguaje:** Java
*   **Herramientas de lectura:** `java.util.Scanner`
*   **Estructuras de control:** `do-while`, `switch-case`, `if-else`

---

## 🚀 Instrucciones de Uso

1.  **Clonar o copiar** el código del archivo `Main.java` en tu entorno de desarrollo (IDE como VS Code, NetBeans o Eclipse).
2.  **Compilar y Ejecutar** el programa.
3.  **Iniciar Sesión:** El sistema te solicitará una clave de acceso.
    *   *PIN por defecto:* `1234`
4.  **Navegar por el Menú:** Digita el número de la acción que deseas realizar (1 al 5) y presiona *Enter*.

---

## 📝 Bitácora de Desarrollo (Respuestas de la Guía)

### Parte 1: Investigación
1.  **¿Qué necesitabas hacer?** Crear un simulador de cajero automático interactivo con operaciones de saldo y restricciones de retiro.
2.  **¿Qué buscaste?** Lectura de datos con `Scanner`, control de ciclos repetitivos y condicionales en Java.
3.  **¿Qué soluciones encontraste?** El uso de `do-while` para mantener el menú vivo y condiciones lógicas para proteger el saldo.
4.  **¿Qué entendiste?** La importancia de la persistencia de las variables durante la ejecución del programa para que los montos se actualicen correctamente.
5.  **¿Qué te costó más al inicio?** Estructurar el control de flujo para que el cajero no se cerrara inmediatamente después de cada operación.

### Parte 2: Uso de Inteligencia Artificial
*   **Uso de IA:** Se utilizó Inteligencia Artificial para consultar la estructura óptima de un menú por consola en un único método y cómo integrar las variables de control de forma limpia.
*   **Modificaciones:** Se adaptaron los textos y opciones lógicas para cumplir estrictamente con la pauta de evaluación entregada.

### Parte 3: Mejoras Implementadas
Se seleccionaron e implementaron dos mejoras requeridas por la pauta:
1.  **Agregar contraseña:** Bloqueo inicial del cajero mediante verificación de PIN.
2.  **Mostrar historial de movimientos:** El sistema recuerda e informa la última transacción exitosa realizada por el usuario.