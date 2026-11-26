package my.calculator;

import java.util.ArrayList;
import java.util.List;
import my.calculator.Token.TokenType;

public class Lexer {

  public enum State {
    START,
    INT,
    ONLY_ONE_SYMBOL,
    ERROR
  }

  String expression;

  public Lexer(String exp) {
    this.expression = exp;
  }

  State state = State.START;
  char newChar;
  int position;
  int positionForInteger;
  String potentialToken = "";
  List<Token> listOfTokens = new ArrayList<>();

  public List<Token> getListOfTokens() {
    for (int i = 0; i < expression.length(); i++) {
      position = i + 1;
      newChar = expression.charAt(i);
      switch (state) {
        case START:
          state = start();
          break;
        case INT:
          state = intState();
          break;
        default:
          state = onlyOneSymbol();
      }
    }
    if (state == State.INT) {
      listOfTokens.add(new Token(TokenType.T_INT, potentialToken, positionForInteger));
    }
    return listOfTokens;
  }

  private State start() {
    switch (newChar) {
      case '0':
      case '1':
      case '2':
      case '3':
      case '4':
      case '5':
      case '6':
      case '7':
      case '8':
      case '9':
        potentialToken += newChar;
        positionForInteger = position;
        return State.INT;
      case '+':
      case '-':
      case '*':
      case '/':
      case '(':
      case ')':
        return onlyOneSymbol();
      case ' ':
        return State.START;
      default:
        throw new IllegalArgumentException(
            "LEXIC ERROR: Illegal char at position " + position + ".");
    }
  }

  private State intState() {
    switch (newChar) {
      case '0':
      case '1':
      case '2':
      case '3':
      case '4':
      case '5':
      case '6':
      case '7':
      case '8':
      case '9':
        potentialToken += newChar;
        return State.INT;
      default:
        listOfTokens.add(new Token(TokenType.T_INT, potentialToken, positionForInteger));
        potentialToken = "";
        return start();
    }
  }

  private State onlyOneSymbol() {
    TokenType oneSymbolTokenType;
    switch (newChar) {
      case '+':
        oneSymbolTokenType = TokenType.T_PLUS;
        break;
      case '-':
        oneSymbolTokenType = TokenType.T_MINUS;
        break;
      case '*':
        oneSymbolTokenType = TokenType.T_MULTIPLY;
        break;
      case '/':
        oneSymbolTokenType = TokenType.T_DEVIDE;
        break;
      case '(':
        oneSymbolTokenType = TokenType.T_LEFT_BRACKET;
        break;
      default:
        oneSymbolTokenType = TokenType.T_RIGHT_BRACKET;
        break;
    }
    listOfTokens.add(new Token(oneSymbolTokenType, position));
    return State.START;
  }
}
