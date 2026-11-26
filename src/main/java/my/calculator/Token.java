package my.calculator;

public class Token {
  public enum TokenType {
    T_INT,
    T_LEFT_BRACKET,
    T_RIGHT_BRACKET,
    T_MINUS,
    T_PLUS,
    T_MULTIPLY,
    T_DEVIDE
  }

  TokenType type;
  String val = "_";
  int position;

  public Token(TokenType type, int pos) {
    this.type = type;
    this.position = pos;
    switch (type) {
      case T_LEFT_BRACKET:
        this.val = "(";
        break;
      case T_RIGHT_BRACKET:
        this.val = ")";
        break;
      case T_PLUS:
        this.val = "+";
        break;
      case T_MINUS:
        this.val = "-";
        break;
      case T_MULTIPLY:
        this.val = "*";
        break;
      default:
        this.val = "/";
        break;
    }
  }

  public Token(TokenType type, String val, int pos) {
    this.type = type;
    this.val = val;
    this.position = pos;
  }

  @Override
  public String toString() {
    return '{' + type.toString() + ", " + val + ", " + position + '}';
  }
}
