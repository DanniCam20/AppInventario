# 📊 **Inventario Doña Rosa**
---

Aplicación móvil creada en **Kotlin** y **Jetpack Compose** 
para la administración básica de inventario de Pymes.

---

##  ⏺️ **Funcionalidades Principales**

---

- **Registro de productos:** Permite llevar el control de los productos
mediante un pequeño formulario donde se ``registran`` sus datos:

  - Nombre
  - Precio unitario
  - Cantidad 

- **Viualización de productos registrados**: Se puedes visualizar uno a uno los productos registrados
y ver informacion de cada uno, tambien se muestra cuando un producto está agotado.

- **Eliminación y edición:** Permite `editar` información vencida de productos
y ``eliminar`` registros innecesarios.

- **Resumen general:** ``Resume`` la información a nivel general

   - Total de productos registrados
   - Valor total del inventario
   - Productos próximos a agotarse
   - Cantidad total de unidades de todo el inventario

---

## 🛠️ **Tecnologías utilizadas**

---

- **Lenguaje:** Kotlin 
- **Interfaz de usuario:** Jetpack Compose
- **Entorno de desarrollo:** Android Studios
- **Base de datos:** Planeado usar SQLite (Aún no cuenta con persistencia de datos)

---

## 📁 **Estructura del proyecto**

---

El paquete principal es ``com.example.inventariodonarosa``:

```text

inventariodonarosa/
├── data/               # Fuente de datos en memoria (DatosIniciales.kt)
├── model/              # Entidades y modelos de datos (Producto.kt)
├── ui/                 # Interfaz de usuario construida con Jetpack Compose
│   ├── components/     # Componentes reutilizables (tarjetas, barras, alertas y diálogos)
│   ├── navigation/     # Control de rutas y flujo entre pantallas (AppNavigation.kt)
│   ├── screens/        # Pantallas principales (Inicio, Inventario, Productos y Registrar)
│   └── theme/          # Colores, tipografía y estilos visuales de la app
├── utils/              # Validadores y funciones auxiliares
└── MainActivity.kt     # Punto de entrada principal de la aplicación

```
---

### **Versión:** ``v0.1.0``
``Esta app sigue en desarrollo``

---

## 🚀**Cómo ejecutar el proyecto**

---

1. Clona el repositorio en tu ordenador

```bash
 git clone https://github.com/DanniCam20/#
```





