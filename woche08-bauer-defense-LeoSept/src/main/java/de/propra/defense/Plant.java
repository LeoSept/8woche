package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Random;

public class Plant extends Unit implements isStationary, Friend{

  public Plant(UnitType type, int row, int col){
    super(type, row, col);
    hitpoints = 5;
  }

}
