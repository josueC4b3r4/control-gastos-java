# Control de Gastos Personales 💰

Aplicación de consola desarrollada en **Java** para el registro y administración de gastos personales.  
El proyecto aplica **Programación Orientada a Objetos**, manejo de archivos, validaciones de datos y exportación a CSV, con un enfoque en **calidad de datos** y **lógica tipo CRUD**.

---

## 🚀 Funcionalidades

- ➕ Agregar gastos (descripción, monto y categoría)
- 📋 Ver todos los gastos registrados
- 🧮 Calcular el total gastado
- 🔍 Filtrar gastos por categoría
- ✏️ Eliminar un gasto por número
- 🗑️ Borrar todos los gastos
- 💾 Guardar y cargar gastos desde un archivo de texto
- 📤 Exportar los gastos a un archivo **CSV** compatible con Excel
- ⚠️ Detectar cambios sin guardar y confirmar antes de salir
- ✅ Validación de entradas para evitar errores del usuario

---

## 🧠 Diseño del proyecto

El sistema está dividido en dos partes principales:

### 🔹 Clase `Gasto`
Representa un gasto individual y encapsula sus datos:
- Descripción
- Monto
- Categoría

Esta clase se encarga de:
- Crear objetos `Gasto`
- Proporcionar métodos de acceso (getters)
- Convertir un gasto a texto para guardarlo en archivo
- Reconstruir un gasto desde una línea de texto
- Mostrar el gasto de forma legible en consola

### 🔹 Clase `Main`
Gestiona la lógica del sistema:
- Menú de opciones
- Flujo del programa
- Validaciones de entrada
- Manejo de archivos
- Exportación a CSV
- Control de cambios pendientes

---

## 💾 Persistencia de datos

- Los gastos se almacenan en el archivo `gastos.txt`
- Al iniciar el programa, los gastos se cargan automáticamente
- La exportación a `gastos.csv` permite analizar los datos en **Excel** o **Google Sheets**

---

## 🛠️ Tecnologías utilizadas

- Java (JDK 17+ / 21)
- Programación Orientada a Objetos (POO)
- Colecciones (`ArrayList`)
- Manejo de archivos (`java.nio.file`)
- CSV
- Consola

---

## ▶️ Cómo ejecutar el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/control-gastos-java.git
2. Abre el proyecto en IntelliJ IDEA
3. Ejecuta la clase Main.java

   📊 Ejemplo de salida CSV
   
descripcion,monto,categoria
Tacos,80,Comida
Uber,120,Transporte

🎯 Objetivo del proyecto

Este proyecto fue desarrollado como práctica personal para reforzar:

Lógica de programación
Programación orientada a objetos
Manejo y validación de datos
Persistencia de información
Preparación para bases de datos (SQL)

📌 Autor

Josue Armando Cabrera López
Estudiante de Ingeniería en Sistemas Computacionales

📄 Licencia

Este proyecto se distribuye con fines educativos.
