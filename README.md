# Proyecto de Facturación – Primera Entrega  
**Coderhouse · Programación con Java 3.0**

Sistema de facturación orientado a objetos, diseñado para pequeños emprendedores que necesitan autonomía, transparencia y herramientas simples pero robustas.

---

## 🧱 Arquitectura

- **Entidades JPA**: `Client`, `Product`, `Invoice`, `InvoiceDetail`  
- **Validaciones de negocio**: precios no negativos, stock coherente, documentos únicos  
- **Modelo relacional**: 100% coherente con el dominio del e-commerce real  
- **Preparado para escalar**: listo para integrar servicios, persistencia y lógica fiscal

---

## 📁 Estructura
src/
├── model/ # Clases entidad con anotaciones JPA
└── META-INF/
└── persistence.xml # Unidad de persistencia básica
create_tables.sql # Script SQL validado


---

> Este no es un ejercicio académico.  
> Es el esqueleto de una herramienta ética, descentralizable y centrada en quien la usa.

— Marta Olivares

