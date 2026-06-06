/*package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Set;

public class GameLogic {
  GamePanel game;
  Set<Unit> units;

  GameLogic(GamePanel game, Set<Unit> units) {
    this.game = game;
    this.units = units;

  }

  public void placeUnit(int row, int col, Unit unit) {
    if (game.occupied(row, col)) return;

    game.removeUnit(unit.row, unit.col);
    game.placeUnit(unit.type, row, col);
    unit.row = row;
    unit.col = col;
  }

}*/
