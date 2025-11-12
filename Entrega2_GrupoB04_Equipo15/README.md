# Formas & Colores - Entrega 2

## Información del Equipo
- **Grupo:** B04
- **Equipo:** 15
- **Integrantes:**
    - Isabel Vega Vargas
    - Braham David Zapata
    - Andres Wilches

## Descripción del Proyecto
Juego de consola "Formas & Colores" desarrollado en Java. El jugador debe identificar correctamente combinaciones de figuras geométricas (círculo, cuadrado, triángulo) y colores (rojo, verde, azul) a lo largo de 5 rondas. Cada acierto suma 10 puntos.

## Requisitos del Sistema
- **Java:** JDK 21 o superior (se desarrolló con OpenJDK 21.0.6)
- **Maven:** 3.6+ (incluido en IntelliJ IDEA)
- **IDE recomendado:** IntelliJ IDEA

## Estructura del Proyecto
```
Entrega2_GrupoB04_Equipo15/
├── pom.xml
├── README.md
├── Presentacion_Equipo15.pptx
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/miempresa/formasycolores/
│   │           ├── Main.java
│   │           ├── juego/
│   │           │   └── ControladorJuego.java
│   │           └── modelo/
│   │               ├── Figura.java
│   │               ├── Color.java
│   │               ├── Opcion.java
│   │               ├── Ronda.java
│   │               ├── Jugador.java
│   │               └── Juego.java
│   └── test/
│       └── java/
│           └── com/miempresa/formasycolores/
│               └── modelo/
│                   ├── FiguraTest.java
│                   ├── ColorTest.java
│                   ├── OpcionTest.java
│                   ├── RondaTest.java
│                   ├── JugadorTest.java
│                   └── JuegoTest.java
└── docs/
    └── (documentación Javadoc generada)
```

## Instrucciones de Instalación y Compilación

### Opción 1: Con IntelliJ IDEA (Recomendado)
1. Abrir IntelliJ IDEA
2. Seleccionar **File → Open**
3. Navegar hasta la carpeta del proyecto y seleccionarla
4. IntelliJ detectará automáticamente que es un proyecto Maven y descargará las dependencias

### Opción 2: Con Maven desde línea de comandos
```bash
# Compilar el proyecto
mvn clean compile

# Compilar incluyendo tests
mvn clean install
```

## Instrucciones de Ejecución

### Desde IntelliJ IDEA
1. Abrir el archivo `src/main/java/com/miempresa/formasycolores/Main.java`
2. Hacer clic derecho sobre el archivo
3. Seleccionar **Run 'Main.main()'**
4. El juego se ejecutará en la consola de IntelliJ

### Desde línea de comandos con Maven
```bash
mvn exec:java -Dexec.mainClass="com.miempresa.formasycolores.Main"
```

### Desde línea de comandos con Java (después de compilar)
```bash
java -cp target/classes com.miempresa.formasycolores.Main
```

## Ejecución de Pruebas Unitarias

El proyecto incluye 54+ pruebas unitarias usando JUnit 5.

### Desde IntelliJ IDEA
1. Hacer clic derecho sobre la carpeta `src/test/java/com/miempresa/formasycolores/modelo`
2. Seleccionar **Run 'Tests in 'modelo''**
3. Ver los resultados en la ventana de tests

### Desde línea de comandos con Maven
```bash
mvn test
```

Los resultados se mostrarán en la consola y también se generará un reporte en `target/surefire-reports/`.

### Tests Implementados
- **FiguraTest:** 5 tests (valores, nombres, toString)
- **ColorTest:** 5 tests (valores, nombres, toString)
- **OpcionTest:** 10 tests (constructor, equals, hashCode, toString)
- **RondaTest:** 9 tests (verificación de respuestas, intentos, estado)
- **JugadorTest:** 11 tests (puntaje, nombre, acumulación)
- **JuegoTest:** 14+ tests (lógica del juego, rondas, reinicio)

## Generación de Documentación Javadoc

### Desde IntelliJ IDEA
1. Ir al menú **Tools → Generate JavaDoc...**
2. En **Output directory** seleccionar o crear la carpeta `docs`
3. Hacer clic en **OK**
4. La documentación se generará en `docs/index.html`

### Desde línea de comandos con Maven
```bash
mvn javadoc:javadoc
```

La documentación se generará en `target/site/apidocs/index.html`

### Visualizar la documentación
Abrir el archivo `docs/index.html` (o `target/site/apidocs/index.html`) en un navegador web.

## Funcionalidades del Juego

### Características principales:
- **5 rondas de juego** con dificultad constante
- **9 opciones por ronda** (3 figuras × 3 colores)
- **Sistema de puntuación:** 10 puntos por acierto
- **Reintentos ilimitados:** Los errores no quitan puntos
- **Mensajes motivadores** de refuerzo positivo
- **Opción de jugar de nuevo** al finalizar

### Reglas del juego:
1. En cada ronda se muestra una instrucción (ej: "Selecciona el TRIÁNGULO VERDE")
2. El jugador elige una opción del menú numerado (1-9)
3. Si acierta: suma 10 puntos y avanza a la siguiente ronda
4. Si falla: puede reintentar sin penalización
5. Al completar las 5 rondas se muestra el puntaje final

## Dependencias
```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.1</version>
    <scope>test</scope>
</dependency>
```

## Convención de Nomenclatura
- **Archivo ZIP:** `Entrega2_GrupoB04_Equipo15.zip`
- **Presentación:** `Presentacion_Equipo15.pptx`

## Notas Adicionales
- El código está documentado en español con Javadoc
- Se utilizan enums para Figura y Color (inmutables y seguros)
- Separación clara entre modelo (clases de dominio) y juego (lógica de control)
- Todas las clases del modelo están completamente probadas
- El juego es completamente funcional en consola

## Contacto
Para consultas sobre este proyecto, contactar a los integrantes del Equipo 15, Grupo B04.