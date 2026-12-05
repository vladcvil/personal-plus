# Протокол запуску автотестів (Surefire Summary) — Версія модуля v1

**Продукт:** «Персонал+» (пакет `ua.kpi.tzyapz.personal`)  
**Дата прогону:** 06.12.2026  
**Команди запуску:** `mvn clean test -B` (юніт-тести) · `mvn test -B -Dtest=OrangeHrmUiTest -DexcludedGroups=none` (UI-тести)  
**Середовище:** OpenJDK (release 17), Apache Maven 3.9, JUnit Jupiter 5.10.2, Selenium 4.21.0, Google Chrome 158 (headless, GitHub Codespaces)  
**Відповідальні за прогін:** Цвілій Влада (КТ), Блащак Петро (ІТ)  

---

## 1. Підсумок виконання юніт-тестів (`mvn clean test -B`)

| Набір тестів | Tests run | Passed | Failures | Errors | Skipped | Коментар |
| :--- | :---: | :---: | :---: | :---: | :---: | :--- |
| **Модуль бізнес-логіки** (`BL-10` … `BL-80`) | **32** | **23** | **9** | **0** | **0** | 22 тест-методи (4 параметризовані: `BL-10` ×2, `BL-20` ×1, `BL-80` ×1) |
| Стартовий приклад (`CalculatorTest`) | **7** | **7** | **0** | **0** | **0** | Базова перевірка збірки |
| **Разом у звіті Surefire** | **39** | **30** | **9** | **0** | **0** | Усі 9 падінь — очікувані дефекти модуля v1 |

---

## 2. Список дефектів модуля v1, виявлених автотестами

Усі 9 падінь (`Failures`) відповідають закладеним дефектам бізнес-логіки та оформлені як звіти в GitHub Issues (знайдено 6 унікальних дефектів):

1. **`LeaveCalculatorTest#calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour(int, int)[1]`** (13 міс.)
   * **Результат:** `Failure` (очікувалося `24`, повернуто `26`)
   * **Дефект:** `[BUG-BL10-1]` (`#3`) Відсутність обмеження річного ліміту відпустки при нарахуванні

2. **`LeaveCalculatorTest#calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour(int, int)[2]`** (15 міс.)
   * **Результат:** `Failure` (очікувалося `24`, повернуто `30`)
   * **Дефект:** `[BUG-BL10-1]` (`#3`) Відсутність обмеження річного ліміту відпустки при нарахуванні

3. **`LeaveCalculatorTest#durationDays_standardWorkWeek_returnsFiveDays`**
   * **Результат:** `Failure` (очікувалося `5`, повернуто `4`)
   * **Дефект:** `[BUG-BL30-1]` (`#4`) Метод `durationDays` не враховує останній день відпустки

4. **`LeaveCalculatorTest#durationDays_sameDay_returnsOneDay`**
   * **Результат:** `Failure` (очікувалося `1`, повернуто `0`)
   * **Дефект:** `[BUG-BL30-1]` (`#4`) Метод `durationDays` не враховує останній день відпустки

5. **`PayrollCalculatorTest#net_standardGross_returnsSeventySevenPercent`**
   * **Результат:** `Failure` (очікувалося `7700.00`, повернуто `7790.00`)
   * **Дефект:** `[BUG-BL50-1]` (`#7`) Помилка у розрахунку військового збору

6. **`PayrollCalculatorTest#net_fractionalAmount_roundsHalfUpToTwoDecimals`**
   * **Результат:** `Failure` (очікувалося `8.09` / `7.72`, повернуто `8.18` / `7.81`)
   * **Дефект:** `[BUG-BL50-1]` (`#7`) Помилка у розрахунку військового збору

7. **`PayrollCalculatorTest#hourlyRate_standardAndBoundarySalaries_roundsCorrectly`**
   * **Результат:** `Failure` (очікувалося `148.81`, повернуто `148.80`)
   * **Дефект:** `[BUG-BL60-1]` (`#9`) Метод `hourlyRate` використовує `RoundingMode.DOWN` замість `HALF_UP`

8. **`EmployeeValidatorTest#isValidTaxId_boundaryLengthsAndNonDigits_validated`**
   * **Результат:** `Failure` (код з 9 цифр повернув `true`)
   * **Дефект:** `[BUG-BL80-1]` (`#8`) Метод `isValidTaxId` вважає валідним РНОКПП довжиною менше 10 цифр

