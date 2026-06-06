package de.propra.defense;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TestMain {
  @Test
  @DisplayName("Test ob immernoch gewonnen")
  public void test1() {
    Main main = new Main();
    assertThat(main.testStartWon()).isTrue();
  }
}
