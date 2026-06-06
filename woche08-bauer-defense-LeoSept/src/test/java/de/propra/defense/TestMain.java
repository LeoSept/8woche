package de.propra.defense;
import static org.assertj.core.api.Assertions.assertThat;

public class TestMain {
  public static void main(String[] args) {
    Main main = new Main();
    assertThat(main.testStartWon()).isTrue();
  }
}
