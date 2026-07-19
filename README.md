# ProyectoTours

Sistema de gestión de entidades turísticas en Java.

## 🚀 Funcionalidades
- Ingreso manual de **Personal** y **Proveedores** mediante ventanas emergentes (`JOptionPane`).
- Lectura automática de **Clientes** desde archivo `clientes.txt`.
- Validación de RUT chileno.
- Resúmenes en pantalla de datos ingresados y cargados.

## 🗂️ Organización del código
- `ui` → clase `Main` (punto de entrada).
- `data` → clase `GestorEntidades`.
- `model` → clases de dominio (`Cliente`, `Personal`, `Proveedores`, `Rut`, `Direccion`).
- `util` → clase `LectorClientes`.

## ▶️ Ejecución
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/Emilioperezxaca/ProyectoTours.git
