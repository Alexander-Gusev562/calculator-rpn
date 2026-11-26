package my.calculator;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;
import my.calculator.Token.TokenType;

public class Calc {
  public static float calculate(List<Token> rpn) {
    Deque<Float> calcStack = new ArrayDeque<>();
    float first, second;
    for (Token token : rpn) {
      if (token.type == TokenType.T_INT) {
        calcStack.push(Float.parseFloat(token.val));
      } else {
        second = calcStack.pop();
        first = calcStack.pop();
        switch (token.type) {
          case T_PLUS:
            calcStack.push(first + second);
            break;
          case T_MINUS:
            calcStack.push(first - second);
            break;
          case T_MULTIPLY:
            calcStack.push(first * second);
            break;
          default:
            if (second == 0) {
              throw new ArithmeticException("Zero devision detected.");
            }
            calcStack.push(first / second);
            break;
        }
      }
    }
    return calcStack.pop();
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter an expression: ");
    String input = scanner.nextLine();
    scanner.close();

    Lexer lexer = new Lexer(input);
    List<Token> listOfTokens = lexer.getListOfTokens();

    Parser parser = new Parser(listOfTokens);
    listOfTokens = parser.parseToRPN();
    if (listOfTokens.size() == 0) {
      System.out.print("No expression provided.");
      return;
    }
    System.out.print("Reverse Polish Notation: ");
    for (Token token : listOfTokens) {
      System.out.print(token.val + " ");
    }
    System.out.print("\nResult: " + calculate(listOfTokens));
  }
}
