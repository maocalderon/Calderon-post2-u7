# calderon-post2-u7 — Módulo de Productos con Arquitectura Hexagonal

> **Post-Contenido 2 – Unidad 7 | Patrones diseño**  
> Ingeniería de Sistemas · Universidad de Santander (UDES) · 2026

## Descripción

Este proyecto implementa un **módulo de gestión de productos** siguiendo la **Arquitectura Hexagonal (Ports & Adapters)** propuesta por Alistair Cockburn.

La idea central es que el **dominio** (lógica de negocio) se mantiene completamente aislado de los detalles técnicos como Spring, JPA o HTTP. Los adaptadores traducen entre el mundo exterior y el dominio a través de **puertos** (interfaces Java puras).


## Diagrama de Capas / Puertos

| Capa | Paquete | Responsabilidad |
|---|---|---|
| **Dominio – Modelo** | `domain.model` | Entidad `Producto` + excepciones de dominio |
| **Dominio – Puertos de entrada** | `domain.port.in` | Interfaces de casos de uso (qué hace el sistema) |
| **Dominio – Puertos de salida** | `domain.port.out` | Interfaz de repositorio (qué necesita el dominio) |
| **Dominio – Servicio** | `domain.service` | `ProductoDomainService` — implementa los puertos de entrada |
| **Adaptador Web (driving)** | `adapter.in.web` | `ProductoController` — traduce HTTP → dominio |
| **Adaptador Persistencia (driven)** | `adapter.out.persistence` | `ProductoRepositoryAdapter` — traduce dominio ↔ JPA |
| **Configuración** | `config` | `BeanConfiguration` — wiring explícito de Spring |



### 2. Compilar y empaquetar

```bash
mvn clean package
```

Salida esperada: `BUILD SUCCESS`

### 3. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

O alternativamente con el JAR generado:

```bash
java -jar target/hexagonal-0.0.1-SNAPSHOT.jar
```

La aplicación inicia en **http://localhost:8080**

### 4. (Opcional) Consola H2

Acceder a **http://localhost:8080/h2-console**  
- JDBC URL: `jdbc:h2:mem:hexagonaldb`  
- Usuario: `sa` | Contraseña: *(vacía)*

---

## Endpoints disponibles

| Método | URL | Descripción | Código éxito |
|---|---|---|---|
| `GET` | `/api/productos` | Lista todos los productos | 200 OK |
| `GET` | `/api/productos/{id}` | Busca producto por ID | 200 OK |
| `POST` | `/api/productos` | Crea un nuevo producto | 201 Created |
| `PATCH` | `/api/productos/{id}/stock?cantidad=N` | Reduce el stock en N unidades | 200 OK |



###  Crear un producto
```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop Dell XPS",
    "descripcion": "Laptop de alto rendimiento",
    "precio": 2500000,
    "stock": 10
  }'
```
**Respuesta esperada (201 Created):**
```json
{
  "id": 1,
  "nombre": "Laptop Dell XPS",
  "descripcion": "Laptop de alto rendimiento",
  "precio": 2500000,
  "stock": 10
}
```

### ✅ Buscar producto por ID
```bash
curl -X GET http://localhost:8080/api/productos/1
```

### ✅ Reducir stock
```bash
curl -X PATCH "http://localhost:8080/api/productos/1/stock?cantidad=3"
```
**Respuesta esperada:**
```json
{
  "id": 1,
  "nombre": "Laptop Dell XPS",
  "descripcion": "Laptop de alto rendimiento",
  "precio": 2500000,
  "stock": 7
}
```

### ✅ Error — Stock insuficiente (400 Bad Request)
```bash
curl -X PATCH "http://localhost:8080/api/productos/1/stock?cantidad=999"
```
**Respuesta esperada (400):**
```json
{
  "error": "Stock insuficiente. Disponible: 7"
}
```

### ✅ Error — Precio inválido (400 Bad Request)
```bash
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Test","descripcion":"","precio":-10,"stock":5}'
```
**Respuesta esperada (400):**
```json
{
  "error": "El precio debe ser mayor a cero."
}
```

### ✅ Error — Producto no encontrado (404 Not Found)
```bash
curl -X GET http://localhost:8080/api/productos/999
```
**Respuesta esperada (404):**
```json


## capturas 

![alt text](image-1.png)
![alt text](image.png)
![alt text](image-2.png)
![alt text](image-3.png)
![alt text](image-4.png)

---

## Historial de commits sugerido

```
git commit -m "feat: agregar estructura base del proyecto hexagonal"
git commit -m "feat: implementar dominio puro (Producto, puertos, excepciones)"
git commit -m "feat: implementar servicio de dominio ProductoDomainService"
git commit -m "feat: implementar adaptador de persistencia JPA"
git commit -m "feat: implementar adaptador web REST ProductoController"
git commit -m "feat: agregar BeanConfiguration y GlobalExceptionHandler"
git commit -m "docs: agregar README con diagrama de arquitectura hexagonal"
```
