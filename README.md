# LlanquihueTourApp

## 📌 Descripción del sistema
Este sistema simula la gestión de entidades relacionadas con una empresa de turismo en la región de Llanquihue.  
El proyecto aplica **herencia, polimorfismo e interfaces** para unificar el comportamiento de distintas clases, y ofrece una **interfaz gráfica básica** que permite a usuarios no técnicos ingresar y visualizar registros.

---

##  Clases e interfaces utilizadas
- **Interfaz `Registrable`**  
  Define el contrato común `mostrarResumen()` que todas las entidades deben implementar.

- **Clase base `Persona`**  
  Contiene atributos compartidos como `nombre`, `apellido`, `rut` y `edad`.

- **Subclases de `Persona`**
    - `Guias` → Representa guías turísticos.
    - `Operadores` → Representa operadores de servicios.
    - `Personal` → Representa personal de apoyo.
    - `Clientes` → Representa clientes con datos de contacto y dirección.
    - `Proveedores` → Representa proveedores con su giro comercial.

- **Clase `Vehiculos`**  
  Representa vehículos disponibles para los tours.

- **Clase `Direccion`**  
  Contiene información de calle, ciudad y región de los clientes.

- **Clase `GestorEntidades`**  
  Utiliza una colección genérica `ArrayList<Registrable>` para almacenar y recorrer objetos de distintas clases.  
  Permite diferenciarlos mediante `instanceof` y mostrar resúmenes con `mostrarResumen()`.

- **Clase `Main` (GUI)**  
  Implementa una interfaz gráfica simple con `JOptionPane` para ingresar datos y mostrar registros.

---

## ▶️ Instrucciones de ejecución
1. Ir a la direccion https://github.com/Emilioperezxaca/ProyectoTours.git
2.Ir a carpeta ui luego MAIN y ejecutar.