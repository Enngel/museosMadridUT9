# 🏛️ Museos de Madrid

Aplicación web de consulta construida con Spring Boot y MongoDB que muestra los **Museos de Madrid** del Ayuntamiento de Madrid.

> **Autor:** Engel Nieves Pineda  
> **Asignatura:** Programación · UT9-RA8 · C.F.G.S DAW  
> **Fuente de datos:** [Portal de Datos Abiertos del Ayuntamiento de Madrid](https://datos.madrid.es)

---

## Descripción

Consulta la lista de museos de Madrid cargada en MongoDB. Permite buscar por nombre y ver el detalle de cada museo con mapa embebido de Google Maps.

---

## Requisitos previos

| Herramienta | Versión |
|---|---|
| Java (JDK) | 17 |
| Maven | 3.8+ |
| MongoDB | 6.0+ |
| Spring Boot | 4.0.6 |

---

## Pasos para ejecutarlo localmente

### 1. Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/museosMadridUT9.git
cd museosMadridUT9
```

### 2. Descargar y cargar los datos en MongoDB

1. Descarga el dataset en formato JSON:  
   https://datos.madrid.es → busca "Museos" → formato JSON

2. Quédate con el array dentro de `@graph` y cárgalo:
```bash
mongoimport --db AyuntamientoMadrid \
            --collection museos_madrid \
            --jsonArray \
            --file museos.json
```

### 3. Arrancar la aplicación
```bash
mvn spring-boot:run
```
Abre: [http://localhost:8080/web/museos](http://localhost:8080/web/museos)

---

## Despliegue en Railway

1. Sube el código a GitHub.
2. Railway → New Project → Deploy from GitHub repo.
3. `+ Add → Database → MongoDB`.
4. En tu servicio Java → Variables → New Variable:
   - **Name:** `SPRING_DATA_MONGODB_URI`  
   - **Value:** pegar el `MONGO_URL` del servicio MongoDB.
5. Settings → Networking → Generate Domain.

---

## Estructura

```
museosMadrid/
├── src/main/java/tema9/museosMadrid/
│   ├── MuseosMadridApplication.java
│   ├── controller/MuseoWebController.java
│   ├── model/Museo.java
│   └── repository/MuseoRepository.java
├── src/main/resources/
│   ├── templates/
│   │   ├── listado.html
│   │   ├── detalle.html
│   │   └── error.html
│   └── application.properties
├── system.properties
├── pom.xml
└── README.md
```
