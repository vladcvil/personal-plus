# Команда Е · Автотести продукту «Персонал+»

Дисципліна «Технології забезпечення якості програмних засобів», командний формат.  
**Продукт:** П3, «Персонал+» (slug `personal`). **Demo-застосунок:** [OrangeHRM Demo](https://opensource-demo.orangehrmlive.com).  
**Посилання на Досьє якості (репозиторій команди):** [GitHub Repository](https://github.com/vladcvil/personal-plus)

---

## Склад команди і ролі у спринтах 4–5

| ПІБ | GitHub-логін | Роль у Спринті 4 | Роль у Спринті 5 |
| :--- | :--- | :--- | :--- |
| Візгін Климент | `@KlymentVizghin` | Тест-аналітик (ТА) | Інженер з тестування (ІТ) |
| Цвілій Влада | `@vladcvil` | Керівник тестування (КТ) | Тест-аналітик (ТА) |
| Блащак Петро | `@accnopl` | Інженер з тестування (ІТ) | Скрам-майстер / Рецензент (СМ) |
| Топалов Олександр | `@NewVexi` | Аудитор-опонент (АО) | Керівник тестування (КТ) |
| Коломієць Софія | `@kolomiecarina206-ux` | Скрам-майстер / Рецензент (СМ) | Аудитор-опонент (АО) |

---

## Вимоги до середовища
* **JDK 17** (Temurin)
* **Maven 3.9**
* **Chrome** або **Firefox** (драйвер підтягується автоматично через Selenium Manager)
* Залежності: **JUnit 5 (5.10.2)**, **Selenium 4 (4.21.0)** — підтягуються автоматично з `pom.xml`.

---

## Як зібрати і запустити тести

Клонуйте репозиторій та виконайте в терміналі з кореня проєкту (там, де лежить `pom.xml`):

```bash
git clone https://github.com/vladcvil/personal-plus.git
cd personal-plus

# Чиста збірка і запуск юніт-тестів (тег ui виключено за замовчуванням у pom.xml)
mvn clean test

# Запустити лише юніт-тести
mvn test -Dtest='*Test'

# Запустити лише UI-сценарії продукту «Персонал+» (знімає виключення тегу ui)
mvn test -Dtest=OrangeHrmUiTest -DexcludedGroups=none

# Запустити всі тести проєкту (юніт + UI)
mvn test -DexcludedGroups=none
```

### Де лежать звіти Surefire
* Локальні звіти Maven Surefire після запуску зберігаються у **`target/surefire-reports/`** (`*.txt` та `TEST-*.xml`).
* Текстовий протокол прогону команди з логами: [`docs/sprint4/surefire-summary.md`](docs/sprint4/surefire-summary.md).

---

## Структура репозиторію

```text
personal-plus/
├── .gitignore                                        # виключення target/, .idea/, *.iml, .DS_Store
├── pom.xml                                           # JDK 17, JUnit 5.10.2, Selenium 4.21.0, Surefire 3.2.5
├── README.md                                         # збірка, запуск, структура, автори та навігація
├── sprint1/                                          # артефакти Спринта 1 (моделі BPMN, беклог)
├── docs/
│   ├── team/charter.md                               # статут команди та графік ротації ролей
│   ├── sprint2/                                      # артефакти Спринта 2 (аудит SRS, план тестування)
│   ├── sprint3/                                      # артефакти Спринта 3 (ручні тест-кейси, журнал)
│   ├── sprint4/                                      # артефакти Спринта 4 (автоматизація)
│   │   ├── README.md                                 # розділ «Автоматизація» досьє (норматив, дефекти, висновок)
│   │   ├── coverage-matrix.md                        # посилання на матрицю покриття BL-вимог
│   │   ├── ui-scenarios.md                           # посилання на перелік UI-сценаріїв і локаторів
│   │   ├── surefire-summary.md                       # протокол запуску Surefire (юніт + UI)
│   │   ├── audit.md                                  # акт аудитора-опонента
│   │   ├── task-board.md                             # посилання на таблицю розподілу задач С4
│   │   ├── presentation.md                           # посилання на презентацію до демо
│   │   └── retro.md                                  # протокол ретроспективи С4
│   └── sprint5/                                      # артефакти Спринта 5
├── issues/link.md                                    # посилання на трекер дефектів
├── selenium-ide/
│   ├── personal.side                                 # записані сценарії Selenium IDE (TC-01, TC-02)
│   └── export/LoginExportTest.java                   # чернетка експорту Java (довідково, поза збіркою)
└── src/
    ├── main/java/ua/kpi/tzyapz/
    │   ├── personal/                                 # модуль бізнес-логіки v1 (LeaveCalculator, PayrollCalculator, EmployeeValidator)
    │   └── starter/                                  # базовий клас зі стартового шаблону
    └── test/java/ua/kpi/tzyapz/
        ├── personal/
        │   ├── LeaveCalculatorTest.java              # юніт-тести BL-10 … BL-40
        │   ├── PayrollCalculatorTest.java            # юніт-тести BL-50 … BL-70
        │   ├── EmployeeValidatorTest.java            # юніт-тести BL-80
        │   └── ui/OrangeHrmUiTest.java               # 8 WebDriver-сценаріїв для OrangeHRM Demo
        └── starter/                                  # стартові приклади (CalculatorTest, ui/SmokeUiTest)
```

---

## Автори тестів та покриття (Спринт 4)

| Тестовий клас / файл | Вимоги SRS / Кейси | Кількість тест-методів | Автор(и) |
| :--- | :--- | :---: | :--- |
| `LeaveCalculatorTest` | `BL-10`, `BL-20` | 5 | Коломієць Софія (`@kolomiecarina206-ux`) |
| `LeaveCalculatorTest` | `BL-30` | 5 | Цвілій Влада (`@vladcvil`) |
| `LeaveCalculatorTest` | `BL-40` | 1 | Візгін Климент (`@KlymentVizghin`) |
| `PayrollCalculatorTest` | `BL-50` | 3 | Візгін Климент (`@KlymentVizghin`) |
| `PayrollCalculatorTest` | `BL-60`, `BL-70` | 4 | Топалов Олександр (`@NewVexi`) |
| `EmployeeValidatorTest` | `BL-80` | 4 | Блащак Петро (`@accnopl`) |
| `ui/OrangeHrmUiTest` | `TC-01` … `TC-08` | 8 | Блащак Петро (`@accnopl`), опис локаторів — Візгін Климент (`@KlymentVizghin`), фікс `TC-05` — Цвілій Влада (`@vladcvil`) |
| `selenium-ide/personal.side` | `TC-01`, `TC-02` | 2 | Блащак Петро (`@accnopl`) |

---

## Дефекти та версії модуля

* **Трекер дефектів:** [GitHub Issues](https://github.com/vladcvil/personal-plus/issues) (дефекти модуля бізнес-логіки v1 маркуються міткою `module`).
* **Модуль v1 (Спринт 4):**
  * Юніт-набір (`mvn clean test`): `39 run / 30 passed / 9 failed / 0 errors` (усі 9 падінь — 6 закладених дефектів `BL-10`…`BL-80`).
  * UI-набір (`mvn test -Dtest=OrangeHrmUiTest -DexcludedGroups=none`): `8 run / 8 passed / 0 failed / 0 errors`.
* **Навігація по досьє Спринта 4:** [Розділ «Автоматизація»](docs/sprint4/README.md) · [Протокол Surefire](docs/sprint4/surefire-summary.md) · [Матриця покриття](docs/sprint4/coverage-matrix.md) · [UI-сценарії](docs/sprint4/ui-scenarios.md) · [Акт аудиту](docs/sprint4/audit.md)
