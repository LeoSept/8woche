package de.propra.defense;

import static de.propra.defense.UnitType.PLANT;
import static de.propra.defense.UnitType.SCARECROW;

import de.propra.defense.ui.GamePanel;
import java.util.Set;

public class Plant extends Unit implements Stationary{
  public Plant(GamePanel game, UnitType type, int row, int col){
    super(game, type, row, col);
    hitpoints = 5;
  }
  @Override
  public void act(Set<Unit> units) {
    super.act(units);
  }
  @Override
  public boolean isStationary() {
    return type == PLANT || type == SCARECROW;
  }

  public boolean isLivingPlant() {
    return type == PLANT && hitpoints > 0;
  }
}
