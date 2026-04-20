# Patrón Factory - Sistema de Notificaciones

Sistema de envío de notificaciones multiplataforma usando el patrón de diseño Factory para crear diferentes tipos de notificaciones.

## 📋 Descripción

Una aplicación web necesita enviar notificaciones a usuarios a través de múltiples canales: Email, SMS y WhatsApp. Este sistema utiliza el **patrón Factory** para centralizar la creación de objetos de notificación según el tipo solicitado.

## 📧 Tipos de Notificaciones

### 1. **Email Notification**
Envío de correos electrónicos vía SMTP
- Protocolo: SMTP
- Formato: HTML/Text
- Ventaja: Mensajes largos y detallados

### 2. **SMS Notification**
Mensajes de texto cortos
- Gateway: Twilio
- Límite: 160 caracteres
- Ventaja: Entrega inmediata

### 3. **WhatsApp Notification**
Mensajes vía WhatsApp Business API
- API: WhatsApp Business
- Confirmación de lectura
- Ventaja: Alta tasa de apertura

## 🎯 Patrón Factory Aplicado

### Componentes
Notification (Interface)
├── EmailNotification
├── SMSNotification
└── WhatsAppNotification
NotificationFactory
└── createNotification(type)

### Estructura del Proyecto
src/
├── notification/
│   └── Notification.java         # Interface base
├── notifications/
│   ├── EmailNotification.java    # Notificación por email
│   ├── SMSNotification.java      # Notificación por SMS
│   └── WhatsAppNotification.java # Notificación por WhatsApp
├── factory/
│   └── NotificationFactory.java  # Factory para crear notificaciones
└── Main.java                     # Punto de entrada

## 🚀 Cómo ejecutar

### Compilar

```bash
javac -d bin src/**/*.java src/*.java
```

### Ejecutar

```bash
java -cp bin Main
```

## 💻 Uso del Sistema

### Crear una notificación

```java
// Crear notificación por email
Notification email = NotificationFactory.createNotification("EMAIL");
email.send("user@example.com", "Your order has been shipped!");

// Crear notificación por SMS
Notification sms = NotificationFactory.createNotification("SMS");
sms.send("+57 300 123 4567", "Your code: 123456");

// Crear notificación por WhatsApp
Notification whatsapp = NotificationFactory.createNotification("WHATSAPP");
whatsapp.send("+57 301 987 6543", "¡Tu cita está confirmada!");
```

### Broadcast a múltiples canales

```java
String[] channels = {"EMAIL", "SMS", "WHATSAPP"};
String message = "Important system announcement";

for (String channel : channels) {
    Notification notification = NotificationFactory.createNotification(channel);
    notification.send(recipient, message);
}
```

### Product (Notification)

Interface que define el contrato para todas las notificaciones:
- `send(recipient, message)`: Enviar notificación
- `getType()`: Obtener tipo de notificación

### ConcreteProducts

Implementaciones específicas de notificaciones:
- **EmailNotification**: Envío vía SMTP
- **SMSNotification**: Envío vía Twilio
- **WhatsAppNotification**: Envío vía WhatsApp API

### Factory (NotificationFactory)

Clase que encapsula la lógica de creación:
- Método estático `createNotification(type)`
- Manejo de tipos mediante switch
- Validación de tipos inválidos

## ✨ Ventajas del Patrón Factory

### Sin Patrón (Antes)

```java
// Cliente debe conocer todas las clases concretas
if (type.equals("EMAIL")) {
    notification = new EmailNotification();
} else if (type.equals("SMS")) {
    notification = new SMSNotification();
} else if (type.equals("WHATSAPP")) {
    notification = new WhatsAppNotification();
}
```

❌ Lógica de creación duplicada  
❌ Cliente acoplado a clases concretas  
❌ Difícil de mantener  

### Con Patrón (Después)

```java
Notification notification = NotificationFactory.createNotification(type);
```

✅ Creación centralizada  
✅ Cliente desacoplado  
✅ Fácil agregar nuevos tipos  


## 📊 Comparación de Canales

| Canal | Velocidad | Costo | Límite Caracteres | Tasa Apertura |
|-------|-----------|-------|-------------------|---------------|
| Email | Media | Bajo | Sin límite | ~20% |
| SMS | Alta | Alto | 160 | ~98% |
| WhatsApp | Alta | Medio | Sin límite | ~90% |

## ⚠️ Manejo de Errores

```java
try {
    Notification notification = NotificationFactory.createNotification("INVALID");
} catch (IllegalArgumentException e) {
    System.out.println("Error: " + e.getMessage());
    // Output: Unknown notification type: INVALID
}
```

## 💾 Diagrama UML

```mermaid
classDiagram

class Notification {
    <<interface>>
    +send(recipient, message) void
    +getType() String
}

class EmailNotification {
    +send(recipient, message) void
    +getType() String
}

class SMSNotification {
    +send(recipient, message) void
    +getType() String
}

class WhatsAppNotification {
    +send(recipient, message) void
    +getType() String
}

class NotificationFactory {
    +createNotification(type) Notification
}

Notification <|.. EmailNotification
Notification <|.. SMSNotification
Notification <|.. WhatsAppNotification

NotificationFactory --> Notification : creates
```

## 👨‍💻 Autor

**Javier Rodríguez**  
Código: 20231020172  
Universidad Distrital Francisco José de Caldas  
Modelos de Programación

## 📖 Referencias

- Gamma, E. et al. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*
- Shvets, A. (2018). *Dive Into Design Patterns*
- Freeman, E. & Freeman, E. (2004). *Head First Design Patterns*