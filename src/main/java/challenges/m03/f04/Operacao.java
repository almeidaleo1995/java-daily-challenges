package challenges.m03.f04;

public enum Operacao {
  SOMA("+") {
    @Override
    public double aplicar(double a, double b) {
      return a + b;
    }
  },
  SUBTRACAO("-") {
    @Override
    public double aplicar(double a, double b) {
      return a - b;
    }
  },
  MULTIPLICACAO("*") {
    @Override
    public double aplicar(double a, double b) {
      return a * b;
    }
  },
  DIVISAO("/") {
    @Override
    public double aplicar(double a, double b) {
      if (b == 0) {
        throw new ArithmeticException("Nao podemos dividir um numero por 0");
      }
      return a / b;
    }
  };

  private final String simbolo;

  Operacao(String simbolo) {
    this.simbolo = simbolo;
  }

  public abstract double aplicar(double a, double b);

  public static Operacao porSimbolo(String simbolo) {
    for (Operacao op : values()) {
      if (op.simbolo.equals(simbolo)) {
        return op;
      }
    }
    throw new IllegalArgumentException("Símbolo inválido: " + simbolo);
  }
}
