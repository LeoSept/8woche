package de.propra.defense;

import java.util.Set;

public interface CanAttack {
  public void attack();
  public void setTarget(Set<Unit> units);
  public boolean targetInRange();
  public Unit getTarget();
}
