---
name: create-dto
description: 'Crear un DTO inicial en Java a partir de un objeto del modelo de dominio. Usar cuando: se necesite un nuevo DTO para un endpoint REST, se quiera desacoplar la presentación del dominio, o se agregue una clase al modelo y haya que exponerla. Expone todos los atributos públicos (con getter) del objeto de dominio.'
argument-hint: 'Clase del dominio a convertir (ej: Cliente, Producto, Factura)'
---

# Crear DTO desde Objeto de Dominio

## Convenciones del Proyecto

| Elemento | Valor |
|----------|-------|
| Package DTOs | `ort.da.sistemafacturas.dto` |
| Ubicación | `src/main/java/ort/da/sistemafacturas/dto/` |
| Nombre de archivo | `<NombreClase>Dto.java` |
| Anotación Lombok | `@Getter` (genera getters) |

## Procedimiento

### 1. Leer la Clase de Dominio

Abrir la clase en `src/main/java/ort/da/sistemafacturas/modelo/`. Listar todos los campos que tengan getter o `@Getter` (o `@Data` sobre la clase, que implica getter en todos los campos).

### 2. Mapear los Atributos

Para cada campo con getter, definir el campo correspondiente en el DTO:

| Tipo del campo en dominio | Qué exponer en el DTO |
|---------------------------|-----------------------|
| `String`, `int`, `double`, `boolean` | Mismo tipo, directamente |
| Objeto de otra entidad (ej: `Proveedor`) | Un atributo representativo como `String`, generalmente `toString()` |
| Colección (`List<X>`) | Decidir según el contexto; puede ser `List<XDto>` o un recuento `int` |

**Ejemplo de mapeo para `Producto`:**
```
nombre   (String)    → nombre     (String)  via getNombre()
precio   (int)       → precio     (int)     via getPrecio()
stock    (int)       → unidades   (int)     via getStock()   ← nombre del DTO puede diferir
proveedor (Proveedor)→ proveedor  (String)  via getProveedor().toString()
```

### 3. Crear el Archivo

```java
package ort.da.sistemafacturas.dto;

import lombok.Getter;
import ort.da.sistemafacturas.modelo.<NombreClase>;

public class <NombreClase>Dto {

    @Getter
    private <Tipo> <campo>;
    // ... un campo por atributo público del dominio

    public <NombreClase>Dto(<NombreClase> entidad) {
        this.<campo> = entidad.get<Campo>();
        // ... mapear todos los campos
    }
}
```

### 4. Agregar `fromList` (si el DTO se usa en colecciones)

Si hay un endpoint que retorna una lista, agregar dentro de la clase:

```java
import java.util.List;

public static List<<NombreClase>Dto> fromList(List<<NombreClase>> entidades) {
    return entidades.stream()
            .map(<NombreClase>Dto::new)
            .toList();
}
```

### 5. Verificar

- [ ] El DTO está en el package `ort.da.sistemafacturas.dto`
- [ ] Todos los campos con `@Getter` en el dominio están representados
- [ ] No se expone ninguna entidad interna directamente (solo tipos primitivos o String)
