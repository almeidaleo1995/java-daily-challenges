package challenges.m03.f05;

public final class Caminhao implements Veiculo {

  private int eixosExtra;

  public Caminhao(int eixosExtras) {
    if (eixosExtras < 0) {
      throw new IllegalArgumentException("O numero de eixos nao pode ser negativo");
    }
    this.eixosExtra = eixosExtras;
  }

  @Override
  public int eixos() {
    return 2 + eixosExtra;
  }
}
