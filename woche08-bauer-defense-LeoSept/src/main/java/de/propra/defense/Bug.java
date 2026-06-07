package de.propra.defense;

import static de.propra.defense.UnitType.BUG1;
import static de.propra.defense.UnitType.BUG2;
import static de.propra.defense.UnitType.CROW;

import de.propra.defense.ui.GamePanel;
import java.util.Optional;
import java.util.Set;

public class Bug extends Unit implements Enemy{
  private final PositionManager positionManager;

  public Bug(GamePanel game, UnitType type, int row, int col, PositionManager positionManager){
    super(game, type, row, col);
    this.positionManager = positionManager;
    hitpoints = 10;
    strength = 1;
  }

  public boolean isLivingBug(){
    return hitpoints > 0;
  }

  @Override
  public boolean isLivingEnemy() {
    return hitpoints > 0;
  }

  @Override
  public void act(Set<Unit> units) {
    Optional<Plant> nearestPlant =
        units.stream().filter(u -> u instanceof Plant)
            .map(u -> (Plant) u)
            .filter(Plant::isLivingPlant)
            .min((o1, o2) -> distance(this, o1, o2));
    if (nearestPlant.isPresent()) {
      Unit plant = nearestPlant.get();
      if (isNeighbor(plant, 1)) {
        attack(plant);
      }
      else {
        double decide = Math.random();
        if (decide > 0.8) {
          moveRandomly(positionManager);
        }
        else {
          moveTowards(positionManager, plant);
        }
      }
    }
  }
}
