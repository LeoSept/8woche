package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Optional;
import java.util.Set;

public class Frog extends Unit implements Movable{

  private final PositionManager positionManager;

  public Frog(GamePanel game, UnitType type, int row, int col, PositionManager positionManager){
    super(game, type, row, col);
    this.positionManager = positionManager;
    strength = 2;
  }

  @Override
  public void act(Set<Unit> units) {
    //attack Neighbor or Move to next Bug
    if(attackNextBug(units)){return;}
    moveTowardsNextBug(units);
  }

  public boolean attackNextBug(Set<Unit> units){
    Optional<Bug> next =
        units.stream().filter(u -> u instanceof Bug)
            .map(u -> (Bug) u)
            .filter(Bug::isLivingBug)
            .filter( bug -> distance(this, bug) == 1)
            .findFirst();
    if (next.isPresent()) {
      Unit bug = next.get();
      attack(bug);
      full += 0.21;
      return true;
    }
    return false;
  }
  public void moveTowardsNextBug(Set<Unit> units){
    Optional<Bug> nearest =
        units.stream().filter(u -> u instanceof Bug)
            .map(u -> (Bug) u)
            .filter(Bug::isLivingBug)
            .min((o1, o2) -> distance(this, o1, o2));
    if (nearest.isPresent()) {
      Unit bug = nearest.get();
      if (delay == (int)full) {
        moveTowards(positionManager,bug);
        delay = 0;
      }
      else {
        delay++;
      }

    }
  }
}
