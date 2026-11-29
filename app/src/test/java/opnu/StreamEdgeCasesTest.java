package opnu;

import org.junit.jupiter.api.Test;
import ua.opnu.EasyTasks;
import ua.opnu.HardTasks;
import ua.opnu.util.DataProvider;
import ua.opnu.util.Product;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StreamEdgeCasesTest {
    private final EasyTasks easy = new EasyTasks();

    @Test
    void no9AlsoRemovesNegativeNumbersEndingInNine() {
        assertEquals(List.of(-20, Integer.MIN_VALUE, 0),
                easy.no9(List.of(-9, -19, -20, Integer.MIN_VALUE, 0, 19)));
    }

    @Test
    void refinedStringsKeepsOrderForEqualLengthsAndDoesNotChangeInput() {
        List<String> input = new ArrayList<>(List.of("aa", "bb", "aa", "", "ccc"));
        assertEquals(List.of("ccc", "aa", "bb", ""), easy.refinedStrings(input));
        assertEquals(List.of("aa", "bb", "aa", "", "ccc"), input);
    }

    @Test
    void doublingReturnsSeparateList() {
        List<Integer> input = new ArrayList<>(List.of(0, -2, 3));
        List<Integer> result = easy.doubling(input);
        assertEquals(List.of(0, -4, 6), result);
        assertEquals(List.of(0, -2, 3), input);
        assertNotSame(input, result);
    }

    @Test
    void bookQueriesHandleEmptyCategory() {
        List<Product> original = new ArrayList<>(DataProvider.products);
        try {
            DataProvider.products.removeIf(p -> p.getCategory().equals("Books"));
            HardTasks hard = new HardTasks();
            assertTrue(hard.getCheapestBook().isEmpty());
            assertTrue(hard.getBooksWithPrice().isEmpty());
            assertEquals(0, hard.getBooksStats().getCount());
            assertEquals(0.0, hard.getBooksStats().getSum());
        } finally {
            DataProvider.products.clear();
            DataProvider.products.addAll(original);
        }
    }
}
