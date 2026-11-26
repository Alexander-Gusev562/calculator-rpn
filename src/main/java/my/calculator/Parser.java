package my.calculator;

import java.util.ArrayList;
import java.util.List;
import my.calculator.Token.TokenType;

public class Parser {
  private List<Token> listOfTokens;
  private int currentTokenCount = 0;
  private List<Token> rpn = new ArrayList<>();

  public Parser(List<Token> listOfTokens) {
    this.listOfTokens = listOfTokens;
  }

  private void throwSyntaxError() {
    throw new IllegalArgumentException("The expression contains a SYNTAX ERROR.");
  }

  public List<Token> parseToRPN() {
    if (listOfTokens.size() == 0) {
      return rpn;
    }
    parseExpression();
    if (currentTokenCount < listOfTokens.size()) {
      throwSyntaxError();
    }
    return rpn;
  }

  private void parseExpression() {
    parseTerm();
    while (match(TokenType.T_PLUS, TokenType.T_MINUS)) {
      Token operator = listOfTokens.get(currentTokenCount - 1);
      parseTerm();
      rpn.add(operator);
    }
  }

  private void parseTerm() {
    parseFactor();
    while (match(TokenType.T_MULTIPLY, TokenType.T_DEVIDE)) {
      Token operator = listOfTokens.get(currentTokenCount - 1);
      parseFactor();
      rpn.add(operator);
    }
  }

  private void parseFactor() {
    if (match(TokenType.T_INT)) {
      rpn.add(listOfTokens.get(currentTokenCount - 1));
      return;
    }

    if (match(TokenType.T_LEFT_BRACKET)) {
      parseExpression();
      if (!match(TokenType.T_RIGHT_BRACKET)) {
        throwSyntaxError();
      }
      return;
    }

    throwSyntaxError();
  }

  private boolean match(TokenType... types) {
    if (currentTokenCount >= listOfTokens.size()) {
      return false;
    }
    TokenType currentType = listOfTokens.get(currentTokenCount).type;
    for (TokenType type : types) {
      if (currentType == type) {
        currentTokenCount++;
        return true;
      }
    }
    return false;
  }
}
