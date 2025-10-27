package by.bogdanov.JUnit;

import by.bogdanov.JUnit.model.Calculator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class JUnitApplicationTests {
    // оздаем статическое поле
    private static Calculator calculator;

    @BeforeAll // использовать перед каждым тестом
    static void setUp(){
        calculator = new Calculator();
        System.out.println("Создан калькулятор");
    }

	@Test // аннотация для тестов
    @DisplayName("Провекра сложения") // аннотация для чего этот тест
    // @Disabled аннотация, которая отключает тест
	void testAdd() {
        // Calculator calculator = new Calculator(); эта строчка не нужна, т.к. создали метод, который создает calculator перед каждым тестом
        int result = calculator.add(2, 3);
        assertEquals(5, result);
	}

    @Test // аннотация для тестов
    @DisplayName("Провекра вычитания") // аннотация для чего этот тест
    void testSubstruct(){
        int result = calculator.substruct(10, 2);
        assertEquals(8, result);
    }

    @Test // аннотация для тестов
    @DisplayName("Провекра умножения") // аннотация для чего этот тест
    void testMultiplied(){
        int result = calculator.multipliedResult(2, 2);
        assertEquals(4, result);
    }

    @Test // аннотация для тестов
    @DisplayName("Провекра деления") // аннотация для чего этот тест
    void testDivided(){
        assertEquals(2, calculator.dividedResult(6, 3));
        assertThrows(ArithmeticException.class, () -> calculator.dividedResult(3, 0),
                "Деление на 0 должно вызвать исключение"); // исключение

    }

    @Test
    @DisplayName("Проверка на положительных чисел")
    void testIsPositive(){
        assertTrue(calculator.isPositive(5));
        assertFalse(calculator.isPositive(-9));
        assertFalse(calculator.isPositive(0));
    }

    @Test
    @DisplayName("Проверка на нечетность")
    void testIsOdd(){
        assertFalse(calculator.isOdd(10));
        assertFalse(calculator.isOdd(-10));
        assertFalse(calculator.isOdd(0));
        assertTrue(calculator.isOdd(1));
    }

    @ParameterizedTest // чтобы тест проверял параметры из @ValueSource
    @ValueSource(ints = {1, 3, 5, 7, 9})
    void testIsOdd2(int num) {
        assertTrue(calculator.isOdd(num));
    }

    @ParameterizedTest // чтобы тест проверял параметры из @ValueSource
    @CsvSource({
            "3, 4, 12",
            "2, 8, 16",
            "3, 5, 15",
            "-3, 5, -15"
    })
    void testMultiplied2(int a, int b, int expected){
        assertEquals(expected, calculator.multipliedResult(a, b));
    }

    @ParameterizedTest // чтобы тест проверял параметры из @ValueSource
    @CsvSource({
            "4, -1, 0",
            "2, 2, 4",
            "2, 3, 8",
            "2, 0, 1"
    })
    void testPower(int a, int b, int expected){
        assertEquals(expected, calculator.power(a, b));
    }


}
