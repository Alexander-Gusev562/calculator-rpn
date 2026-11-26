package my.calculator;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import my.calculator.Token.TokenType;
import org.junit.jupiter.api.Test;

public class LexerTest {
  Lexer lexer;

  @Test
  void getCorrectListOfTokens() {
    lexer = new Lexer("(12-891)/6");
    List<Token> result = lexer.getListOfTokens();
    List<Token> expected =
        List.of(
            new Token(TokenType.T_LEFT_BRACKET, 1),
            new Token(TokenType.T_INT, "12", 2),
            new Token(TokenType.T_MINUS, 4),
            new Token(TokenType.T_INT, "891", 5),
            new Token(TokenType.T_RIGHT_BRACKET, 8),
            new Token(TokenType.T_DEVIDE, 9),
            new Token(TokenType.T_INT, "6", 10));
    assertEquals(expected.toString(), result.toString());
  }

  @Test
  void illegalCharException() {
    lexer = new Lexer("(12-1q)");
    assertThrows(
        IllegalArgumentException.class,
        () -> {
          lexer.getListOfTokens();
        });
  }

  @Test
  void emptyListOfTokens() {
    lexer = new Lexer("");
    assertEquals(0, lexer.getListOfTokens().size());
  }

  @Test
  void getCorrectListWithSpaces() {
    lexer = new Lexer("  (  12   +891 )* 6   ");
    List<Token> result = lexer.getListOfTokens();
    List<Token> expected =
        List.of(
            new Token(TokenType.T_LEFT_BRACKET, 3),
            new Token(TokenType.T_INT, "12", 6),
            new Token(TokenType.T_PLUS, 11),
            new Token(TokenType.T_INT, "891", 12),
            new Token(TokenType.T_RIGHT_BRACKET, 16),
            new Token(TokenType.T_MULTIPLY, 17),
            new Token(TokenType.T_INT, "6", 19));
    assertEquals(expected.toString(), result.toString());
  }
}
