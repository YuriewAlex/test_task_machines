# Сервис для отслеживания поставок фруктов

Мини-сервис для отслеживания поставок фруктов и составления отчетов
о количестве и суммарной цене товаров за выбранный период.

## Запуск

Для работы нужен JDK 17, Maven и PostgreSQL развернутый на `localhost:5432`.

Перед первым запуском надо создать пользователя и БД:
```sql
    CREATE USER fruit WITH PASSWORD 'fruit';
    CREATE DATABASE fruit OWNER fruit;
```
Запуск приложения: `mvn spring-boot:run`

## Структура проекта

    suppliers/
    ├── pom.xml                        зависимости и сборка
    ├── README.md
    ├── test_jsons/                         тестовые JSON
    └── src/main/
        ├── resources/
        │   ├── application.properties настройки БД
        │   └── data.sql               начальные данные
        └── java/com/example/suppliers/
            ├── FruitApplication.java  entry point
            ├── web/ApiController      REST API
            ├── service/
            │   ├── PriceService       установка цен
            │   ├── DeliveryService    прием поставок
            │   └── ReportService      составления отчетов
            ├── repos/                  Supplier-, Product-, SupplierPrice-, DeliveryRepository
            ├── model/                 Supplier, Product, ProductType, SupplierPrice,
            │                          Delivery, DeliveryItem
            └── dto/                   Dtos, ReportRow



## Начальные данные

При старте добавляет 3-х поставщиков и цены на продукцию. Записи не дублируются.

| id | Продукция   | Тип | Поставщик 1 | Поставщик 2 | Поставщик 3 |
|---|-------------|---|---|---|---|
| 1 | Гренни смит | яблоко | 80 | 85 | 78 |
| 2 | Апорт       | яблоко | 110 | 105 | 115 |
| 3 | Китайская   | груша | 150 | 145 | 155 |
| 4 | Бергамот    | груша | 170 | 180 | 165 |

## Схема API

Основной адрес: `http://localhost:8080/`

| Метод и адрес | Назначение      | Ответ при успехе |
|---|-----------------|------------------|
| GET /api/suppliers | поставщики      | 200              |
| GET /api/products | продукция       | 200              |
| GET /api/prices?supplierId=1 | цены поставщика | 200              |
| POST /api/prices | установка цены  | 201              |
| POST /api/deliveries | прием поставок  | 201              |
| GET /api/reports/deliveries?from=...&to=... | отчет           | 200              |




## Проверка

В директории `test_jsons` лежат json файлы для имитации поставок и пример отчета.

Для составления отчета по поставкам выполните в терминале:

        curl.exe -i http://localhost:8080/api/deliveries -H "Content-Type: application/json" -d "@test_jsons/deliveries.post.request.json"
        curl.exe -i http://localhost:8080/api/deliveries -H "Content-Type: application/json" -d "@test_jsons/deliveries2.post.request.json"

Отчет можно посмотреть по адресу `http://localhost:8080/api/reports/deliveries?from=2026-12-01&to=2026-12-31`

`report.get.response.json`: пример отчета для сравнения.

**Отчет по поставкам за период 01.12.2026 – 31.12.2026**

| Поставщик | Продукция | Тип | Вес, кг | Стоимость |
|---|---|---|---:|---:|
| Поставщик 1 | Гренни смит | Яблоко | 500,000 | 40 000,00 |
| Поставщик 1 | Китайская | Груша | 200,000 | 30 000,00 |
| **Итого по поставщику 1** | | | **700,000** | **70 000,00** |
| Поставщик 2 | Апорт | Яблоко | 100,000 | 10 500,00 |
| Поставщик 2 | Бергамот | Груша | 50,000 | 9 000,00 |
| **Итого по поставщику 2** | | | **150,000** | **19 500,00** |
| **Всего** | | | **850,000** | **89 500,00** |


