```mermaid
C4Component
title Component Diagram: API Service

Container_Boundary(api, "API Service") {
    Component(ctrl, "REST Controller", "Java", "1. Принимает запрос")
    Component(uc, "UseCase", "Java", "2. Управляет процессом")
    Component(sanitizer, "PII Sanitizer", "Java", "3. Маскирует ПДн")
    Component(model, "Model Adapter", "Java", "4. Классифицирует")
    Component(logger, "Logger Adapter", "Java", "5. Пишет лог")
    Component(quality, "Quality Adapter", "Java", "6. Шлёт критические")
}

Person(client, "Клиент", "CRM")
System(ext_logs, "Log Storage", "Файлы")
System(ext_quality, "Служба качества", "Внешняя")

Rel(client, ctrl, "1", "HTTPS/JSON")
Rel(ctrl, uc, "2")
Rel(uc, sanitizer, "3")
Rel(uc, model, "4")
Rel(uc, logger, "5")
Rel(uc, quality, "6")
Rel(logger, ext_logs, "Записывает", "TCP")
Rel(quality, ext_quality, "Отправляет", "HTTPS/JSON")
```