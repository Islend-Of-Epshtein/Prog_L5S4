package Model;

import org.junit.Test;
import static org.junit.Assert.*;

public class OutConverterTest {

    @Test
    public void ec1_simpleAdd() {
        assertEquals(7.0, OutConverter.evaluate("3 4 +"), 0.0001);
    }

    @Test
    public void ec2_subtract() {
        assertEquals(7.0, OutConverter.evaluate("10 3 -"), 0.0001);
    }

    @Test
    public void ec3_multiply() {
        assertEquals(12.0, OutConverter.evaluate("3 4 *"), 0.0001);
    }

    @Test
    public void ec4_divide() {
        assertEquals(5.0, OutConverter.evaluate("10 2 /"), 0.0001);
    }

    @Test
    public void ec5_power() {
        assertEquals(8.0, OutConverter.evaluate("2 3 ^"), 0.0001);
    }

    @Test
    public void ec6_unaryMinus() {
        assertEquals(-5.0, OutConverter.evaluate("5 u-"), 0.0001);
    }

    @Test
    public void ec7_unaryPlus() {
        assertEquals(5.0, OutConverter.evaluate("5 u+"), 0.0001);
    }

    @Test
    public void ec8_multipleUnary() {
        assertEquals(5.0, OutConverter.evaluate("5 u- u-"), 0.0001);
    }

    @Test
    public void ec9_singleNumber() {
        assertEquals(42.0, OutConverter.evaluate("42"), 0.0001);
    }

    @Test
    public void ec10_complexExpression() {
        assertEquals(7.0, OutConverter.evaluate("1 2 3 * +"), 0.0001);
    }

    @Test
    public void ec11_powerZero() {
        assertEquals(1.0, OutConverter.evaluate("5 0 ^"), 0.0001);
    }

    @Test(expected = RuntimeException.class)
    public void ec12_missingOperandBinary() {
        OutConverter.evaluate("5 +");
    }

    @Test(expected = RuntimeException.class)
    public void ec13_extraOperands() {
        OutConverter.evaluate("1 2 3 +");
    }

    @Test(expected = RuntimeException.class)
    public void ec14_emptyInput() {
        OutConverter.evaluate("");
    }

    // ===================== Причинно-следственные связи =====================

    @Test(expected = RuntimeException.class)
    public void ce1_unknownToken() {
        OutConverter.evaluate("5 3 **");
    }

    @Test(expected = RuntimeException.class)
    public void ce2_notEnoughBinaryOperands() {
        OutConverter.evaluate("5 +");
    }

    @Test(expected = RuntimeException.class)
    public void ce3_notEnoughUnaryOperands() {
        OutConverter.evaluate("u-");
    }

    @Test(expected = RuntimeException.class)
    public void ce4_extraOperandsInStack() {
        OutConverter.evaluate("1 2 3 +");
    }

    @Test
    public void ce5_allTrueSimple() {
        assertEquals(7.0, OutConverter.evaluate("3 4 +"), 0.0001);
    }

    @Test
    public void ce6_allTrueWithUnary() {
        assertEquals(-2.0, OutConverter.evaluate("5 u- 3 +"), 0.0001);
    }

    @Test
    public void ce7_allTrueComplex() {
        assertEquals(23.0, OutConverter.evaluate("1 2 3 * + 4 2 ^ +"), 0.0001);
    }
}