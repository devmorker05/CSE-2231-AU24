import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.naturalnumber.NaturalNumber;

/**
 * JUnit test fixture for {@code NaturalNumber}'s constructors and kernel
 * methods.
 *
 * @author Steve
 * @author Dev
 *
 */
public abstract class NaturalNumberTest {

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new number
     * @ensures constructorTest = 0
     */
    protected abstract NaturalNumber constructorTest();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorTest = i
     */
    protected abstract NaturalNumber constructorTest(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorTest)
     */
    protected abstract NaturalNumber constructorTest(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * implementation under test and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorTest = n
     */
    protected abstract NaturalNumber constructorTest(NaturalNumber n);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @return the new number
     * @ensures constructorRef = 0
     */
    protected abstract NaturalNumber constructorRef();

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param i
     *            {@code int} to initialize from
     * @return the new number
     * @requires i >= 0
     * @ensures constructorRef = i
     */
    protected abstract NaturalNumber constructorRef(int i);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param s
     *            {@code String} to initialize from
     * @return the new number
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures s = TO_STRING(constructorRef)
     */
    protected abstract NaturalNumber constructorRef(String s);

    /**
     * Invokes the appropriate {@code NaturalNumber} constructor for the
     * reference implementation and returns the result.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     * @return the new number
     * @ensures constructorRef = n
     */
    protected abstract NaturalNumber constructorRef(NaturalNumber n);

    // TODO - add test cases for four constructors, multiplyBy10, divideBy10, isZero

    /**
     * Tests to see if it is an empty constructor.
     */
    @Test
    public void testConstructorIsEmpty() {

        NaturalNumber n = this.constructorTest();
        NaturalNumber expected = this.constructorRef();

        assertEquals(n, expected);
    }

    /**
     * Tests constructor with positive int.
     */
    @Test
    public void testConstructorIntIsPositive() {

        int i = 1;
        NaturalNumber n = this.constructorTest(i);
        NaturalNumber expected = this.constructorRef(i);

        assertEquals(n, expected);
    }

    /**
     * Tests constructor with zero.
     */
    @Test
    public void testConstructorIntIsZero() {

        int i = 0;
        NaturalNumber n = this.constructorTest(i);
        NaturalNumber expected = this.constructorRef(i);

        assertEquals(n, expected);
    }

    /**
     * Tests constructor with a maximum value.
     */
    @Test
    public void testConstructorIntMax() {
        int max = Integer.MAX_VALUE;
        NaturalNumber n = this.constructorTest(max);
        NaturalNumber expected = this.constructorRef(max);
        assertEquals(n, expected);
    }

    /**
     * Tests constructor with string values.
     */
    @Test
    public void testConstructorString() {
        String s = "1231";
        NaturalNumber n = this.constructorTest(s);
        NaturalNumber expected = this.constructorRef(s);
        assertEquals(n, expected);
    }

    /**
     * Test constructor with an empty String.
     */
    @Test
    public void testConstructorStringIsEmpty() {
        String s = "0";
        NaturalNumber n = this.constructorTest(s);
        NaturalNumber expected = this.constructorRef(s);
        assertEquals(n, expected);
    }

    /**
     * Tests constructor with natural numbers.
     */
    @Test
    public void testConstructorNN() {
        String s = "12241";

        NaturalNumber n = this.constructorTest(s);
        NaturalNumber expected = this.constructorRef(s);
        assertEquals(n, expected);

    }

    /**
     * Tests constructor with zero natural number.
     */
    @Test
    public void testConstructorNNZero() {

        String s = "0";

        //test natural number constructors
        NaturalNumber n = this.constructorTest(s);
        NaturalNumber expected = this.constructorRef(s);

        assertEquals(n, expected);

    }

    /**
     * multiplyBy10
     */

    // Zero Value

    /**
     * Test for multiplyBy10 on a zero value by a zero value.
     */
    @Test
    public final void testMultiplyBy10Zero() {
        //create instance
        NaturalNumber value = this.constructorTest();
        NaturalNumber valueExpected = this.constructorRef();
        value.multiplyBy10(0);
        assertEquals(value, valueExpected);
    }

    /**
     * Test for multiplyBy10 on a zero value by a nonzero value.
     */
    @Test
    public final void testMultiplyBy10ZeroNonzero() {
        NaturalNumber value = this.constructorTest();
        NaturalNumber valueExpected = this.constructorRef(1);
        value.multiplyBy10(1);
        assertEquals(value, valueExpected);
    }

    // One digit
    /**
     * Test for multiplyBy10 on a value with 1 digit by a zero value.
     */
    @Test
    public final void testMultiplyBy10OneDigit() {
        //avoid magic numbers
        final int three = 3;
        final int thirty = 30;
        NaturalNumber value = this.constructorTest(three);
        NaturalNumber valueExpected = this.constructorRef(thirty);
        value.multiplyBy10(0);
        assertEquals(value, valueExpected);
    }

    /**
     * routine Test for multiplyBy10 on a value with 1 digit by a nonzero value.
     */
    @Test
    public final void testMultiplyBy10OneDigitNonzero() {
        final int seven = 7;
        final int seventySeven = 77;
        NaturalNumber value = this.constructorTest(seven);
        NaturalNumber valueExpected = this.constructorRef(seventySeven);
        value.multiplyBy10(seven);
        assertEquals(value, valueExpected);
    }

    // Multiple Digits

    /**
     * Test for multiplyBy10 on a value with multiple digits by a zero value.
     */
    @Test
    public final void testMultiplyBy10MultipleDigits() {
        final int oneTwoThree = 123;
        final int oneTwoThreeZero = 1230;
        NaturalNumber value = this.constructorTest(oneTwoThree);
        NaturalNumber valueExpected = this.constructorRef(oneTwoThreeZero);
        value.multiplyBy10(0);
        assertEquals(value, valueExpected);
    }

    /**
     * routine Test for multiplyBy10 on a value with multiple digits by a
     * nonzero value.
     */
    @Test
    public final void testMultiplyBy10MultipleDigitsNonZero() {
        final int oneTwoThree = 123;
        final int oneTwoThreeZero = 1239;
        final int nine = 9;
        NaturalNumber value = this.constructorTest(oneTwoThree);
        NaturalNumber valueExpected = this.constructorRef(oneTwoThreeZero);
        value.multiplyBy10(nine);
        assertEquals(value, valueExpected);
    }

    /**
     * divideBy10
     */

    //Single Digit

    /**
     * Test for divideBy10 on a zero value with a zero remainder.
     */
    @Test
    public final void testDivideBy10Zero() {
        NaturalNumber value = this.constructorTest();
        NaturalNumber valueExpected = this.constructorRef();
        int remainder = 0;
        remainder = value.divideBy10();
        assertEquals(value, valueExpected);
        assertEquals(remainder, 0);
    }

    /**
     * routine Test for divideBy10 on a value with 1 digit with a nonzero
     * remainder.
     */
    @Test
    public final void testDivideBy10OneDigitNonzeroR() {
        final int seven = 7;
        NaturalNumber value = this.constructorTest(seven);
        NaturalNumber valueExpected = this.constructorRef();
        int remainder = 0;
        remainder = value.divideBy10();
        assertEquals(value, valueExpected);
        assertEquals(remainder, seven);
    }

    // Two Digits

    /**
     * Test for divideBy10 on a 2 digit value with a zero remainder.
     */
    @Test
    public final void testDivideBy10TwoDigitZeroR() {
        final int thirty = 30;
        final int three = 3;
        NaturalNumber value = this.constructorTest(thirty);
        NaturalNumber valueExpected = this.constructorRef(three);
        int remainder = 0;
        remainder = value.divideBy10();
        assertEquals(value, valueExpected);
        assertEquals(remainder, 0);
    }

    /**
     * routine Test for divideBy10 on a 2 digit value with a nonzero remainder.
     */
    @Test
    public final void testDivideBy10TwoDigitNonzeroR() {
        final int seventySeven = 77;
        final int seven = 7;
        NaturalNumber value = this.constructorTest(seventySeven);
        NaturalNumber valueExpected = this.constructorRef(seven);
        int remainder = 0;
        remainder = value.divideBy10();
        assertEquals(value, valueExpected);
        assertEquals(remainder, seven);
    }

    // Multiple Digits

    /**
     * Test for divideBy10 on multiple digit number with a zero remainder.
     */
    @Test
    public final void testDivideBy10MultipleDigitZeroR() {
        final int oneTwoThree = 123;
        final int oneTwoThreeZero = 1230;
        NaturalNumber value = this.constructorTest(oneTwoThreeZero);
        NaturalNumber valueExpected = this.constructorRef(oneTwoThree);
        int remainder = 0;
        remainder = value.divideBy10();
        assertEquals(value, valueExpected);
        assertEquals(remainder, 0);
    }

    /**
     * routine Test for divideBy10 on multiple digit number with a nonzero
     * remainder.
     */
    @Test
    public final void testDivideBy10MultipleDigitNonzeroR() {
        final int oneTwoThreeNine = 1239;
        final int oneTwoThree = 123;
        final int nine = 9;
        NaturalNumber value = this.constructorTest(oneTwoThreeNine);
        NaturalNumber valueExpected = this.constructorRef(oneTwoThree);
        int remainder = 0;
        remainder = value.divideBy10();
        assertEquals(value, valueExpected);
        assertEquals(remainder, nine);
    }

    /**
     * IsZero
     */

    // Default Constructor

    /**
     * Test for isZero when built by the default constructor and is True.
     */
    @Test
    public final void testIsZeroDefaultConstructorTrue() {
        NaturalNumber value = this.constructorTest();
        NaturalNumber valueExpected = this.constructorRef();
        boolean x = value.isZero();
        assertEquals(value, valueExpected);
        assertEquals(x, true);
    }

    // Int Constructor

    /**
     * Test for isZero when built by the int constructor and is True.
     */
    @Test
    public final void testIsZeroIntConstructorTrue() {
        NaturalNumber value = this.constructorTest(0);
        NaturalNumber valueExpected = this.constructorRef(0);
        boolean x = value.isZero();
        assertEquals(value, valueExpected);
        assertEquals(x, true);
    }

    /**
     * Test for isZero when built by the int constructor and is False.
     */
    @Test
    public final void testIsZeroIntConstructorFalse() {
        final int three = 3;
        NaturalNumber value = this.constructorTest(three);
        NaturalNumber valueExpected = this.constructorRef(three);
        boolean x = value.isZero();
        assertEquals(value, valueExpected);
        assertEquals(x, false);
    }
    // String Constructor

    /**
     * Test for isZero when built by the String constructor and is True.
     */
    @Test
    public final void testIsZeroStringConstructorTrue() {
        NaturalNumber value = this.constructorTest("0");
        NaturalNumber valueExpected = this.constructorRef("0");
        boolean x = value.isZero();
        assertEquals(value, valueExpected);
        assertEquals(x, true);
    }

    /**
     * Test for isZero when built by the String constructor and is False.
     */
    @Test
    public final void testIsZeroStringConstructorFalse() {
        NaturalNumber value = this.constructorTest("3");
        NaturalNumber valueExpected = this.constructorRef("3");
        boolean x = value.isZero();
        assertEquals(value, valueExpected);
        assertEquals(x, false);
    }
    // NN Constructor

    /**
     * Test for isZero when built by the NN constructor and is True.
     */
    @Test
    public final void testIsZeroNNConstructorTrue() {
        NaturalNumber tempValue = this.constructorTest(0);
        NaturalNumber tempValueExpected = this.constructorRef(0);
        NaturalNumber value = this.constructorTest(tempValue);
        NaturalNumber valueExpected = this.constructorRef(tempValueExpected);
        boolean x = value.isZero();
        assertEquals(value, valueExpected);
        assertEquals(x, true);
    }

    /**
     * Test for isZero when built by the NN constructor and is False.
     */
    @Test
    public final void testIsZeroNNConstructorFalse() {
        final int three = 3;
        //store temp value for false cases
        NaturalNumber tempValue = this.constructorTest(three);
        NaturalNumber tempValueExpected = this.constructorRef(three);
        NaturalNumber value = this.constructorTest(tempValue);
        NaturalNumber valueExpected = this.constructorRef(tempValueExpected);
        boolean x = value.isZero();
        assertEquals(value, valueExpected);
        assertEquals(x, false);
    }

}
