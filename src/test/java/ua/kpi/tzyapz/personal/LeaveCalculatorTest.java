package ua.kpi.tzyapz.personal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class LeaveCalculatorTest {

    private LeaveCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new LeaveCalculator();
    }


    // 1. Нарахування 2 дні за місяць у межах річного ліміту (0, 1, межа - 1, межа)
    @ParameterizedTest(name = "{0} міс. -> {1} дн.")
    @CsvSource({
        "0, 0",
        "1, 2",
        "11, 22",
        "12, 24"
    })
    @DisplayName("BL-10: Нарахування відпустки в межах річного ліміту (0, 1, 11, 12 місяців)")
    public void calculateLeave_WithinYearlyLimit_ReturnsExpectedDays(int monthsWorked, int expectedDays) {
        assertEquals(expectedDays, calc.accrued(monthsWorked));
    }

    // 2. Перевищення річного ліміту відпустки: максимум 24 дні (межа + 1 = 13 та 15 місяців)
    // BUG-BL10-1 (Issue #3): метод accrued() ігнорує ліміт MAX_ACCRUAL_PER_YEAR (24 дні) при monthsWorked > 12
    @ParameterizedTest(name = "{0} міс. -> очікується ліміт {1} дн.")
    @CsvSource({
        "13, 24",
        "15, 24"
    })
    @DisplayName("BL-10: Перевищення річного ліміту (13 і 15 місяців) обмежується 24 днями")
    public void calculateLeave_ExceedsYearlyLimit_ReturnsTwentyFour(int monthsWorked, int expectedDays) {
        assertEquals(expectedDays, calc.accrued(monthsWorked));
    }

    // 3. Від'ємна кількість місяців -> виняток
    @Test
    @DisplayName("BL-10: Від'ємна кількість відпрацьованих місяців (-1) -> IllegalArgumentException")
    public void calculateLeave_NegativeMonths_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calc.accrued(-1));
    }

    // 4. Перенесення невикористаних днів на межах ліміту 5 днів (0, межа - 1, межа, межа + 1, 10)
    @ParameterizedTest(name = "{0} невикористаних дн. -> переноситься {1} дн.")
    @CsvSource({
        "0, 0",
        "4, 4",
        "5, 5",
        "6, 5",
        "10, 5"
    })
    @DisplayName("BL-20: Перенесення невикористаних днів на межах ліміту 5 днів (0, 4, 5, 6, 10)")
    public void transferUnusedLeave_WithinAndExceedingLimit_ReturnsExpectedDays(int unusedDays, int expectedCarriedOver) {
        assertEquals(expectedCarriedOver, calc.carryOver(unusedDays));
    }

    // 5. Від'ємна кількість невикористаних днів -> виняток
    @Test
    @DisplayName("BL-20: Від'ємна кількість невикористаних днів (-1) -> IllegalArgumentException")
    public void transferUnusedLeave_NegativeDays_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calc.carryOver(-1));
    }





    
    // 1. Робочі дні між датами без вихідних (рядок 2 у таблиці)
    // BUG-BL30-1: метод durationDays не враховує кінцеву дату (повертає 4 замість 5)
    @Test
    @DisplayName("BL-30: Робочі дні між датами без вихідних (норма)")
    public void durationDays_standardWorkWeek_returnsFiveDays() {
        LocalDate start = LocalDate.of(2026, 9, 7); // Понеділок
        LocalDate end = LocalDate.of(2026, 9, 11);  // П'ятниця
        assertEquals(5, calc.durationDays(start, end));
    }

    // 2. Період включає суботу й неділю: вихідні відкидаються (рядок 3 у таблиці)
    @Test
    @DisplayName("BL-30: Період включає суботу й неділю (вихідні відкидаються)")
    public void durationDays_periodWithWeekend_excludesSaturdaySunday() {
        LocalDate start = LocalDate.of(2026, 9, 7);  // Понеділок
        LocalDate end = LocalDate.of(2026, 9, 13);   // Неділя
        assertEquals(5, calc.durationDays(start, end));
    }

    // 3. Граничне значення: один і той самий робочий день (рядок 4 у таблиці)
    // BUG-BL30-1: метод durationDays не враховує кінцеву дату (повертає 0 замість 1)
    @Test
    @DisplayName("BL-30: Граничне значення: один і той самий робочий день")
    public void durationDays_sameDay_returnsOneDay() {
        LocalDate sameDay = LocalDate.of(2026, 9, 9); // Середа
        assertEquals(1, calc.durationDays(sameDay, sameDay));
    }

    // 4. Граничне порушення порядку дат: початок пізніше кінця -> виняток (рядок 5 у таблиці)
    @Test
    @DisplayName("BL-30: Дата початку пізніша за дату завершення -> IllegalArgumentException")
    public void durationDays_startAfterEnd_throwsException() {
        LocalDate start = LocalDate.of(2026, 9, 8);
        LocalDate end = LocalDate.of(2026, 9, 7);
        assertThrows(IllegalArgumentException.class, () -> calc.durationDays(start, end));
    }

    // 5. Відсутня дата (null) -> виняток
    @Test
    @DisplayName("BL-30: Відсутня (null) дата початку або завершення -> IllegalArgumentException")
    public void durationDays_nullDates_throwsException() {
        LocalDate validDate = LocalDate.of(2026, 9, 7);
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> calc.durationDays(null, validDate)),
            () -> assertThrows(IllegalArgumentException.class, () -> calc.durationDays(validDate, null))
        );
    }





    // BL-40: Перевірка можливості заявки: тривалість <= баланс
    @Test
    void canRequest_durationWithinAndExceedingBalance_returnsExpected() {
        assertAll(
            () -> assertTrue(calc.canRequest(10, 5)),   // тривалість < баланс
            () -> assertTrue(calc.canRequest(5, 5)),    // граничне: тривалість == баланс
            () -> assertFalse(calc.canRequest(5, 6))    // тривалість > баланс
        );
    }
}
