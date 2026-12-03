# react-suite

Набор Selenide-тестов на **JUnit 5 + Spring Boot + Allure** против React-приложений — второй полигон
[UiAssistantForAQA](../../../UiAssistantForAQA) после Conduit (Angular). Библиотека подключена так,
как её подключила бы команда: Spring Boot starter, `application.yml`, ничего специального в коде тестов.

Что найдено — в [FINDINGS.md, раздел «React»](../FINDINGS.md#react).

## Приложения под тестом

| Приложение | Что проверяет | Запуск |
|---|---|---|
| **react-admin demo** «Posters Galore» (`apps/react-admin`) | MUI: диалоги-порталы (saved queries), Drawer, TabbedForm, DataTable с чекбоксами и bulk-меню, popover-меню, Select/автокомплит, `useId`-идентификаторы React 19 (`_r_1_`), SPA-маршруты с параметрами | `apps/react-admin/setup.sh`, `start.sh` — :5173 |
| **react-lab** (`apps/react-lab`) | то, чего в react-admin нет: iframe со своим URL, iframe `srcdoc`, Shadow DOM, диалог, который всегда в DOM, вложенные диалоги | `apps/react-lab/setup.sh`, `start.sh` — :5174 |

Демо react-admin берётся из монорепозитория (тег `v5.15.7`) как самостоятельная копия `examples/demo`;
зависимости — опубликованные npm-пакеты. `setup.sh` правит три вещи:

- порт dev-сервера 8000 → 5173, без автозапуска браузера;
- `HashRouter` → `BrowserRouter`: react-admin по умолчанию живёт за `#`, а `UrlNormalizer` отрезает фрагмент,
  и все страницы схлопнулись бы в `/` (FINDINGS: React-1);
- faker засеян (`faker.seed(42)`): данные одинаковы от прогона к прогону.

Данные в браузере (MSW фейковый REST), бэкенд и Docker не нужны.

## Запуск

```bash
cd ../UiAssistantForAQA && ./mvnw install -DskipTests    # библиотека в локальный репозиторий
apps/react-admin/setup.sh && apps/react-admin/start.sh   # один раз / каждый запуск
apps/react-lab/setup.sh   && apps/react-lab/start.sh
cd react-suite && ../mvnw test
```

Модуль собирается отдельно (`-f react-suite/pom.xml` или из его каталога), не входит в reactor
корневого pom Conduit-набора: у них разные раннеры (TestNG и JUnit 5).

Результаты:

- `target/ui-coverage/report.html` — отчёт покрытия;
- `allure-results/` — результаты Allure (`npx allure-commandline@2.46.2 generate allure-results -o target/allure-report`);
- `target/allure-report/` — сгенерированный отчёт.

Параметры: `-Dheadless=false`, `-Dforks=1`, `-Dreact.url=...`, `-Dreact-lab.url=...`,
`-Dui-coverage.inspector.enabled=true` (пассивный инспектор).

## Состав

```
src/test/java/ru/negorkin/playground/react/
├── SuiteConfig.java        Spring Boot app: autoconfiguration библиотеки, Selenide, PageObject'ы как бины
├── SuiteProperties.java    адреса приложений (application.yml, -Dreact.url)
├── BaseUiTest.java         вход в демо (сессия в localStorage, /login вошедшего редиректит на дашборд)
├── CatalogTest.java        8 тестов: customers, dialog, drawer, tabs, segments, навигация
├── LabTest.java            7 тестов: iframe ×2, Shadow DOM, диалог в DOM, диалог в диалоге, форма
├── MergeCoverage.java      шаг склейки форков (вторая execution surefire)
└── pages/                  @Page, @Fragment, вложенные компоненты, состояния, все стили локаторов
```

Набор намеренно «как в жизни»:

- `Header` — `@Fragment`, привязан к боковому меню; поля — от поля-блока (`menu.$("a[href='/customers']")`);
- `SaveQueryDialog` — `@Fragment` модалки-портала, вложенный в `CustomersPage`/`ReviewsPage` как поле;
- `ProductsPage` — коллекция-грид, индексы не используются;
- состояния: кнопка `Subscribe` (`disabled`→`enabled`), `Save` в карточке и форме товара;
- часть элементов не покрыта (гамбургер, темы, экспорт, bulk-кнопки), поэтому в отчёте есть все статусы;
- в `LabTest` есть локаторы прямо в тесте (вложенные диалоги) — они дают `GHOST` с готовым селектором.

## Allure

- у каждого теста — вложение **«UI coverage»**: страницы и элементы, которых тест коснулся;
- в конце — результат **«UI coverage report»** (сьют «UI coverage») с `report.html` во вложении;
  при двух форках их два, с общим history id (Allure показывает как повторы);
- `@Epic` / `@Feature` / `@Story` / `@Step` — дерево в отчёте; шаг входа — `@Step` в `BaseUiTest`;
- Allure требует `allure-junit5` + `aspectjweaver` (`-javaagent` в `argLine`).
