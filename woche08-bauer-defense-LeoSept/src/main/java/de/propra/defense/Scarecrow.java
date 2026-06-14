package de.propra.defense;

import java.util.Set;

public class Scarecrow extends Unit implements Friend, isStationary{
  public Scarecrow(UnitType type, int row, int col){
    super(type, row, col);
    hitpoints = 1;
  }
}
