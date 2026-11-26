package my.calculator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalcTest {
  Lexer lexer;
  Parser parser;
  Calc calc;

  @Test
  void checkIntegerResult() {
    lexer = new Lexer("12-(2*3)+1");
    parser = new Parser(lexer.getListOfTokens());
    assertEquals(7, Calc.calculate(parser.parseToRPN()));
  }

  @Test
  void checkFractionResult() {
    lexer = new Lexer("(10-5)/(16/(4*2))");
    parser = new Parser(lexer.getListOfTokens());
    assertEquals(2.5f, Calc.calculate(parser.parseToRPN()));
  }

  @Test
  void checkZeroDevision() {
    lexer = new Lexer("(10-5)/(1-1)");
    parser = new Parser(lexer.getListOfTokens());
    assertThrows(
        ArithmeticException.class,
        () -> {
          Calc.calculate(parser.parseToRPN());
        });
  }
}
