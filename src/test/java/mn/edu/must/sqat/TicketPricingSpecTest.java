package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** Javadoc болон test-design.md-ийн зааг, хослолууд. */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "{index}: basePrice({0}) = {1}")
    @CsvSource({
        "0, 0", "1, 0", "4, 0", "5, 0",
        "6, 5000", "7, 5000", "16, 5000", "17, 5000",
        "18, 10000", "19, 10000", "63, 10000", "64, 10000",
        "65, 4000", "66, 4000", "119, 4000", "120, 4000"
    })
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @ParameterizedTest
    @ValueSource(ints = {-2147483648, -1, 121, 2147483647})
    void basePriceRejectsInvalidAge(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age));
    }

    @ParameterizedTest(name = "{index}: weekend={0}, group={1}, price={2}")
    @CsvSource({
        "false, 1, 10000", "false, 9, 10000", "false, 10, 8500",
        "false, 11, 8500", "false, 2147483647, 8500",
        "true, 1, 12000", "true, 9, 12000", "true, 10, 10200",
        "true, 11, 10200", "true, 2147483647, 10200"
    })
    void adultPriceAtGroupBoundaries(boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(30, weekend, groupSize));
    }

    @ParameterizedTest
    @ValueSource(ints = {-2147483648, -1, 0})
    void finalPriceRejectsInvalidGroup(int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(30, false, groupSize));
    }

    @ParameterizedTest
    @ValueSource(ints = {-2147483648, -1, 121, 2147483647})
    void finalPriceRejectsInvalidAge(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(age, false, 1));
    }

    @ParameterizedTest(name = "{index}: age={0}, weekend={1}, group={2}, price={3}")
    @CsvSource({
        "3, false, 9, 0", "3, false, 10, 0", "3, true, 9, 0", "3, true, 10, 0",
        "12, false, 9, 5000", "12, false, 10, 4250", "12, true, 9, 6000", "12, true, 10, 5100",
        "30, false, 9, 10000", "30, false, 10, 8500", "30, true, 9, 12000", "30, true, 10, 10200",
        "70, false, 9, 4000", "70, false, 10, 3400", "70, true, 9, 4800", "70, true, 10, 4080"
    })
    void finalPriceCombinesAgeWeekendAndGroup(int age, boolean weekend, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, groupSize));
    }
}
