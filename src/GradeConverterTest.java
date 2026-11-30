import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class GradeConverterTest {
    private GradeConverter converter;

    @Before
    public void setUp() {
        converter = new GradeConverter();
    }

    @Test
    public void testConvert1() {
        assertEquals("A", converter.convert(100));
    }

    @Test
    public void testConvert2() {
        assertEquals("A", converter.convert(90));
    }
}