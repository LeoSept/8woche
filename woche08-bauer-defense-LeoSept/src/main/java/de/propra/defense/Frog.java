package de.propra.defense;

import de.propra.defense.ui.GamePanel;
import java.util.Optional;
import java.util.Set;

public class Frog extends Unit{
  public Frog(GamePanel game, UnitType type, int row, int col){
    super(game, type, row, col);
    strength = 2;

  }

  @Override
  public void act(Set<Unit> units) {
    Optional<Bug> nearest =
        units.stream().filter(u -> u instanceof Bug)
            .map(u -> (Bug) u)
            .filter(Bug::isLivingBug)
            .min((o1, o2) -> distance(this, o1, o2));
    if (nearest.isPresent()) {
      Unit bug = nearest.get();
      if (isNeighbor(bug, 1)) {
        attack(bug);
        full += 0.21;
      }
      else {
        if (delay == (int)full) {
          moveTowards(bug);
          delay = 0;
        }
        else {
          delay++;
        }
      }
    }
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
}
