package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Set;

public class PositionManager {
  private final GamePanel game;

  public PositionManager(GamePanel game) {
    this.game = game;
  }
  public void placeUnit(int row, int col, Unit unit) {
    if (game.occupied(row, col)) return;
    game.removeUnit(unit.row, unit.col);
    game.placeUnit(unit.type, row, col);
    unit.row = row;
    unit.col = col;
  }
}
