# README – Implementación del TDA Logbook

## Información del estudiante

* **Nombre:** Karen Fernanda Calderón García
* **Carnet:** 202406077
* **Curso:** Estructura de Datos I

---

## Descripción del proyecto

Este proyecto consiste en la implementación del **Tipo de Dato Abstracto (TDA) Logbook**, el cual representa una bitácora mensual que permite registrar y consultar valores asociados a cada día de un mes específico.

La solución fue desarrollada en **Java**, utilizando un arreglo para almacenar los registros diarios.

---

## Objetivos

* Implementar una estructura de datos para registrar información por día.
* Validar entradas como meses y días.
* Manejar correctamente años bisiestos.
* Aplicar buenas prácticas de programación.
* Verificar el funcionamiento mediante pruebas.

---

## Funcionalidades

La clase `Logbook` permite:

* Crear una bitácora para un mes y año específico.
* Registrar valores en días específicos (`putEntry`).
* Consultar valores almacenados (`getEntry`).
* Calcular automáticamente la cantidad de días del mes.
* Determinar si un año es bisiesto.
* Validar entradas incorrectas (meses o días inválidos).

---

## Tecnologías utilizadas

* Lenguaje: **Java**
* IDE: Visual Studio Code
* Librerías: Estándar de Java

---

## Plan de pruebas

Se realizaron diferentes pruebas para validar el correcto funcionamiento del sistema:

* Creación de bitácoras con distintos meses y años.
* Verificación de años bisiestos y no bisiestos.
* Registro de valores en días específicos.
* Consulta de valores almacenados.
* Actualización de datos existentes.
* Validación de errores en entradas inválidas.

Todos los casos de prueba fueron ejecutados exitosamente.

---

## Resultados

Los resultados obtenidos coinciden con los valores esperados, confirmando que:

* El cálculo de días por mes es correcto.
* La gestión de años bisiestos funciona adecuadamente.
* Los datos se almacenan y recuperan correctamente.
* El sistema maneja errores de forma apropiada.

---

## Conclusión

La implementación del TDA `Logbook` cumple con los requisitos establecidos. Se logró desarrollar una solución funcional que permite gestionar registros diarios de manera eficiente, aplicando conceptos fundamentales de estructuras de datos.

---

## Archivos del proyecto

* `Logbook.java` → Implementación del TDA
* `Main.java` → Pruebas del sistema
* `README.md` → Documentación del proyecto
