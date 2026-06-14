package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Random;

public class Plant extends Unit implements isStationary, Friend{

  public Plant(GamePanel game, UnitType type, int row, int col){
    super(game, type, row, col);
    hitpoints = 5;
  }

}
