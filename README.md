# Patrón de Diseño Observer – Ejemplo en Java

## Descripción del proyecto

Este proyecto implementa el **patrón de diseño Observer**, perteneciente a la categoría de **patrones de comportamiento**.

El objetivo del proyecto es demostrar cómo múltiples objetos pueden ser notificados automáticamente cuando cambia el estado de otro objeto, utilizando un ejemplo sencillo desarrollado en Java y ejecutado desde consola.

El sistema simula una **estación meteorológica (WeatherStation)** que informa cambios en el clima a diferentes dispositivos que están suscritos al sistema.

---

## ¿Qué es el patrón Observer?

El patrón **Observer** define una relación **uno a muchos entre objetos**, de manera que cuando un objeto cambia su estado, todos los objetos que dependen de él son notificados automáticamente.

Este patrón es ampliamente utilizado en:

* Sistemas de notificaciones
* Interfaces gráficas
* Sistemas basados en eventos
* Aplicaciones en tiempo real

---

## Estructura del proyecto

```
src
└── patron_comportamiento_observer
    │
    ├── Observer.java
    ├── Subject.java
    ├── WeatherStation.java
    ├── MobileDisplay.java
    ├── ComputerDisplay.java
    ├── AlertSystem.java
    └── Main.java
```

### Descripción de las clases

**Observer.java**

Define la interfaz que deben implementar todos los observadores.
Incluye el método `update()` que recibe las actualizaciones del sujeto.

**Subject.java**

Define las operaciones necesarias para gestionar los observadores:

* agregar observadores
* eliminar observadores
* notificar cambios

**WeatherStation.java**

Actúa como el **Subject** del sistema.
Cuando cambia el clima, notifica a todos los observadores registrados.

**MobileDisplay.java**

Observador que simula una pantalla de celular que muestra las actualizaciones del clima.

**ComputerDisplay.java**

Observador que representa una pantalla de computadora que recibe las notificaciones.

**AlertSystem.java**

Observador que simula un sistema de alertas que muestra advertencias del clima.

**Main.java**

Clase principal del programa donde se crea la estación meteorológica, se registran los observadores y se simulan cambios en el clima.

---

## Funcionamiento del sistema

1. Se crea una instancia de la estación meteorológica.
2. Se registran diferentes observadores en el sistema.
3. Cuando el clima cambia, la estación meteorológica notifica automáticamente a todos los observadores.
4. Cada observador muestra la actualización en la consola utilizando diferentes colores para facilitar la visualización.

---

## Ejemplo de ejecución

```
WeatherStation: El clima cambió a -> Soleado

MobileDisplay: Nueva actualización del clima -> Soleado
ComputerDisplay: Actualización recibida -> Soleado
AlertSystem: ALERTA DE CLIMA -> Soleado
```

---

## Requisitos

Para ejecutar este proyecto se necesita:

* Java JDK 17 o superior
* Visual Studio Code o cualquier IDE compatible con Java

---

## Cómo ejecutar el proyecto

1. Clonar el repositorio

```
git clone https://github.com/usuario/observer-pattern-java.git
```

2. Acceder al directorio del proyecto

```
cd observer-pattern-java
```

3. Compilar el proyecto

```
javac patron_comportamiento_observer/*.java
```

4. Ejecutar el programa

```
java patron_comportamiento_observer.Main
```

---

## Ventajas del patrón Observer

* Reduce el acoplamiento entre objetos
* Permite agregar nuevos observadores fácilmente
* Facilita la implementación de sistemas reactivos

---

## Desventajas

* Puede generar muchas notificaciones si existen demasiados observadores
* Puede ser difícil rastrear dependencias en sistemas grandes

---

## Autor

Proyecto desarrollado como actividad académica para la asignatura **Ingeniería de Software**.

Universidad Autónoma de Manizales.

---

## Referencias

Refactoring Guru – Design Patterns
https://refactoring.guru/es/design-patterns/observer

Gamma, E., Helm, R., Johnson, R., & Vlissides, J.
Design Patterns: Elements of Reusable Object-Oriented Software.

Documentación oficial de Java
https://docs.oracle.com
