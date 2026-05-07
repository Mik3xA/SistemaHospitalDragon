

```markdown
# 🏥 Sistema de Gestión "Hospital Dragon"

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-00000F?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=for-the-badge&logo=apache-netbeans&logoColor=white)

Un sistema de escritorio desarrollado en Java utilizando el patrón de arquitectura **MVC (Modelo-Vista-Controlador)**. Permite gestionar expedientes de pacientes y la emisión de recetas médicas, asegurando la integridad referencial de los datos a través de una base de datos MySQL desplegada en un contenedor Docker.

## 📋 Características Principales
* **CRUD Completo de Pacientes:** Alta, búsqueda, modificación y eliminación de expedientes.
* **CRUD Completo de Recetas:** Gestión de recetas vinculadas estrictamente a un paciente existente.
* **Prevención de Errores:** Interfaz intuitiva que bloquea campos clave (como el ID del paciente en la receta) para evitar inconsistencias en la base de datos.
* **Diseño Responsivo:** Uso estructurado de `BorderLayout`, `GridLayout` y múltiples `JPanel` para una UI limpia y escalable.

---

## 🛠️ Requisitos Previos (Backend y Entorno)

Para ejecutar este proyecto de manera local, necesitas tener instalado:
1. **Java JDK** (Versión 8 o superior).
2. **Apache NetBeans IDE**.
3. **Docker Desktop** (para levantar la base de datos).
4. El driver **MySQL Connector/J** agregado a las librerías del proyecto en NetBeans.

---

## ⚙️ Configuración y Despliegue

### 1. Levantar la Base de Datos (Docker)
Asegúrate de tener un contenedor de MySQL corriendo en el puerto `3306` con las siguientes credenciales:
* **Usuario:** `root`
* **Contraseña:** `root`

### 2. Creación de Tablas y Registros Base (SQL)
Ejecuta el siguiente script en tu cliente SQL (DBeaver, MySQL Workbench, o la terminal de Docker) para crear la base de datos `hospital_dragon`, sus tablas y algunos datos de prueba:

```sql
CREATE DATABASE IF NOT EXISTS hospital_dragon;
USE hospital_dragon;

CREATE TABLE tbl_pacientes (
    id_expediente INT PRIMARY KEY AUTO_INCREMENT,
    nombre_paciente VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    peso DECIMAL(5,2),
    talla DECIMAL(5,2),
    tipo_sangre VARCHAR(5),
    alergias TEXT
);

CREATE TABLE tbl_recetas (
    folio_receta INT PRIMARY KEY AUTO_INCREMENT,
    id_expediente INT NOT NULL,
    matricula_medico VARCHAR(50) NOT NULL,
    indicaciones TEXT NOT NULL,
    fecha_emision DATE NOT NULL,
    FOREIGN KEY (id_expediente) REFERENCES tbl_pacientes(id_expediente) ON DELETE CASCADE
);

-- Insertar registros de prueba
INSERT INTO tbl_pacientes (nombre_paciente, edad, peso, talla, tipo_sangre, alergias) 
VALUES ('Roberto Silva', 50, 79.5, 1.78, 'AB+', 'Ninguna');

INSERT INTO tbl_pacientes (nombre_paciente, edad, peso, talla, tipo_sangre, alergias) 
VALUES ('Lucia Gomez', 34, 65.0, 1.60, 'O+', 'Penicilina');

INSERT INTO tbl_recetas (id_expediente, matricula_medico, indicaciones, fecha_emision)
VALUES (1, 'MED-001', 'Tomar Paracetamol 500mg cada 8 horas por 3 días.', '2026-05-07');

```

### 3. Ejecutar la Aplicación

1. Abre el proyecto en **NetBeans**.
2. Verifica que `mysql-connector-j.jar` esté en la carpeta **Libraries**.
3. Ejecuta el archivo principal: `SistemaHospital.java` (Shift + F6).

---

## 📖 Manual de Usuario

El sistema se divide en dos pestañas principales operadas por un flujo de trabajo lógico.

### Pestaña 1: Alta/Búsqueda Paciente

Esta sección maneja la tabla `tbl_pacientes`.

* **Crear un Paciente Nuevo:** 1. Deja el campo `ID Expediente` en blanco.
2. Llena los datos: Nombre (ej. *Ana Pérez*), Edad (ej. *28*), Peso (ej. *60.5*), Talla (ej. *1.65*), Tipo de sangre (ej. *A-*), Alergias.
3. Haz clic en **Guardar Nuevo**.
* **Buscar un Paciente:**
1. Escribe el ID numérico del paciente (ej. `1` o `2`) en la caja `ID Expediente`.
2. Haz clic en **Buscar**. Los datos se llenarán automáticamente y los botones de acción se habilitarán.


* **Modificar/Eliminar:**
1. Con un paciente en pantalla, altera cualquier dato (excepto las alergias, por seguridad).
2. Haz clic en **Modificar** para actualizar, o en **Eliminar** para borrar el registro por completo.


* **Ir a Recetas (El Puente):**
1. Para crear una receta, **primero debes buscar a un paciente**.
2. Una vez que sus datos estén en pantalla, haz clic en **Capturar Receta**. Esto te enviará automáticamente a la Pestaña 2, llevando de forma segura el ID del paciente.



### Pestaña 2: Emisión de Receta

Esta sección maneja la tabla `tbl_recetas`. **Regla de negocio:** No se puede guardar una receta si no hay un paciente asociado.

* **Guardar una Receta:**
1. Si usaste el botón *Capturar Receta*, verás el **Nombre del Paciente** en la parte superior (el ID real se gestiona internamente por el Controlador).
2. Ingresa la Matrícula del Médico (ej. `MED-123`).
3. Ingresa la Fecha de Emisión en formato `YYYY-MM-DD` (ej. `2026-05-07`).
4. Redacta el diagnóstico y tratamiento completo en la caja de Indicaciones.
5. Haz clic en **Guardar Receta**.


* **Buscar una Receta Histórica:**
1. Haz clic en el cuadro que dice *"Ingresar Folio de Receta..."* (el texto desaparecerá).
2. Ingresa el número de folio de la receta (ej. `1`).
3. Haz clic en **Buscar Receta**.


* **Modificar/Eliminar Receta:**
1. Con una receta cargada en pantalla, cambia las indicaciones o el médico.
2. Presiona **Modificar Receta** para guardar los cambios, o **Eliminar Receta** para borrar ese folio específico.



---

```

```
