# FIDNESS

## Información general

- Universidad Fidélitas
- Curso: Programación Cliente Servidor Concurrente
- Estudiante: Jose Antonio Segura Robles
- Proyecto: Entrega final

## Descripción

FIDNESS es una aplicación desarrollada en Java que permite consultar ejercicios físicos y crear, consultar, modificar y exportar rutinas personalizadas de entrenamiento.

El sistema implementa una arquitectura cliente-servidor concurrente y utiliza una base de datos MySQL para almacenar la información.

## Funcionalidades

- Inicio de sesión mediante usuario y contraseña.
- Consulta de ejercicios por categoría.
- Visualización de descripciones e instrucciones.
- Creación de rutinas personalizadas.
- Consulta de rutinas almacenadas.
- Modificación de rutinas mediante la incorporación y eliminación de ejercicios.
- Exportación de rutinas a un archivo de texto.
- Atención de múltiples clientes mediante hilos.
- Almacenamiento de información en MySQL.

## Tecnologías utilizadas

- Java.
- Apache NetBeans.
- Java Swing.
- Programación orientada a objetos.
- Sockets TCP.
- Multihilos.
- JDBC.
- MySQL.

## Requisitos de ejecución

- JDK 26.
- Apache NetBeans.
- MySQL Server 8.4.
- MySQL Connector/J 26.10.0, incluido en la carpeta lib.

## Configuración de la base de datos

1. Iniciar el servicio de MySQL.
2. Acceder a MySQL con el usuario root.
3. Ejecutar el archivo fidness.sql en una instalación donde no exista previamente la base de datos fidness.
4. Configurar la variable de entorno FIDNESS_DB_PASSWORD con la contraseña del usuario root de MySQL.
5. Reiniciar NetBeans después de configurar la variable de entorno.

La base de datos contiene las siguientes tablas:

- usuarios
- ejercicios
- rutinas
- detalle_rutina

## Ejecución del sistema

1. Abrir el proyecto en NetBeans.
2. Localizar el paquete fidness.servidor.
3. Ejecutar la clase Servidor.java mediante Shift + F6.
4. Verificar el mensaje "Servidor FIDNESS iniciado".
5. Localizar la clase FrmLogin.java.
6. Ejecutar FrmLogin.java mediante Shift + F6.
7. Ingresar las credenciales de prueba.

## Credenciales de prueba

- Usuario: jose123
- Contraseña: 1234

Estas credenciales son exclusivamente para la demostración académica local.

## Configuración de red

- Dirección del servidor: localhost.
- Puerto TCP: 5000.
- Puerto MySQL: 3306.

## Pruebas realizadas

Se realizaron pruebas de inicio de sesión, consulta de ejercicios, creación de rutinas, modificación de rutinas, exportación de archivos, persistencia de datos y atención de múltiples clientes.

Las pruebas funcionales fueron satisfactorias. También se verificó el inicio de sesión desde la copia preparada para la entrega final.

## Consideraciones

El sistema fue desarrollado con fines académicos y está destinado a su ejecución en un entorno local.

Durante las pruebas se presentó un inconveniente en la fase de limpieza de Clean and Build del proyecto original, sin impedir la ejecución mediante Shift + F6.

La creación de la base de datos mediante el archivo SQL fue comprobada. Quedó pendiente verificar la correcta interpretación de algunos caracteres especiales durante la importación.

## Autor

Jose Antonio Segura Robles

Universidad Fidélitas - 2026
