package Model;

import org.junit.Test;
import static org.junit.Assert.*;

public class InConverterTest {

    @Test
    public void ec1_simpleBinary() {
        String actual = new InConverter("1+2").getOutStr();
        assertEquals("1 2 +", actual);
    }

    @Test
    public void ec2_leftAssociative() {
        String actual = new InConverter("8-4-2").getOutStr();
        assertEquals("8 4 - 2 -", actual);
    }

    @Test
    public void ec3_differentPriority() {
        String actual = new InConverter("1+2*3").getOutStr();
        assertEquals("1 2 3 * +", actual);
    }

    @Test
    public void ec4_parenthesesChangePriority() {
        String actual = new InConverter("(1+2)*3").getOutStr();
        assertEquals("1 2 + 3 *", actual);
    }

    @Test
    public void ec5_nestedParentheses() {
        String actual = new InConverter("3*(4-(2+1))").getOutStr();
        assertEquals("3 4 2 1 + - *", actual);
    }

    @Test
    public void ec6_rightAssociativePower() {
        String actual = new InConverter("2^3^2").getOutStr();
        assertEquals("2 3 2 ^ ^", actual);
    }

    @Test
    public void ec7_unaryMinusStart() {
        String actual = new InConverter("-5+3").getOutStr();
        assertEquals("5 u- 3 +", actual);
    }

    @Test
    public void ec8_multipleUnary() {
        String actual = new InConverter("--7").getOutStr();
        assertEquals("7 u- u-", actual);
    }

    @Test
    public void ec9_unaryAfterParenthesis() {
        String actual = new InConverter("1+(-2)").getOutStr();
        assertEquals("1 2 u- +", actual);
    }

    @Test
    public void ec10_onlyNumber() {
        String actual = new InConverter("42").getOutStr();
        assertEquals("42", actual);
    }

    @Test(expected = RuntimeException.class)
    public void ec11_unknownSymbol() {
        new InConverter("2$3");
    }

    @Test(expected = RuntimeException.class)
    public void ec12_unclosedParenthesis() {
        new InConverter("(1+2");
    }

    @Test(expected = RuntimeException.class)
    public void ec13_extraClosingParenthesis() {
        new InConverter("1+2)");
    }

    @Test(expected = RuntimeException.class)
    public void ec14_missingOperand() {
        new InConverter("5+*3");
    }

    @Test(expected = RuntimeException.class)
    public void ec15_gluedParentheses() {
        new InConverter("(1+2)(3+4)");
    }

    // ===================== Причинно-следственные связи =====================

    @Test(expected = RuntimeException.class)
    public void ce1_invalidSymbol() {
        new InConverter("2@3");
    }

    @Test(expected = RuntimeException.class)
    public void ce2_extraClosing() {
        new InConverter("1+2)");
    }

    @Test(expected = RuntimeException.class)
    public void ce3_unclosedOpening() {
        new InConverter("(1+2");
    }

    @Test(expected = RuntimeException.class)
    public void ce4_noOperatorBetweenOperands() {
        new InConverter("(1+2)(3+4)");
    }

    @Test(expected = RuntimeException.class)
    public void ce5_missingOperandForBinary() {
        new InConverter("5+*3");
    }

    @Test
    public void ce6_allConditionsTrueSimple() {
        assertEquals("1 2 +", new InConverter("1+2").getOutStr());
    }

    @Test
    public void ce7_allConditionsTrueParentheses() {
        assertEquals("1 2 + 3 *", new InConverter("(1+2)*3").getOutStr());
    }

    @Test
    public void ce8_allConditionsTrueUnary() {
        assertEquals("5 u- 3 +", new InConverter("-5+3").getOutStr());
    }

    @Test
    public void ce9_allConditionsTruePower() {
        assertEquals("2 3 ^", new InConverter("2^3").getOutStr());
    }
}