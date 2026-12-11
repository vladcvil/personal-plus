# Реєстр нових регресійних дефектів (Спринт 5, версія v2)

## BUG-BL40-1

- **Bug ID:** BUG-BL40-1 (GitHub Issue #14)
- **Title:** Регресія v2: метод LeaveCalculator.canRequest() повертає false при рівності тривалості та балансу (5, 5)
- **Severity:** Major
- **Priority:** P2
- **Status:** New
- **Linked test / requirement:** `LeaveCalculatorTest.canRequest_durationWithinAndExceedingBalance_returnsExpected` (рядок 135) / `BL-40`
- **Environment:** Модуль бізнес-логіки `ua.kpi.tzyapz.personal` версії `v2` (`2.0.0`); OpenJDK 17, Maven 3.9; команда запуску `mvn clean test -Dtest=LeaveCalculatorTest` (дата прогону: 11.12.2026)
- **Reporter, Date:** Візгін Климент, 11.12.2026
- **Reviewer:** Блащак Петро, 11.12.2026

### Description
Згідно з вимогою **BL-40** виправленої специфікації SRS 1.1, метод `LeaveCalculator.canRequest(balance, duration)` повинен повертати `true`, якщо `duration >= 1` і `duration <= balance`. Граничний випадок повної витрати залишку (`balance = 5, duration = 5`) коректно проходив у версії модуля `v1` (`Passed`), проте у версії `v2` тест впав.
- **Обґрунтування Severity (Major):** ключова функція перевірки можливості подання відпустки працює неповністю — працівник не може оформити відпустку на весь доступний залишок днів (відхиляється остання дозволена межа `duration == balance`).
- **Обґрунтування Priority (P2):** дефект блокує проходження тесту `canRequest_durationWithinAndExceedingBalance_returnsExpected` і порушує критичну межу бізнес-правила замовлення.

### Steps to reproduce
1. Підключити модуль бізнес-логіки `code/modules/personal/v2` (`LeaveCalculator.java`).
2. Викликати метод `new LeaveCalculator().canRequest(5, 5)` (або запустити `mvn clean test -Dtest=LeaveCalculatorTest`).

### Actual result
Метод `LeaveCalculator.canRequest(5, 5)` повертає `false` (тест `LeaveCalculatorTest.canRequest_durationWithinAndExceedingBalance_returnsExpected` падає на рядку 135: `AssertionFailedError: expected: <true> but was: <false>`).
**Результат того ж тесту на v1:** `Passed` (`canRequest(5, 5)` повертав `true`).

### Expected result
Згідно з **BL-40**, метод `LeaveCalculator.canRequest(5, 5)` повинен повертати `true`, оскільки виконуються умови `duration >= 1` та `duration <= balance` (`5 <= 5`).

### Attachments
- `docs/sprint5/surefire-v1/ua.kpi.tzyapz.personal.LeaveCalculatorTest.txt` (результат на `v1` — метод проходив)
- `docs/sprint5/surefire-v2/ua.kpi.tzyapz.personal.LeaveCalculatorTest.txt` (результат на `v2` — зафіксовано падіння)
