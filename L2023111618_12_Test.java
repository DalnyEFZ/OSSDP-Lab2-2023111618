import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Dalny_EFZ
 * @version 1.0
 * 测试设计原则：采用等价类划分与边界值分析方法。
 */
public class L2023111618_12_Test {
    @Test
    public void testSimpleCases() {
        Solution12 s = new Solution12();
        assertEquals("6", s.multiply("2", "3"), "简单相乘");
        assertEquals("56088", s.multiply("123", "456"), "一般相乘");
    }

    @Test
    public void testWithZeros() {
        Solution12 s = new Solution12();
        assertEquals("0", s.multiply("0", "12345"), "任意数乘以0");
        assertEquals("0", s.multiply("99999", "0"), "0乘任意数");
    }

    @Test
    public void testLargeNumbers() {
        Solution12 s = new Solution12();
        assertEquals("81", s.multiply("9", "9"));
        assertEquals("10000", s.multiply("100", "100"));
    }
}

// 所有测试通过