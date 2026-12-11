``` mermaid
flowchart LR
    subgraph Entry["Слой входа"]
        C["REST Controller\n(Принимает запросы)"]
    end

    subgraph Business["Бизнес-логика"]
        UC["UseCase\n(Управляет процессом)"]
        S["PII Sanitizer\n(Маскирует ПДн)"]
    end

    subgraph Ports["Порты (Интерфейсы)"]
        MP["ModelPort\n(Классифицировать текст)"]
        LP["LoggerPort\n(Писать лог)"]
        QP["QualityPort\n(Отправить в службу качества)"]
    end

    subgraph Adapters["Адаптеры (Реализации)"]
        MA["Model Adapter\n Пути из конфига\n(решает: хардкод путей)"]
        LA["Logger Adapter\n Буферизация + маскировка\n(решает: медленная запись + утечка ПДн)"]
        QA["Quality Adapter\n REST-вызов\n(решает: нет отправки критических)"]
    end

    C --> UC
    UC --> S
    UC --> MP
    UC --> LP
    UC --> QP

    MA -.-> MP
    LA -.-> LP
    QA -.-> QP
```