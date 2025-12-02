# Sistema de Gestión de Aeropuerto

Sistema de gestión de aerolínea desarrollado en Java que permite gestionar vuelos, reservas, pasajeros, check-in y servicios adicionales a través de una interfaz de línea de comandos (CLI).

## 📋 Tabla de Contenidos

- [Descripción](#descripción)
- [Características](#características)
- [Arquitectura](#arquitectura)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Requisitos](#requisitos)
- [Instalación](#instalación)
- [Uso](#uso)
- [Modelos de Dominio](#modelos-de-dominio)
- [Casos de Uso](#casos-de-uso)

## 📖 Descripción

Este proyecto implementa un sistema completo de gestión de aerolínea que permite a los pasajeros:

- Registrarse en el sistema
- Buscar y reservar vuelos
- Realizar check-in
- Gestionar reservas (consultar, cancelar, reasignar asientos)
- Agregar servicios adicionales
- Gestionar programa de millas

## ✨ Características

- **Gestión de Pasajeros**: Registro, autenticación y gestión de perfiles
- **Gestión de Vuelos**: Búsqueda de vuelos por origen, destino y fecha
- **Sistema de Reservas**: Compra de boletos con selección de asientos
- **Check-In**: Proceso de check-in con confirmación de asientos
- **Servicios Adicionales**: Equipaje extra, comidas especiales, asientos premium
- **Programa de Millas**: Acumulación y canje de millas
- **Persistencia en CSV**: Almacenamiento de datos en archivos CSV
- **Interfaz CLI**: Interfaz de línea de comandos intuitiva

## 🏗️ Arquitectura

El proyecto sigue una **Arquitectura Hexagonal (Ports & Adapters)** con separación clara de responsabilidades:

### Capas de la Arquitectura

```
┌─────────────────────────────────────────┐
│         Application Layer               │
│  (CLI, Actions, UI, Configuration)      │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│          Domain Layer                   │
│  (Models, Services, Use Cases, Ports)   │
└─────────────────┬───────────────────────┘
                  │
┌─────────────────▼───────────────────────┐
│      Infrastructure Layer               │
│  (CSV Repositories, DI, Bootstrap)      │
└─────────────────────────────────────────┘
```

### Principios Aplicados

- **Separación de Responsabilidades**: Cada capa tiene responsabilidades bien definidas
- **Inversión de Dependencias**: El dominio no depende de la infraestructura
- **Inyección de Dependencias**: Gestión centralizada de dependencias
- **Puertos y Adaptadores**: Interfaces para entrada (inbound) y salida (outbound)

## 📁 Estructura del Proyecto

```
Aeropuerto/
│
├── data/                                    # Archivos CSV de persistencia
│   ├── asientos.csv                        # Datos de asientos de vuelos
│   ├── pasajeros.csv                       # Datos de pasajeros registrados
│   ├── reservas.csv                        # Datos de reservas
│   ├── servicios.csv                       # Servicios adicionales contratados
│   └── vuelos.csv                          # Datos de vuelos disponibles
│
├── src/
│   │
│   ├── application/                         # Capa de Aplicación
│   │   ├── AirlineManagementCLI.java       # Controlador principal de la aplicación CLI
│   │   │
│   │   ├── action/                          # Acciones del sistema (Commands)
│   │   │   ├── AgregarServiciosAction.java      # Agregar servicios adicionales a reserva
│   │   │   ├── BuscarVuelosAction.java          # Búsqueda de vuelos disponibles
│   │   │   ├── CancelarReservaAction.java       # Cancelación de reservas
│   │   │   ├── CanjearMillasAction.java         # Canje de millas acumuladas
│   │   │   ├── ComprarBoletoAction.java         # Compra de boletos de vuelo
│   │   │   ├── IniciarSesionAction.java         # Autenticación de usuarios
│   │   │   ├── RealizarCheckInAction.java       # Proceso de check-in
│   │   │   ├── ReasignarAsientoAction.java      # Reasignación de asientos
│   │   │   ├── RegistrarPasajeroAction.java     # Registro de nuevos pasajeros
│   │   │   ├── VerMisReservasAction.java        # Consulta de reservas del usuario
│   │   │   └── VerPerfilAction.java             # Visualización de perfil del pasajero
│   │   │
│   │   ├── config/                          # Configuración de la aplicación
│   │   │   ├── MenuConfiguration.java           # Configuración del menú y opciones
│   │   │   └── MenuOption.java                  # Definición de opciones de menú
│   │   │
│   │   └── ui/                              # Interfaz de usuario
│   │       └── MainMenu.java                    # Menú principal de la aplicación
│   │
│   ├── domain/                              # Capa de Dominio (Lógica de Negocio)
│   │   │
│   │   ├── contracts/                       # Contratos e interfaces comunes
│   │   │   ├── Action.java                      # Interfaz para acciones del sistema
│   │   │   ├── AuthenticatedAction.java         # Interfaz para acciones autenticadas
│   │   │   └── MainMenuInterface.java           # Interfaz para el menú principal
│   │   │
│   │   ├── model/                           # Modelos de dominio (Entidades)
│   │   │   ├── Asiento.java                     # Entidad Asiento
│   │   │   ├── Pasajero.java                    # Entidad Pasajero
│   │   │   ├── Reserva.java                     # Entidad Reserva
│   │   │   ├── ServicioAdicional.java           # Entidad Servicio Adicional
│   │   │   └── Vuelo.java                       # Entidad Vuelo
│   │   │
│   │   ├── ports/                           # Puertos (Interfaces del Dominio)
│   │   │   │
│   │   │   ├── inbound/                     # Puertos de entrada (Casos de Uso)
│   │   │   │   ├── CheckInUseCase.java          # Caso de uso: Check-in
│   │   │   │   ├── GestionReservasUseCase.java  # Caso de uso: Gestión de reservas
│   │   │   │   ├── ProgramaMillasUseCase.java   # Caso de uso: Programa de millas
│   │   │   │   └── ServiciosAdicionalesUseCase.java  # Caso de uso: Servicios adicionales
│   │   │   │
│   │   │   └── outbound/                    # Puertos de salida (Repositorios)
│   │   │       ├── AsientoRepository.java       # Interfaz repositorio de asientos
│   │   │       ├── PasajeroRepository.java      # Interfaz repositorio de pasajeros
│   │   │       ├── ReservaRepository.java       # Interfaz repositorio de reservas
│   │   │       ├── ServicioAdicionalRepository.java  # Interfaz repositorio de servicios
│   │   │       └── VueloRepository.java         # Interfaz repositorio de vuelos
│   │   │
│   │   ├── services/                        # Servicios de Dominio (Implementaciones)
│   │   │   ├── CheckInService.java              # Servicio: Lógica de check-in
│   │   │   ├── GestionReservasService.java      # Servicio: Lógica de reservas
│   │   │   ├── ProgramaMillasService.java       # Servicio: Lógica de millas
│   │   │   └── ServiciosAdicionalesService.java # Servicio: Lógica de servicios adicionales
│   │   │
│   │   └── utils/                           # Utilidades del dominio
│   │       └── enums/                       # Enumeraciones
│   │           ├── ClaseAsiento.java            # ECONOMICA, EJECUTIVA, PRIMERA_CLASE
│   │           ├── EstadoAsiento.java           # DISPONIBLE, OCUPADO, BLOQUEADO
│   │           ├── EstadoReserva.java           # PENDIENTE, CONFIRMADA, CANCELADA, etc.
│   │           ├── EstadoVuelo.java             # PROGRAMADO, EN_VUELO, COMPLETADO, etc.
│   │           ├── TipoPasajero.java            # REGULAR, FRECUENTE, VIP
│   │           └── TipoServicio.java            # EQUIPAJE_EXTRA, COMIDA_ESPECIAL, etc.
│   │
│   └── infrastructure/                      # Capa de Infraestructura
│       │
│       ├── bootstrap/                       # Inicialización de la aplicación
│       │   └── App.java                         # Punto de entrada principal
│       │
│       ├── config/                          # Configuración de infraestructura
│       │   ├── DataInitializer.java             # Inicialización de datos de prueba
│       │   └── DependencyInjection.java         # Contenedor de inyección de dependencias
│       │
│       └── csv/                             # Adaptadores de persistencia (CSV)
│           ├── AsientoCsvRepository.java        # Implementación CSV: Asientos
│           ├── CsvRepository.java               # Clase base para repositorios CSV
│           ├── PasajeroCsvRepository.java       # Implementación CSV: Pasajeros
│           ├── ReservaCsvRepository.java        # Implementación CSV: Reservas
│           ├── ServicioAdicionalCsvRepository.java  # Implementación CSV: Servicios
│           └── VueloCsvRepository.java          # Implementación CSV: Vuelos
│
└── Aeropuerto.iml                          # Archivo de configuración de IntelliJ IDEA
```

### Descripción de Capas

#### 📱 Application Layer (Capa de Aplicación)

Contiene la lógica de presentación y coordinación de la aplicación:

- **CLI Controller**: Gestiona el flujo principal de la aplicación
- **Actions**: Comandos que ejecutan operaciones específicas
- **UI**: Componentes de interfaz de usuario (menús, mensajes)
- **Config**: Configuración de la aplicación y menús

#### 🎯 Domain Layer (Capa de Dominio)

Núcleo del sistema con la lógica de negocio:

- **Models**: Entidades del dominio (Vuelo, Pasajero, Reserva, etc.)
- **Services**: Implementación de la lógica de negocio
- **Ports**: Interfaces que definen contratos
  - **Inbound**: Casos de uso (lo que el sistema ofrece)
  - **Outbound**: Repositorios (lo que el sistema necesita)
- **Utils**: Enumeraciones y utilidades del dominio

#### 🔧 Infrastructure Layer (Capa de Infraestructura)

Implementaciones técnicas y detalles de framework:

- **Bootstrap**: Inicialización de la aplicación
- **Config**: Inyección de dependencias y datos iniciales
- **CSV**: Implementaciones de repositorios con archivos CSV

## 💻 Requisitos

- **Java**: JDK 11 o superior
- **Sistema Operativo**: Windows, macOS o Linux
- **IDE** (recomendado): IntelliJ IDEA, Eclipse o NetBeans

## 🚀 Instalación

1. **Clonar o descargar el proyecto**

   ```bash
   git clone <url-del-repositorio>
   cd Aeropuerto
   ```

2. **Compilar el proyecto**

   ```bash
   javac -d out -sourcepath src src/infrastructure/bootstrap/App.java
   ```

3. **Ejecutar la aplicación**
   ```bash
   java -cp out infrastructure.bootstrap.App
   ```

## 📖 Uso

### Menú Principal

Al iniciar la aplicación, se presenta el menú principal:

```
╔═══════════════════════════════════════════╗
║    SISTEMA DE GESTIÓN DE AEROLÍNEA       ║
╚═══════════════════════════════════════════╝

1. Registrar Pasajero
2. Iniciar Sesión
3. Buscar Vuelos
4. Salir

Seleccione una opción:
```

### Menú de Usuario (Después de Iniciar Sesión)

```
╔═══════════════════════════════════════════╗
║         MENÚ DE USUARIO                  ║
╚═══════════════════════════════════════════╝

1. Ver Mi Perfil
2. Buscar Vuelos
3. Comprar Boleto
4. Ver Mis Reservas
5. Realizar Check-In
6. Reasignar Asiento
7. Agregar Servicios Adicionales
8. Canjear Millas
9. Cancelar Reserva
0. Cerrar Sesión

Seleccione una opción:
```

### Flujo Típico de Uso

1. **Registrar un nuevo pasajero**

   - Ingresar datos personales (nombre, apellido, documento, email, teléfono)

2. **Iniciar sesión**

   - Usar el documento registrado

3. **Buscar vuelos**

   - Especificar origen, destino y fecha

4. **Comprar boleto**

   - Seleccionar vuelo
   - Elegir clase de asiento
   - Seleccionar asiento específico

5. **Realizar check-in**

   - Confirmar asiento antes del vuelo

6. **Gestionar servicios**
   - Agregar equipaje extra
   - Solicitar comidas especiales
   - Seleccionar asientos premium

## 🎯 Modelos de Dominio

### Vuelo

Representa un vuelo de la aerolínea con información de ruta, fechas y capacidad.

**Atributos:**

- `id`: Identificador único
- `numeroVuelo`: Código del vuelo (ej: "AA123")
- `origen`: Ciudad de origen
- `destino`: Ciudad de destino
- `fechaSalida`: Fecha y hora de salida
- `fechaLlegada`: Fecha y hora de llegada
- `capacidadTotal`: Número total de asientos
- `precioBase`: Precio base del boleto
- `estado`: Estado del vuelo (PROGRAMADO, EN_VUELO, COMPLETADO, CANCELADO)
- `asientos`: Lista de asientos del vuelo

### Pasajero

Representa un usuario del sistema que puede realizar reservas.

**Atributos:**

- `id`: Identificador único
- `nombre`: Nombre del pasajero
- `apellido`: Apellido del pasajero
- `documento`: Documento de identidad (usado para login)
- `email`: Correo electrónico
- `telefono`: Número de teléfono
- `millasAcumuladas`: Millas del programa de fidelización
- `tipo`: Tipo de pasajero (REGULAR, FRECUENTE, VIP)

### Reserva

Representa una reserva de vuelo realizada por un pasajero.

**Atributos:**

- `id`: Identificador único
- `pasajeroId`: ID del pasajero
- `vueloId`: ID del vuelo
- `asientoId`: ID del asiento asignado
- `fechaReserva`: Fecha de creación de la reserva
- `precioTotal`: Precio total pagado
- `estado`: Estado de la reserva (PENDIENTE, CONFIRMADA, CHECK_IN_REALIZADO, CANCELADA)

### Asiento

Representa un asiento en un vuelo específico.

**Atributos:**

- `id`: Identificador único
- `vueloId`: ID del vuelo al que pertenece
- `numero`: Número del asiento (ej: "12A")
- `clase`: Clase del asiento (ECONOMICA, EJECUTIVA, PRIMERA_CLASE)
- `estado`: Estado del asiento (DISPONIBLE, OCUPADO, BLOQUEADO)
- `precioAdicional`: Precio adicional sobre el precio base

### ServicioAdicional

Representa un servicio adicional contratado para una reserva.

**Atributos:**

- `id`: Identificador único
- `reservaId`: ID de la reserva asociada
- `tipoServicio`: Tipo de servicio (EQUIPAJE_EXTRA, COMIDA_ESPECIAL, ASIENTO_PREMIUM, WIFI, SEGURO_VIAJE)
- `descripcion`: Descripción del servicio
- `precio`: Precio del servicio

## 🔄 Casos de Uso

### GestionReservasUseCase

Gestiona el ciclo de vida completo de las reservas.

**Operaciones:**

- `buscarVuelos(origen, destino, fecha)`: Buscar vuelos disponibles
- `comprarBoleto(pasajeroId, vueloId, asientoId)`: Crear nueva reserva
- `obtenerReservasPorPasajero(pasajeroId)`: Consultar reservas del pasajero
- `cancelarReserva(reservaId)`: Cancelar una reserva existente
- `reasignarAsiento(reservaId, nuevoAsientoId)`: Cambiar asiento de una reserva

### CheckInUseCase

Gestiona el proceso de check-in de los pasajeros.

**Operaciones:**

- `realizarCheckIn(reservaId)`: Realizar check-in para una reserva
- `verificarElegibilidadCheckIn(reservaId)`: Verificar si se puede hacer check-in

### ProgramaMillasUseCase

Gestiona el programa de millas de la aerolínea.

**Operaciones:**

- `acumularMillas(pasajeroId, millas)`: Agregar millas al pasajero
- `canjearMillas(pasajeroId, millasACanjear)`: Canjear millas por descuentos
- `consultarMillas(pasajeroId)`: Consultar saldo de millas

### ServiciosAdicionalesUseCase

Gestiona los servicios adicionales de las reservas.

**Operaciones:**

- `agregarServicio(reservaId, tipoServicio)`: Agregar servicio a una reserva
- `obtenerServiciosPorReserva(reservaId)`: Listar servicios de una reserva
- `obtenerServiciosDisponibles()`: Obtener catálogo de servicios

## 📊 Persistencia de Datos

El sistema utiliza archivos CSV para la persistencia de datos:

- **asientos.csv**: Almacena los asientos de todos los vuelos
- **pasajeros.csv**: Almacena la información de los pasajeros registrados
- **reservas.csv**: Almacena todas las reservas realizadas
- **servicios.csv**: Almacena los servicios adicionales contratados
- **vuelos.csv**: Almacena la información de todos los vuelos

Los archivos se actualizan automáticamente con cada operación CRUD.

## 👥 Autores

Sistema de Gestión de Vuelos - UTP

## 📄 Licencia

Este proyecto es de uso académico para la Universidad Tecnológica de Panamá (UTP).

---
**Desarrollado por**: Jesus Llica Garcia
**Versión**: 1.0  
**Última actualización**: Diciembre 2025
