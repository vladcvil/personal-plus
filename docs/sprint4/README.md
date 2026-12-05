# Розділ «Автоматизація» досьє якості v4 — Спринт 4

**Продукт:** П3 «Персонал+» (HRM)  
**Команда:** Команда Е (5 осіб)  
**Об'єкт перевірки:** Модуль бізнес-логіки `ua.kpi.tzyapz.personal` (версія **v1**) та demo-застосунок [OrangeHRM Demo](https://opensource-demo.orangehrmlive.com)  
**Реєстр дефектів:** [GitHub Issues](https://github.com/vladcvil/personal-plus/issues) (дефекти модуля маркуються міткою `module`)

---

## 1. Виконання нормативів Спринта 4 (План / Факт для 5 осіб)

| Показник | План (норматив) | Факт | Статус |
| :--- | :---: | :---: | :--- |
| Юніт-тести JUnit 5 (`BL-10` … `BL-80`) | ≥ 20 | **22 методи** (32 запуски BL + 7 стартових = 39 у Surefire) | Виконано |
| Внесок кожного учасника (юніт-тести) | ≥ 3 на особу | **4–5 тестів** (по 5 у КТ та СМ; по 4 у ТА, ІТ, АО) | Виконано |
| UI-сценарії Selenium WebDriver (`@Tag("ui")`) | ≥ 8 | **8 сценаріїв** (`OrangeHrmUiTest`, `TC-01` … `TC-08`) | Виконано |
| Знайдені дефекти модуля v1 (із 6 закладених) | ≥ 5 | **6 унікальних дефектів** (9 падінь у Surefire) | Виконано |
| Сценарії Selenium IDE | 1–2 | **2 сценарії** (`selenium-ide/personal.side` + експорт Java) | Виконано |

---

## 2. Пов'язані артефакти покриття та перевірок

* **Матриця покриття бізнес-логіки (`BL-вимога → правило → тести → рецензент`):** [`coverage-matrix.md`](coverage-matrix.md)
* **Перелік UI-сценаріїв і локаторів:** [`ui-scenarios.md`](ui-scenarios.md)
* **Проєкт Selenium IDE та чернетка експорту:** [`personal.side`](../../selenium-ide/personal.side) · [`LoginExportTest.java`](../../selenium-ide/export/LoginExportTest.java)
* **Повний протокол запуску Maven Surefire:** [`surefire-summary.md`](surefire-summary.md)
* **Акт аудитора-опонента:** [`audit.md`](audit.md)
* **Таблиця розподілу задач і протокол ретро:** [`task-board.md`](task-board.md) · [`retro.md`](retro.md)

---

## 3. Короткий підсумок прогонів Surefire (06.12.2026)

* **Юніт-набір (`mvn clean test -B`):**
  * Загалом у звіті Surefire: `Tests run: 39, Failures: 9, Errors: 0, Skipped: 0`.
  * Зокрема модуль бізнес-логіки (`BL-10`…`BL-80`): **32 запуски** (**23 passed**, **9 failed**), стартовий `CalculatorTest`: **7 passed**.
* **UI-набір (`mvn test -B -Dtest=OrangeHrmUiTest -DexcludedGroups=none`):**
  * `Tests run: 8, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`, час виконання 54.27 с).

---

## 4. Перелік дефектів модуля бізнес-логіки v1

Усі виявлені розбіжності з розділом `BL` виправленої специфікації SRS оформлені у GitHub Issues; очікувані значення в тестах збережено відповідно до SRS («червоні» тести залишаються в наборі для верифікації на версії v2 у Спринті 5):

| ID дефекту | Issue | Вимога SRS | Тест, що фіксує дефект (`Клас#метод`) | Severity | Суть дефекту |
| :--- | :---: | :---: | :--- | :---: | :--- |
| `BUG-BL10-1` | `#3` | `BL-10` | `LeaveCalculatorTest#calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour` | Major | Метод `accrued` не обмежує річне нарахування максимумом у 24 дні (для 13 і 15 міс. повертає 26 і 30) |
| `BUG-BL30-1` | `#4` | `BL-30` | `LeaveCalculatorTest#durationDays_standardWorkWeek_returnsFiveDays`, `LeaveCalculatorTest#durationDays_sameDay_returnsOneDay` | Major | Метод `durationDays` не враховує кінцеву дату інтервалу (повертає 4 замість 5 та 0 замість 1) |
| `BUG-BL50-1` | `#7` | `BL-50` | `PayrollCalculatorTest#net_standardGross_returnsSeventySevenPercent`, `PayrollCalculatorTest#net_fractionalAmount_roundsHalfUpToTwoDecimals` | Major | Помилка у розрахунку військового збору в методі `net` (утримання менше за очікувані 23% від `gross`) |
| `BUG-BL60-1` | `#9` | `BL-60` | `PayrollCalculatorTest#hourlyRate_standardAndBoundarySalaries_roundsCorrectly` | Major | Метод `hourlyRate` використовує `RoundingMode.DOWN` замість `HALF_UP` (для 25 000 повертає `148.80` замість `148.81`) |
| `BUG-BL80-1` | `#8` | `BL-80` | `EmployeeValidatorTest#isValidTaxId_boundaryLengthsAndNonDigits_validated` | Major | Метод `isValidTaxId` приймає РНОКПП довжиною 9 цифр (`true` замість `false`) |
| `BUG-BL80-2` | `#10` | `BL-80` | `EmployeeValidatorTest#validate_underageEmployee_returnsAgeError` | Major | Метод `isOldEnough` не враховує день і місяць народження (пропускає працівника молодшого за 16 повних років) |

---

## 5. Висновок про стан модуля бізнес-логіки v1

Модуль бізнес-логіки **v1** покрито юніт-тестами JUnit 5 за всіма нетривіальними правилами `BL-10`…`BL-80` (22 методи). Базові перевірки перенесення невикористаних днів (`BL-20`), допустимості заявки за балансом (`BL-40`), розрахунку надурочних (`BL-70`), валідації email та дати найму (`BL-80`) проходять без помилок (23/32 запусків BL — `Passed`).

Водночас у модулі v1 зафіксовано **6 критичних для коректності розрахунків та валідації дефектів** (9 падінь у Surefire): некоректне обчислення чистої зарплати (`net`), заниження погодинної ставки через неправильний режим округлення (`hourlyRate`), відсутність річної стелі нарахування відпусток (`accrued`), втрата кінцевого дня відпустки (`durationDays`), а також пропуск невалідного 9-значного РНОКПП і неповнолітнього працівника (`EmployeeValidator`).

**Рішення:** версія модуля **v1 не може бути прийнята у реліз без виправлень**. Усі 6 дефектів передано розробникам; сформований набір юніт- та UI-тестів готовий до повторного регресійного прогону на версії **v2** у Спринті 5.
