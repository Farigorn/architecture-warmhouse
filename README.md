# Project_template

Это шаблон для решения проектной работы. Структура этого файла повторяет структуру заданий. Заполняйте его по мере
работы над решением.

# Задание 1. Анализ и планирование

### 1. Описание функциональности монолитного приложения

**Управление отоплением:**

- Пользователи могут управлять температурой
- Система поддерживает сихронный вызов от пользователя к датчику для изменения температуры
- Система поддерживает регистрацию датчика

**Мониторинг температуры:**

- Пользователи могут проверять температуру
- Система поддерживает показ температуры пользователю


### 2. Анализ архитектуры монолитного приложения

Язык программирования: Go
База данных: PostgreSQL
Архитектура: Монолитная, все компоненты системы (обработка запросов, бизнес-логика, работа с данными) находятся в рамках одного приложения.
Взаимодействие: Синхронное, запросы обрабатываются последовательно.
Масштабируемость: Ограничена, так как монолит сложно масштабировать по частям.
Развертывание: Требует остановки всего приложения.

### 3. Определение доменов и границы контекстов

1) Домен Умный Дом Core_Domain. Границы контекста: Home service
2) Домен Управление устройствами Supporting Domain 
3) Домен Телеметрия Supporting Domain  Границы контекста Telemetry service
4) Поддомен Аудит/Журнал событий. Границы контекста в Event Log
 

### **4. Проблемы монолитного решения**

- Низкая отказоустойчивость. При отказе модуля приложения например обработки данных о температуре  встает все приложение
- Систему тяжело масштабировать при добавлении устройств и к примеру добавлении функции подключения модулей 

### 5. Визуализация контекста системы — диаграмма С4

Добавьте сюда диаграмму контекста в модели C4.

Чтобы добавить ссылку в файл Readme.md, нужно использовать синтаксис Markdown. Это делают так:

![monolit_warmhouse.png](diagrams/context/png/monolit_warmhouse.png)

# Задание 2. Проектирование микросервисной архитектуры

В этом задании вам нужно предоставить только диаграммы в модели C4. Мы не просим вас отдельно описывать получившиеся
микросервисы и то, как вы определили взаимодействия между компонентами To-Be системы. Если вы правильно подготовите
диаграммы C4, они и так это покажут.

**Диаграмма контейнеров (Containers)**
![warmhouse_container.png](diagrams/container/png/warmhouse_container.png)

**Диаграмма компонентов (Components)**
![event_logs_component.png](diagrams/component/png/event_logs_component.png)
![home_service_component.png](diagrams/component/png/home_service_component.png)
![telemetry_service.component.png](diagrams/component/png/telemetry_service.component.png)
**Диаграмма кода (Code)**

[home_service_code_diagram.puml](diagrams/code/home_service_code_diagram.puml)

# Задание 3. Разработка ER-диаграммы
![event_logs.png](diagrams/er/png/event_logs.png)
![homes_database.png](diagrams/er/png/homes_database.png)
![telemetry_database.png](diagrams/er/png/telemetry_database.png)
# Задание 4. Создание и документирование API

### 1. Тип API

Укажите, какой тип API вы будете использовать для взаимодействия микросервисов. Объясните своё решение.

Для взаимодействия микросервисов будет использоваться асинхронное взаимодействие pub/sub

1) Лучше отказоустойчивость. Отправитель публикует событие и не зависит от получателя что помогает если потребитель
   временно недоступен. Сообщения не потеряются при правильной обработке.
2) Удобно при высокий пиках нагрузки лучше адаптивность. К пример Home Service не упирается в скорость Telemetry/Event
   log
3) Слабее связанность сервисов. Сервисы знают только событие а не о друг друге напрямую. Проще развивать компоненты по
   отдельности
4) Систему проще маштабировать к примеру поднять больше обработчиков событий когда будет нужно.

### 2. Документация API

Здесь приложите ссылки на документацию API для микросервисов, которые вы спроектировали в первой части проектной работы.
Для документирования используйте Swagger/OpenAPI или AsyncAPI.

API:
[ event-log-service.openapi.yaml](docs/api/%20event-log-service.openapi.yaml)
[home-service.openapi.yaml](docs/api/home-service.openapi.yaml)
[telemetry-service.openapi.yaml](docs/api/telemetry-service.openapi.yaml)

Asych API:
[event-bus.asyncapi.yaml](docs/asyncapi/event-bus.asyncapi.yaml)

# Задание 5. Работа с docker и docker-compose

Перейдите в apps.

Там находится приложение-монолит для работы с датчиками температуры. В README.md описано как запустить решение.

Вам нужно:

1) сделать простое приложение temperature-api на любом удобном для вас языке программирования, которое при запросе
   /temperature?location= будет отдавать рандомное значение температуры.

Locations - название комнаты, sensorId - идентификатор названия комнаты

```
	// If no location is provided, use a default based on sensor ID
	if location == "" {
		switch sensorID {
		case "1":
			location = "Living Location"
		case "2":
			location = "BedLocation"
		case "3":
			location = "Kitchen"
		default:
			location = "Unknown"
		}
	}

	// If no sensor ID is provided, generate one based on location
	if sensorID == "" {
		switch location {
		case "Living Location":
			sensorID = "1"
		case "BedLocation":
			sensorID = "2"
		case "Kitchen":
			sensorID = "3"
		default:
			sensorID = "0"
		}
	}
```

2) Приложение следует упаковать в Docker и добавить в docker-compose. Порт по умолчанию должен быть 8081

3) Кроме того для smart_home приложения требуется база данных - добавьте в docker-compose файл настройки для запуска
   postgres с указанием скрипта инициализации ./smart_home/init.sql

Для проверки можно использовать Postman коллекцию smarthome-api.postman_collection.json и вызвать:

- Create Sensor
- Get All Sensors

Должно при каждом вызове отображаться разное значение температуры

Ревьюер будет проверять точно так же.


