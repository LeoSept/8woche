package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Optional;
import java.util.Set;

public class Frog extends Unit implements CanAttack, CanMove{
  public Frog(GamePanel game, UnitType type, int row, int col){
    super(game, type, row, col);
    strength = 2;

  }

  @Override
  public void act(Set<Unit> units) {
  }


  public void moveTowards(Unit other) {
    int nextrow = row;
    int nextcol = col;
    if (row < other.row) nextrow++;
    if (row > other.row) nextrow--;
    if (col < other.col) nextcol++;
    if (col > other.col) nextcol--;
    placeUnit(nextrow, nextcol);
  }
  public Unit target = null;
  @Override
  public Unit getTarget(){
    return target;
  }

  @Override
  public void setTarget(Set<Unit> units){
    Optional<Bug> nearest =
        units.stream().filter(u -> u instanceof Bug)
            .map(u -> (Bug) u)
            .filter(Bug::isLivingBug)
            .min((o1, o2) -> distance(this, o1, o2));
    if (nearest.isPresent()) {
      target = nearest.get();
      return;
    }

    System.out.println("KEIN TARGET GEFUNDEN! SOLLTE NICHT PASSIEREN");
    target = null;
  }
  @Override
  public void move(){
    System.out.println("move frog");
    if (delay == (int)full) {
      moveTowards(target);
      delay = 0;
    }
    else {
      delay++;
    }
  }

  public boolean targetInRange(){
    if(target == null){return false;}

    return isNeighbor(target, 1);
  }

  @Override
  public void attack(){

    attack(target);
    full += 0.21;
  }
}
