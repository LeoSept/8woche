package de.propra.defense;

import java.util.Optional;
import java.util.Random;
import java.util.Set;

public class Crow extends Unit implements Enemy, CanAttack, CanMove{

  private final Random random;
  private Unit target;

  public Crow(UnitType type, int row, int col, Random random) {
    super(type, row, col);
    this.random = random;
    hitpoints = 10;
    strength = 4;
  }

  @Override
  public void attack() {
    attack(target);
  }

  @Override
  public void setTarget(Set<Unit> units) {
    Optional<Unit> nearestFrog =
        units.stream()
            .filter(u -> u instanceof Frog)
            .filter(f -> f.isAlive())
            .min((o1, o2) -> distance(this, o1, o2));
    if (nearestFrog.isPresent()) {
      Unit frog = nearestFrog.get();
      target = frog;
      return;
    }
    System.out.println("KEIN TARGET GEFUNDEN!");
    target = null;
  }


  @Override
  public boolean targetInRange() {
    if(target == null){return false;}
    return target.isNeighbor(this, 2);
  }

  @Override
  public Unit getTarget() {
    return target;
  }

  @Override
  public Coordinates move() {
    System.out.println("move crow");
    double decide = random.nextDouble();
    if (decide > 0.8) {
      return calculateRandomMove();
    }
    else {
      return calculateNextPosition();
    }
  }

  private Coordinates calculateNextPosition(){
    if(target == null){return calculateRandomMove();}
    int nextrow = row;
    int nextcol = col;
    if (row < target.row) nextrow = nextrow +2;
    if (row > target.row) nextrow = nextrow -2;
    if (col < target.col) nextcol = nextcol +2;
    if (col > target.col) nextcol = nextcol -2;
    return new Coordinates(nextrow, nextcol);
  }

  @Override
  public boolean isLivingEnemy() {
    return hitpoints > 0;
  }

  @Override
  public Unit getEnemy() {
    return this;
  }
}
