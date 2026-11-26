package my.calculator;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import my.calculator.Token.TokenType;
import org.junit.jupiter.api.Test;

public class ParserTest {
  Lexer lexer;
  Parser parser;

  @Test
  void getCorrectRPN() {
    lexer = new Lexer("5-(2*3)+1");
    parser = new Parser(lexer.getListOfTokens());
    List<Token> expected =
        List.of(
            new Token(TokenType.T_INT, "5", 1),
            new Token(TokenType.T_INT, "2", 4),
            new Token(TokenType.T_INT, "3", 6),
            new Token(TokenType.T_MULTIPLY, 5),
            new Token(TokenType.T_MINUS, 2),
            new Token(TokenType.T_INT, "1", 9),
            new Token(TokenType.T_PLUS, 8));
    assertEquals(expected.toString(), parser.parseToRPN().toString());
  }

  @Test
  void syntaxErrorMissingToken() {
    lexer = new Lexer("(12-1");
    parser = new Parser(lexer.getListOfTokens());
    assertThrows(
        IllegalArgumentException.class,
        () -> {
          parser.parseToRPN();
        });
  }

  @Test
  void syntaxErrorUnexpectedToken() {
    lexer = new Lexer("(12-1) 8");
    parser = new Parser(lexer.getListOfTokens());
    assertThrows(
        IllegalArgumentException.class,
        () -> {
          parser.parseToRPN();
        });
  }

  @Test
  void emptyListOfTokens() {
    lexer = new Lexer("");
    parser = new Parser(lexer.getListOfTokens());
    assertEquals(0, parser.parseToRPN().size());
  }
}
