package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Optional;
import java.util.Set;

public class Frog extends Unit implements CanAttack, CanMove, Friend{
  @Override
  public boolean isAlive() {
    return super.isAlive();
  }

  public Frog(GamePanel game, UnitType type, int row, int col){
    super(game, type, row, col);
    strength = 2;

  }



  public Coordinates calculateNextPosition() {
    if (target == null) return new Coordinates(row, col);
    int nextrow = row;
    int nextcol = col;
    if (row < target.row) nextrow++;
    if (row > target.row) nextrow--;
    if (col < target.col) nextcol++;
    if (col > target.col) nextcol--;
    return new Coordinates(nextrow, nextcol);
  }

  public Unit target = null;

  public Unit getTarget(){
    return target;
  }

  public void setTarget(Set<Unit> units){
    Optional<Enemy> nearest =
        units.stream().filter(u -> u instanceof Enemy)
            .map(u -> (Enemy) u)
            .filter(e -> e.isLivingEnemy())
            .min((o1, o2) -> distance(this, o1.getEnemy(), o2.getEnemy()));

    if (nearest.isPresent()) {
      target = (Unit)nearest.get();
      return;
    }

    System.out.println("KEIN TARGET GEFUNDEN! SOLLTE NICHT PASSIEREN");
    target = null;
  }

  public Coordinates move(){
    System.out.println("move frog");
    if (delay == (int)full) {
      delay = 0;
      return calculateNextPosition();

    }

    else {
      delay++;
      return new Coordinates(row,col);
    }

  }

  public boolean targetInRange(){
    if(target == null){return false;}

    return isNeighbor(target, 1);
  }

  public void attack(){

    attack(target);
    full += 0.21;
  }
}
