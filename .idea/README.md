# Лабораторная №6 — микросервисы Spring Cloud

## Структура
- `eureka-server` — реестр обнаружения сервисов (порт 8761).
- `gateway-service` — API Gateway + Spring Cloud LoadBalancer (порт 8080).
- `service-one` — основной сервис, использует декларативный `@FeignClient` для вызова второго сервиса (порт 8081).
- `service-two` — вспомогательный сервис (порт 8082).

Баз данных нет.

## Требования
- JDK 17+
- Maven 3.8+

## Запуск
Откройте каждый проект отдельно в IntelliJ IDEA как Maven-проект. Запускайте в таком порядке:
1. `EurekaServerApplication`
2. `GatewayApplication`
3. `ServiceTwoApplication`
4. `ServiceOneApplication`

Либо в отдельных терминалах из каждой папки выполните `mvn spring-boot:run`.

## Проверка
Откройте Eureka Dashboard: http://localhost:8761

Запрос клиента через Gateway:
```bash
curl http://localhost:8080/api/message
```
Ожидаемый JSON:
```json
{
  "service1Message": "Ответ от сервиса 1: запрос успешно обработан",
  "service2Message": "Ответ от сервиса 2: сервис доступен"
}
```

## Проверка fallback
Остановите `service-two` и повторите запрос:
```bash
curl http://localhost:8080/api/message
```
Второе поле вернёт:
`Сервис 1 не получил ответ от сервиса 2`.

## Масштабирование и балансировка
Можно запустить несколько экземпляров `service-one` на разных портах, например:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8083
```
Gateway обращается к `lb://SERVICE-ONE`, а Eureka предоставляет список зарегистрированных экземпляров для Spring Cloud LoadBalancer.

## Что реализовано по методичке
- Eureka Server и регистрация/обнаружение сервисов.
- Spring Cloud Gateway с маршрутом `lb://SERVICE-ONE`.
- `@EnableFeignClients` и декларативный `@FeignClient` в сервисе 1.
- Межсервисный HTTP-вызов сервиса 1 → сервис 2.
- Fallback при недоступности сервиса 2.
- Таймауты Feign и компактное однострочное логирование Feign.
- Отдельные Maven-проекты, без БД.

Примечание: версии Spring Boot 3.3.5 и Spring Cloud 2023.0.3 согласованы между собой. Ribbon и Hystrix из старых примеров методички не используются: в актуальном Spring Cloud их роль выполняют Spring Cloud LoadBalancer и механизм CircuitBreaker/Fallback.
