# **Interfaces e integración con colecciones genéricas - Desarrollo Orientado a Objetos I**

### **Autora del proyecto**

- Nombre completo: Evelin Castro
- Carrera: Analista Programador Computacional
- Sede: Online

### **Descripción general del sistema**

Este proyecto es un sistema orientado a objetos desarrollado en Java con IntelliJ IDEA, tiene por objetivo registrar las
distintas entidades de la empresa Samontt a traves de una interfaz grafica con JFrame simple, usando polimorfismo, 
herencia, y el operador instanceof. 

### **Estructura general del proyecto**

src

|--cl.duoc.salmonttapp

|----- data (Clase "GestorEntidades" gestiona las colecciones de entidad)

|----- model (Claes "CentroCultivo" "Empleado" "Entidad" "EquipoTransporte" "PlantaProceso" y "Provedor"  que heredan
de "Entidad" quien tiene implementa la interfaz "Registrable"

|----- ui (Clases "Main" que inicializa la app y "Ventana Principal" que muestra y controla la informaición en una
interfaz grafica)

|---- README.md

### **Instrucciones para clonar y ejecutar el proyecto**

1.  el repositorio desde GitHub: 

git clone https://github.com/EveC16/Salmontt.git

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo Main.java desde el paquete "ui"

4. Ingresa los datos que solicita la interfaz gráfica.

**Repositorio GitHub**: https://github.com/EveC16/Salmontt.git **Fecha de entrega**: 15/12/2025

**Referencias**: Plantilla README.md – Repositorio oficial de la asignatura

"Por la presente declaro que todo el trabajo presentado en esta actividad es de elaboración propia. Todas las fuentes 
utilizadas están citadas y referenciadas adecuadamente. Comprendo el valor y las consecuencias de la deshonestidad 
académica y me comprometo a defender los principios de integridad en todos mis esfuerzos académicos".