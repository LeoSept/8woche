package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

public class Bug extends Unit implements CanAttack, CanMove, Enemy{
  private final Random random;

  @Override
  public Unit getEnemy() {
    return this;
  }

  @Override
  public boolean isLivingEnemy() {
    return hitpoints > 0;
  }

  public Bug(GamePanel game, UnitType type, int row, int col, Random random){
    super(game, type, row, col);
    this.random = random;
    hitpoints = 10;
    strength = 1;
  }

  public boolean isLivingBug(){
    return hitpoints > 0;
  }

  public Unit target = null;
  @Override
  public Unit getTarget(){
    return target;
  }

  @Override
  public void setTarget(Set<Unit> units){
    Optional<Unit> nearestPlant =
        units.stream()
            .filter(u -> u instanceof Plant)
            .filter(p -> p.isAlive())
            .min((o1, o2) -> distance(this, o1, o2));
    if (nearestPlant.isPresent()) {
      Unit plant = nearestPlant.get();
      target = plant;
      return;
    }
    System.out.println("KEIN TARGET GEFUNDEN!");
    target = null;
  }
  @Override
  public Coordinates move(){
    System.out.println("move bug");
    double decide = random.nextDouble();
    if (decide > 0.8) {
      return calculateRandomMove();
    }
    else {
      return calculateNextPosition();
    }
  }

  public boolean targetInRange(){
    if(target == null){return false;}

    return isNeighbor(target, 1);
  }

  @Override
  public void attack(){

    attack(target);
  }


  public Coordinates calculateNextPosition() {
    if(target == null){return calculateRandomMove();}
    int nextrow = row;
    int nextcol = col;
    if (row < target.row) nextrow++;
    if (row > target.row) nextrow--;
    if (col < target.col) nextcol++;
    if (col > target.col) nextcol--;
    return new Coordinates(nextrow, nextcol);
  }
}