9. **`EmployeeValidatorTest#validate_underageEmployee_returnsAgeError`**
   * **Результат:** `Failure` (не зафіксовано помилку `AGE` для працівника < 16 років)
   * **Дефект:** `[BUG-BL80-2]` (`#10`) Метод `isOldEnough` не враховує день народження, а лише різницю років

---

## 3. Консольний підсумок Maven Surefire (юніт-тести)

```text
[INFO] --- surefire:3.2.5:test (default-test) @ qa-starter ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running ua.kpi.tzyapz.starter.CalculatorTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.238 s -- in ua.kpi.tzyapz.starter.CalculatorTest
[INFO] Running ua.kpi.tzyapz.personal.PayrollCalculatorTest
[ERROR] Tests run: 7, Failures: 3, Errors: 0, Skipped: 0, Time elapsed: 0.131 s <<< FAILURE! -- in ua.kpi.tzyapz.personal.PayrollCalculatorTest
[ERROR] ua.kpi.tzyapz.personal.PayrollCalculatorTest.net_standardGross_returnsSeventySevenPercent -- Time elapsed: 0.010 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <7700.00> but was: <7790.00>
        at ua.kpi.tzyapz.personal.PayrollCalculatorTest.net_standardGross_returnsSeventySevenPercent(PayrollCalculatorTest.java:17)

[ERROR] ua.kpi.tzyapz.personal.PayrollCalculatorTest.hourlyRate_standardAndBoundarySalaries_roundsCorrectly -- Time elapsed: 0.003 s <<< FAILURE!
org.opentest4j.AssertionFailedError: Для окладу 25000 ставка має округлюватися вгору до 148.81 ==> expected: <148.81> but was: <148.80>
        at ua.kpi.tzyapz.personal.PayrollCalculatorTest.hourlyRate_standardAndBoundarySalaries_roundsCorrectly(PayrollCalculatorTest.java:50)

[ERROR] ua.kpi.tzyapz.personal.PayrollCalculatorTest.net_fractionalAmount_roundsHalfUpToTwoDecimals -- Time elapsed: 0.006 s <<< FAILURE!
org.opentest4j.MultipleFailuresError: 
Multiple Failures (2 failures)
        org.opentest4j.AssertionFailedError: expected: <8.09> but was: <8.18>
        org.opentest4j.AssertionFailedError: expected: <7.72> but was: <7.81>
        at ua.kpi.tzyapz.personal.PayrollCalculatorTest.net_fractionalAmount_roundsHalfUpToTwoDecimals(PayrollCalculatorTest.java:24)

[INFO] Running ua.kpi.tzyapz.personal.EmployeeValidatorTest
[ERROR] Tests run: 6, Failures: 2, Errors: 0, Skipped: 0, Time elapsed: 0.075 s <<< FAILURE! -- in ua.kpi.tzyapz.personal.EmployeeValidatorTest
[ERROR] ua.kpi.tzyapz.personal.EmployeeValidatorTest.validate_underageEmployee_returnsAgeError -- Time elapsed: 0.010 s <<< FAILURE!
org.opentest4j.AssertionFailedError: Має бути зафіксована помилка AGE, оскільки повних 16 років ще немає ==> expected: <true> but was: <false>
        at ua.kpi.tzyapz.personal.EmployeeValidatorTest.validate_underageEmployee_returnsAgeError(EmployeeValidatorTest.java:69)

[ERROR] ua.kpi.tzyapz.personal.EmployeeValidatorTest.isValidTaxId_boundaryLengthsAndNonDigits_validated -- Time elapsed: 0.002 s <<< FAILURE!
org.opentest4j.AssertionFailedError: Код з 9 цифр повинен відхилятися ==> expected: <false> but was: <true>
        at ua.kpi.tzyapz.personal.EmployeeValidatorTest.isValidTaxId_boundaryLengthsAndNonDigits_validated(EmployeeValidatorTest.java:41)

[INFO] Running ua.kpi.tzyapz.personal.LeaveCalculatorTest
[ERROR] Tests run: 19, Failures: 4, Errors: 0, Skipped: 0, Time elapsed: 0.097 s <<< FAILURE! -- in ua.kpi.tzyapz.personal.LeaveCalculatorTest
[ERROR] ua.kpi.tzyapz.personal.LeaveCalculatorTest.durationDays_standardWorkWeek_returnsFiveDays -- Time elapsed: 0.005 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <5> but was: <4>
        at ua.kpi.tzyapz.personal.LeaveCalculatorTest.durationDays_standardWorkWeek_returnsFiveDays(LeaveCalculatorTest.java:86)

[ERROR] ua.kpi.tzyapz.personal.LeaveCalculatorTest.durationDays_sameDay_returnsOneDay -- Time elapsed: 0.001 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <1> but was: <0>
        at ua.kpi.tzyapz.personal.LeaveCalculatorTest.durationDays_sameDay_returnsOneDay(LeaveCalculatorTest.java:104)

[ERROR] ua.kpi.tzyapz.personal.LeaveCalculatorTest.calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour(int, int)[1] -- Time elapsed: 0.004 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <24> but was: <26>
        at ua.kpi.tzyapz.personal.LeaveCalculatorTest.calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour(LeaveCalculatorTest.java:43)

[ERROR] ua.kpi.tzyapz.personal.LeaveCalculatorTest.calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour(int, int)[2] -- Time elapsed: 0.002 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <24> but was: <30>
        at ua.kpi.tzyapz.personal.LeaveCalculatorTest.calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour(LeaveCalculatorTest.java:43)

[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Failures: 
[ERROR]   EmployeeValidatorTest.isValidTaxId_boundaryLengthsAndNonDigits_validated:41 Код з 9 цифр повинен відхилятися ==> expected: <false> but was: <true>
[ERROR]   EmployeeValidatorTest.validate_underageEmployee_returnsAgeError:69 Має бути зафіксована помилка AGE, оскільки повних 16 років ще немає ==> expected: <true> but was: <false>
[ERROR]   LeaveCalculatorTest.calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour:43 expected: <24> but was: <26>
[ERROR]   LeaveCalculatorTest.calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour:43 expected: <24> but was: <30>
[ERROR]   LeaveCalculatorTest.durationDays_sameDay_returnsOneDay:104 expected: <1> but was: <0>
[ERROR]   LeaveCalculatorTest.durationDays_standardWorkWeek_returnsFiveDays:86 expected: <5> but was: <4>
[ERROR]   PayrollCalculatorTest.hourlyRate_standardAndBoundarySalaries_roundsCorrectly:50 Для окладу 25000 ставка має округлюватися вгору до 148.81 ==> expected: <148.81> but was: <148.80>
[ERROR]   PayrollCalculatorTest.net_fractionalAmount_roundsHalfUpToTwoDecimals:24 Multiple Failures (2 failures)
        org.opentest4j.AssertionFailedError: expected: <8.09> but was: <8.18>
        org.opentest4j.AssertionFailedError: expected: <7.72> but was: <7.81>
[ERROR]   PayrollCalculatorTest.net_standardGross_returnsSeventySevenPercent:17 expected: <7700.00> but was: <7790.00>
[INFO] 
[ERROR] Tests run: 39, Failures: 9, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[ERROR] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  5.860 s
[INFO] Finished at: 2026-12-05T23:19:30Z
[INFO] ------------------------------------------------------------------------
```

---

## 4. Підсумок і консольний лог UI-тестів (`OrangeHrmUiTest`, `@Tag("ui")`)

| Набір тестів | Tests run | Passed | Failures | Errors | Skipped | Коментар |
| :--- | :---: | :---: | :---: | :---: | :---: | :--- |
| **`OrangeHrmUiTest`** (`TC-01` … `TC-08`) | **8** | **8** | **0** | **0** | **0** | Усі 8 UI-сценаріїв успішно проходять у headless Chrome |

```text
[INFO] --- surefire:3.2.5:test (default-test) @ qa-starter ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running ua.kpi.tzyapz.personal.ui.OrangeHrmUiTest
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 54.27 s -- in ua.kpi.tzyapz.personal.ui.OrangeHrmUiTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  57.918 s
[INFO] Finished at: 2026-12-05T23:20:33Z
[INFO] ------------------------------------------------------------------------
```
