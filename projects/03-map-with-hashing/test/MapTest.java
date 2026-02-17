import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.map.Map;

/**
 * JUnit test fixture for {@code Map<String, String>}'s constructor and kernel
 * methods.
 *
 * @author Put your name here
 *
 */
public abstract class MapTest {

    /**
     * Invokes the appropriate {@code Map} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new map
     * @ensures constructorTest = {}
     */
    protected abstract Map<String, String> constructorTest();

    /**
     * Invokes the appropriate {@code Map} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new map
     * @ensures constructorRef = {}
     */
    protected abstract Map<String, String> constructorRef();

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the implementation
     * under test type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsTest = [pairs in args]
     */
    private Map<String, String> createFromArgsTest(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i]) : ""
                    + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the reference
     * implementation type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsRef = [pairs in args]
     */
    private Map<String, String> createFromArgsRef(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i]) : ""
                    + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    // TODO - add test cases for constructor, add, remove, removeAny, value,
    // hasKey, and size

    /**
     * Tests for nonaargconstructor.
     */
    @Test
    public void noArgConstructorTest() {

        Map<String, String> map = this.constructorTest();
        Map<String, String> mapExpected = this.constructorRef();

        assertEquals(map, mapExpected);
    }

    /**
     * Tests add on an empty map.
     */
    @Test
    public void testAddWhenEmpty() {

        Map<String, String> map = this.createFromArgsTest();
        Map<String, String> mapExpected = this.createFromArgsRef("A", "2");

        map.add("A", "2");

        assertEquals(map, mapExpected);
    }

    /**
     * Tests adding a single pair.
     */
    @Test
    public void testAddWhenNotEmpty() {

        Map<String, String> map = this.createFromArgsTest("A", "3", "B", "4");
        Map<String, String> mapExpected = this.createFromArgsRef("A", "3", "B",
                "4", "C", "5");

        map.add("C", "5");

        assertEquals(map, mapExpected);
    }

    /**
     * Tests adding multiple pairs.
     */
    @Test
    public void testAddWhenNotMultiple() {

        Map<String, String> map = this.createFromArgsTest("B", "3");
        Map<String, String> mapExpected = this.createFromArgsRef("A", "2", "B",
                "3", "C", "5");

        map.add("C", "5");
        map.add("A", "2");

        assertEquals(map, mapExpected);
    }

    /**
     * Tests remove on a map that will end up empty.
     */
    @Test
    public void testRemoveEmpty() {

        Map<String, String> map = this.createFromArgsTest("C", "2");
        Map<String, String> mapExpected = this.createFromArgsRef();

        map.remove("C");

        assertEquals(map, mapExpected);
    }

    /**
     * Tests remove with a single pair.
     */
    @Test
    public void testRemoveNonEmpty() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");
        Map<String, String> mapExpected = this.createFromArgsRef("A", "1", "B",
                "2");

        map.remove("C");

        assertEquals(map, mapExpected);
    }

    /**
     * Tests remove with multiple pairs.
     */
    @Test
    public void testRemoveNonEmptyMultiple() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");
        Map<String, String> mapExpected = this.createFromArgsRef("B", "2");

        map.remove("C");
        map.remove("B");

        assertEquals(map, mapExpected);
    }

    /**
     * Tests removeAny.
     */
    @Test
    public void testRemoveAny() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");
        Map<String, String> mapExpected = this.createFromArgsRef("A", "1", "B",
                "2", "C", "3");

        Map.Pair<String, String> test = map.removeAny();

        assertTrue(mapExpected.hasKey(test.key()));

        mapExpected.remove(test.key());

        assertEquals(map, mapExpected);

    }

    /**
     * Tests removeAny with zero values left afterwards.
     */
    @Test
    public void testRemoveAny() {

        Map<String, String> map = this.createFromArgsTest("A", "1");
        Map<String, String> mapExpected = this.createFromArgsRef("A", "1");

        Map.Pair<String, String> test = map.removeAny();

        assertTrue(mapExpected.hasKey(test.key()));

        mapExpected.remove(test.key());

        assertEquals(map, mapExpected);

    }

    /**
     * Tests value with a single pair.
     */
    @Test
    public void testValueSingle() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");

        String testValue = map.value("A");
        String expectedValue = "1";

        assertEquals(testValue, expectedValue);
    }

    /**
     * Tests value with multiple pairs.
     */
    @Test
    public void testValueMultiple() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");

        String testValue1 = map.value("A");
        String expectedValue1 = "1";
        String testValue2 = map.value("C");
        String expectedValue2 = "3";

        assertEquals(testValue1, expectedValue1);
        assertEquals(testValue2, expectedValue2);
    }

    /**
     * Tests hasKey on a empty map.
     */
    @Test
    public void testHasKeySingleTrue() {

        Map<String, String> map = this.createFromArgsTest();

        boolean hasKey = map.hasKey("A");

        assertTrue(!hasKey);
    }

    /**
     * Tests hasKey on a single key when true.
     */
    @Test
    public void testHasKeySingleTrue() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");

        boolean hasKey = map.hasKey("A");

        assertTrue(hasKey);
    }

    /**
     * Tests hasKey on multiple pairs when true.
     */
    @Test
    public void testHasKeyMultipleTrue() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");

        boolean hasKey1 = map.hasKey("B");
        boolean hasKey2 = map.hasKey("C");

        assertTrue(hasKey1);
        assertTrue(hasKey2);
    }

    /**
     * Tests hasKey on a single pair when false.
     */
    @Test
    public void testHasKeySingleFalse() {

        Map<String, String> map = this.createFromArgsTest("W", "1", "B", "2",
                "C", "3");

        boolean hasKey = map.hasKey("A");

        assertTrue(!hasKey);
    }

    /**
     * Tests hasKey on multiple pairs when false.
     */
    @Test
    public void testHasKeyMultipleFalse() {

        Map<String, String> map = this.createFromArgsTest("W", "1", "X", "2",
                "Y", "3");

        boolean hasKey1 = map.hasKey("B");
        boolean hasKey2 = map.hasKey("C");

        assertTrue(!hasKey1);
        assertTrue(!hasKey2);
    }

    /**
     * Tests size on an empty map.
     */
    @Test
    public void testSizeEmpty() {

        Map<String, String> map = this.createFromArgsTest();

        int mapExpected = 0;

        assertEquals(map.size(), mapExpected);
    }

    /**
     * Tests size on a map with a single pair.
     */
    @Test
    public void testSizeSingle() {

        Map<String, String> map = this.createFromArgsTest("A", "1");

        int mapExpected = 1;

        assertEquals(map.size(), mapExpected);
    }

    /**
     * Tests size on a map with multiple pairs.
     */
    @Test
    public void testSizeMultiple() {

        Map<String, String> map = this.createFromArgsTest("A", "1", "B", "2",
                "C", "3");
        final int three = 3;

        int expectedSize = three;

        assertEquals(map.size(), expectedSize);
    }

}
