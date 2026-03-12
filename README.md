# Sistema de Gestion Logistica

Este proyecto consiste en una aplicacion de consola desarrollada en Java SE para la gestion de envios. El sistema permite realizar operaciones de carga, visualizacion y eliminacion de registros con persistencia en una base de datos relacional MySQL.

## Arquitectura del Proyecto

La aplicacion fue construida siguiendo patrones de diseño que promueven el desacoplamiento y la facilidad de mantenimiento:

- Capa de Entidad (PedidoEnvio): Clase que representa el objeto de negocio.
- Capa de Acceso a Datos (DAO): Implementacion del patron Data Access Object para separar la logica de persistencia.
- Capa de Servicio (EnvioService): Orquestador entre la interfaz de usuario y el repositorio de datos.
- Abstracciones: Uso de interfaces (CalculadorCosto y EnvioRepository) para permitir la escalabilidad del sistema.

## Tecnologias Utilizadas

- Lenguaje: Java SE 17 o superior.
- Base de Datos: MySQL 8.0.
- Conectividad: JDBC mediante el controlador oficial de MySQL.
- Gestion de Versiones: Git.

## Instrucciones de Configuracion

### 1. Requisitos de Base de Datos
Es necesario contar con una instancia de MySQL y ejecutar el siguiente script para inicializar la estructura:

CREATE DATABASE logistica_db;
USE logistica_db;

CREATE TABLE envios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    descripcion VARCHAR(255),
    peso DOUBLE,
    distancia DOUBLE,
    costo_final DOUBLE
);

### 2. Seguridad y Variables de Entorno
Por motivos de seguridad, las credenciales de acceso no se encuentran hardcodeadas en el codigo fuente. El sistema requiere la configuracion de las siguientes variables de entorno en el sistema operativo:

- DB_URL: URL de conexion (ejemplo: jdbc:mysql://localhost:3306/logistica_db).
- DB_USER: Nombre de usuario de la base de datos.
- DB_PASS: Contrasena de acceso a la base de datos.

Importante: Una vez configuradas las variables, es necesario reiniciar el entorno de desarrollo para que los cambios sean detectados por la maquina virtual de Java.

### 3. Ejecucion
El punto de entrada de la aplicacion es la clase Main.java. Al iniciar, el sistema desplegara un menu interactivo para gestionar las operaciones de logistica disponibles.