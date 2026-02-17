import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.set.Set;

/**
 * JUnit test fixture for {@code Set<String>}'s constructor and kernel methods.
 *
 * @author Put your name here
 *
 */
public abstract class SetTest {

    /**
     * Invokes the appropriate {@code Set} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new set
     * @ensures constructorTest = {}
     */
    protected abstract Set<String> constructorTest();

    /**
     * Invokes the appropriate {@code Set} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new set
     * @ensures constructorRef = {}
     */
    protected abstract Set<String> constructorRef();

    /**
     * Creates and returns a {@code Set<String>} of the implementation under
     * test type with the given entries.
     *
     * @param args
     *            the entries for the set
     * @return the constructed set
     * @requires [every entry in args is unique]
     * @ensures createFromArgsTest = [entries in args]
     */
    private Set<String> createFromArgsTest(String... args) {
        Set<String> set = this.constructorTest();
        for (String s : args) {
            assert !set.contains(
                    s) : "Violation of: every entry in args is unique";
            set.add(s);
        }
        return set;
    }

    /**
     * Creates and returns a {@code Set<String>} of the reference implementation
     * type with the given entries.
     *
     * @param args
     *            the entries for the set
     * @return the constructed set
     * @requires [every entry in args is unique]
     * @ensures createFromArgsRef = [entries in args]
     */
    private Set<String> createFromArgsRef(String... args) {
        Set<String> set = this.constructorRef();
        for (String s : args) {
            assert !set.contains(
                    s) : "Violation of: every entry in args is unique";
            set.add(s);
        }
        return set;
    }

    /**
     * Test case for the constructor.
     */
    @Test
    public final void testConstructor() {
        Set<String> test = this.constructorTest();
        Set<String> testExpected = this.constructorRef();
        assertEquals(test, testExpected);
    }

    // add method

    /**
     * Boundary case for add on a set that is empty.
     */
    @Test
    public final void testAddEmptySet() {
        Set<String> test = this.createFromArgsTest();
        Set<String> testExpected = this.createFromArgsRef("1");
        test.add("1");
        assertEquals(test, testExpected);
    }

    /**
     * Routine case for add on a set that is not empty.
     */
    @Test
    public final void testAddSet() {
        Set<String> test = this.createFromArgsTest("2", "3", "4", "5");
        Set<String> testExpected = this.createFromArgsRef("1", "2", "3", "4",
                "5");
        test.add("1");
        assertEquals(test, testExpected);
    }

    // remove Method

    /**
     * Boundary case for remove on a set that will be empty after the call.
     */
    @Test
    public final void testRemoveEmptySet() {
        Set<String> test = this.createFromArgsTest("1");
        Set<String> testExpected = this.createFromArgsRef();
        String removed = test.remove("1");
        assertEquals(removed, "1");
        assertEquals(test, testExpected);
    }

    /**
     * Routine case for remove on a set that is not empty.
     */
    @Test
    public final void testRemoveSet() {
        Set<String> test = this.createFromArgsTest("1", "2", "3", "4", "5");
        Set<String> testExpected = this.createFromArgsRef("2", "3", "4", "5");
        String removed = test.remove("1");
        assertEquals(removed, "1");
        assertEquals(test, testExpected);
    }

    //removeAny Method

    /**
     * Boundary case for removeAny on a set that will be empty after the call.
     */

    @Test
    public final void testRemoveAnyNonEmptySet() {
        Set<String> test = this.createFromArgsTest("1");
        Set<String> testExpected = this.createFromArgsRef("1");

        String removed = test.removeAny();

        assertTrue(testExpected.contains(removed));

        testExpected.remove(removed);

        assertEquals(test, testExpected);
    }

    /**
     * Routine case for removeAny on a set that is not empty.
     */
    @Test
    public final void testRemoveAnySet() {
        Set<String> test = this.createFromArgsTest("1", "2", "3", "4", "5");
        Set<String> testExpected = this.createFromArgsRef("1", "2", "3", "4",
                "5");

        String removed = test.removeAny();

        assertTrue(testExpected.contains(removed));

        testExpected.remove(removed);

        assertEquals(test, testExpected);
    }

    // contains Method

    /**
     * Boundary case for contains on a set that doesn't contain a value.
     */
    @Test
    public final void testContainsFalse() {
        Set<String> test = this.createFromArgsTest("1", "2", "3", "4", "5");
        Set<String> testExpected = this.createFromArgsRef("1", "2", "3", "4",
                "5");
        boolean contains = test.contains("73");
        assertEquals(contains, false);
        assertEquals(test, testExpected);
    }

    /**
     * Routine case for contains on a set that does contain a value.
     */
    @Test
    public final void testContainsTrue() {
        Set<String> test = this.createFromArgsTest("1", "2", "3", "4", "5");
        Set<String> testExpected = this.createFromArgsRef("1", "2", "3", "4",
                "5");
        boolean contains = test.contains("3");
        assertEquals(contains, true);
        assertEquals(test, testExpected);
    }

    /**
     * Boundary case for contains on a set with 1 value that doesn't contain a
     * value.
     */
    @Test
    public final void testContainsFalseOneValue() {
        Set<String> test = this.createFromArgsTest("1");
        Set<String> testExpected = this.createFromArgsRef("1");
        boolean contains = test.contains("73");
        assertEquals(contains, false);
        assertEquals(test, testExpected);
    }

    /**
     * Boundrary case for contains on a set with 1 value that does contain a
     * value.
     */
    @Test
    public final void testContainsTrueOneValue() {
        Set<String> test = this.createFromArgsTest("1");
        Set<String> testExpected = this.createFromArgsRef("1");
        boolean contains = test.contains("1");
        assertEquals(contains, true);
        assertEquals(test, testExpected);
    }

    /**
     * Boundary case for contains on an empty set.
     */
    @Test
    public final void testContainsEmptySet() {

        Set<String> test = this.createFromArgsTest();
        Set<String> testExpected = this.createFromArgsRef();

        boolean contains = test.contains("1");

        assertEquals(contains, false);
        assertEquals(test, testExpected);
    }

    // size Method

    /**
     * Boundary case for size on a set that is empty.
     */
    @Test
    public final void testSizeEmptySet() {
        Set<String> test = this.createFromArgsTest();
        Set<String> testExpected = this.createFromArgsRef();
        assertEquals(test.size(), testExpected.size());
    }

    /**
     * Routine case for size on a set that is not empty.
     */
    @Test
    public final void testSizeSet() {
        Set<String> test = this.createFromArgsTest("1,", "2", "3", "4", "5");
        Set<String> testExpected = this.createFromArgsRef("1", "2", "3", "4",
                "5");
        assertEquals(test.size(), testExpected.size());
    }
}
