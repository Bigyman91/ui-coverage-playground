# ui-coverage-playground

Полигон для [UiAssistantForAQA](../UiAssistantForAQA): обычные Selenide-тесты против настоящих приложений.
Библиотека подключена так, как её подключила бы команда: зависимости + конфиг, без специального кода в тестах.
Что найдено по ходу — в [FINDINGS.md](FINDINGS.md).

Два набора, разные раннеры — поэтому это два независимых Maven-модуля, а не reactor:

| Набор | Приложение | Раннер | Каталог |
|---|---|---|---|
| **Conduit** | Angular (RealWorld, клон Medium) | TestNG, `ui-coverage.yml` | корень репозитория |
| **React** | react-admin demo + локальный lab-стенд | JUnit 5 + Spring Boot + Allure | [react-suite/](react-suite/) |

## Что нужно

- Java 17+, Node 20+, Google Chrome, git. Docker не нужен.
- Библиотека в локальном Maven-репозитории: `cd ../UiAssistantForAQA && ./mvnw install -DskipTests`

## Запуск: Conduit (Angular)

```bash
apps/conduit/setup.sh     # один раз: скачать (закреплённые коммиты) и собрать Conduit
apps/conduit/start.sh     # бэкенд :8080 (SQLite, пустая база при каждом старте), фронт :4200
./mvnw test               # тесты в 2 форках + шаг склейки
apps/conduit/stop.sh
```

Отчёт: `target/ui-coverage/report.html`.

Параметры: `-Dheadless=false` (видеть браузер), `-Dforks=1`, `-Dconduit.url=...`, `-Dconduit.api=...`.

## Запуск: React

```bash
apps/react-admin/setup.sh && apps/react-admin/start.sh   # react-admin demo «Posters Galore», :5173
apps/react-lab/setup.sh   && apps/react-lab/start.sh     # iframe / Shadow DOM / диалоги, :5174
cd react-suite && ../mvnw test                           # 15 тестов, JUnit 5 + Spring + Allure
```

Отчёты: `react-suite/target/ui-coverage/report.html` (покрытие) и `react-suite/target/allure-report/`
(Allure: `npx allure-commandline@2.46.2 generate react-suite/allure-results -o react-suite/target/allure-report`).
Подробности — в [react-suite/README.md](react-suite/README.md).

## Приложение Conduit

| | Репозиторий | Что патчится в `setup.sh` |
|---|---|---|
| Бэкенд | `gothinkster/spring-boot-realworld-example-app` | ничего |
| Фронт | `gothinkster/angular-realworld-example-app` (Angular 21) | адрес API → локальный прокси; CDN ionicons → cdnjs (старый отдаёт 403, и иконки-кнопки становятся 0×0) |

Маршруты: `/`, `/tag/{tag}`, `/login`, `/register`, `/settings`, `/editor`, `/editor/{slug}`,
`/article/{slug}`, `/profile/{username}`, `/profile/{username}/favorites`.

## Тесты Conduit

```
src/test/java/ru/negorkin/playground/conduit/
├── api/ConduitApi.java      тестовые данные через REST (пользователи, статьи, комментарии)
├── pages/                   PageObject'ы (@Page, @Fragment, наследование, все стили локаторов)
├── BaseUiTest.java          настройка Selenide, вход через токен в localStorage
├── *Test.java               27 UI-тестов: авторизация, статьи, комментарии, ленты, профиль, настройки
└── MergeCoverage.java       шаг склейки форков (вторая execution surefire)
```

Набор специально «как в жизни», а не идеальный:
- в паре тестов локаторы написаны прямо в тесте, мимо PageObject (→ `GHOST`);
- часть полей PageObject тестами не используется (нижние кнопки статьи, лого, аватар…);
- `AuthForm` — общий базовый класс для `/login` и `/register`, `EditArticlePage extends EditorPage`;
- шапка и список статей — `@Fragment`;
- у кнопки отправки формы ожидаются состояния `disabled`/`enabled`;
- аналитика (`src/test/resources/analytics`) — выгрузка в стиле GA4 с живыми URL со слагами.

Пороги стоят с `fail-on-threshold: false` — сейчас цель смотреть на отчёт, а не ронять сборку.

## Инспектор

```bash
./mvnw test -Dui-coverage.inspector.enabled=true   # результат собирается из всех форков
tools/check-inspector.sh    # компилирует сгенерированные PageObject и проверяет их локаторы на живом приложении
```
