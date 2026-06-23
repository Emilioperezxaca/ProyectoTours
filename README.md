Proyecto: Llanquihue Tour 
Descripcion: Este proyecto consta de mejorar la información y prepararla para el usuario, realizando filtro, y extrayenbdo inmformacion desde txt y excel, robusteciendo la informacion interna de la agencia.

ProyectoTours/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── app/
│   │   │   │   └── Main.java
│   │   │   ├── data/
│   │   │   │   └── GestorDatos.java
│   │   │   ├── model/
│   │   │   │   ├── Colaboradores/
│   │   │   │   │   ├── Guias.java
│   │   │   │   │   ├── Operadores.java
│   │   │   │   │   └── Personal.java
│   │   │   │   ├── DatosClientes/
│   │   │   │   │   ├── Clientes.java
│   │   │   │   │   ├── Direccion.java
│   │   │   │   │   └── Rut.java
│   │   │   │   ├── Proveedores/
│   │   │   │   │   └── Proveedores.java
│   │   │   │   └── ToursTipo/
│   │   │   │       └── Tours.java
│   │   │   └── util/
│   │   │       └── RutInvalidoException.java
│   │   └── resources/
│   │       ├── datos.txt
│   │       └── datos.xlsx
│   └── test/
│       └── ...
├── pom.xml
└── README.md

Desde Carpeta app se debe ejecutar la clase Main del proyecto, el cual muestra los datos ademas de filtrar por tour igual o mayor a 8 horas y leer desde dos tipos de datos txt y excel.

