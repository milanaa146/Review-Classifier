```mermaid
C4Container
title C4 Container Diagram: Классификатор отзывов

Person(client, "Клиент", "CRM-система")
Person(ds, "Data Scientist", "Следит за моделью")

System(prom, "Prometheus", "Мониторинг")
System(quality, "Служба качества", "Внешняя система")

System_Boundary(b0, "Наш сервис") {
    Container(api, "API Service", "Java", "Принимает запросы")
    Container(uc, "Use Case", "Java", "Управляет")
    Container(ma, "Model Adapter", "Java", "Загружает модель")
    Container(logs, "Log Storage", "Файлы", "Хранит логи")
}

Rel_D(client, api, "Отправляет отзыв", "HTTPS/JSON")
Rel_R(api, uc, "Передаёт")
Rel_R(uc, ma, "Классифицирует")
Rel_R(ma, logs, "Записывает", "TCP")
Rel_U(uc, quality, "Шлёт критические", "HTTPS/JSON")
Rel_U(api, prom, "Метрики", "HTTP")
Rel_R(ds, prom, "Смотрит", "HTTPS")
```