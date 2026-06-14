package de.propra.defense;

import static de.propra.defense.UnitType.BUG1;
import static de.propra.defense.UnitType.BUG2;
import static de.propra.defense.UnitType.CROW;
import static de.propra.defense.UnitType.FROG;
import static de.propra.defense.UnitType.PLANT;
import static de.propra.defense.UnitType.SCARECROW;
import static de.propra.defense.ui.GamePanel.H;
import static de.propra.defense.ui.GamePanel.TSZ;
import static de.propra.defense.ui.GamePanel.W;


import de.propra.defense.ui.GamePanel;
import java.awt.GridLayout;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import javax.swing.JFrame;


public class Main {


  private Set<Unit> units = new HashSet<>();

  private boolean running = true;

  public static void main(String[] args) {
    Main main = new Main();
    main.start();
  }

  private void start() {
    GamePanel window = setupGamePanel();

    initUnits(window);

    initializePositions(window);

    while (running) {
      allUnitsAct(window);
      removeDeadUnits(window);
      window.repaint();
      sleep();
      if(checkGameEnd()){
        running = false;
      }
    }
  }

  private void initUnits(GamePanel window) {
    Random random = new Random();
    random.setSeed(123456789);
    units.addAll(List.of(
        new Frog( FROG, 3, 6),
        // new Unit(window, SCARECROW, 8, 4),
        new Bug( BUG1, 9, 28, random),
        new Bug( BUG2, 4, 22, random),
        //  new Unit(window, CROW, 12, 26),
        new Plant( PLANT, 12, 2),
        new Plant( PLANT, 12, 3),
        new Plant( PLANT, 13, 2),
        new Plant( PLANT, 13, 3),
        new Scarecrow(SCARECROW, 8, 4),
        new Scarecrow(SCARECROW, 6, 10),

        new Crow( CROW, 4, 22, random)));
  }

  public boolean testStartWon(){
    GamePanel window = setupGamePanel();

    initUnits(window);

    initializePositions(window);

    while (running) {
      allUnitsAct(window);
      removeDeadUnits(window);
      if(checkGameEnd()){
        running = false;

      }
    }
    window.dispose();
    return checkGameWon();
  }


  private GamePanel setupGamePanel() {
    GamePanel window = new GamePanel("Bauer Defence");
    window.setSize(W * TSZ, H * TSZ);
    window.setLayout(new GridLayout(H, W));
    window.setResizable(false);
    window.setVisible(true);
    window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    return window;
  }

  private void initializePositions(GamePanel game) {
    for (Unit unit : units) {
      placeUnit(new Coordinates(unit.getRow(),unit.getCol()), unit, game);
    }
  }

  public void placeUnit(Coordinates c, Unit unit, GamePanel game) {
    if (invalidCoordinates(c)) return;
    if (game.occupied(c.row(), c.col()))return;
    game.removeUnit(unit.row, unit.col);
    game.placeUnit(unit.type, c.row(), c.col());
    unit.row = c.row();
    unit.col = c.col();
  }

  private static boolean invalidCoordinates(Coordinates c) {
    return c.row() < 0 || c.row() >= H || c.col() < 0 || c.col() >= W;
  }

  private void allUnitsAct(GamePanel game) {
    HashSet<Unit> hasMoveLeft = new HashSet<>(this.units);

    hasMoveLeft.stream().filter(u -> u instanceof IsScared)
        .map(u -> (IsScared)u)
        .forEach(ct -> ct.setScaredOf(units));

    hasMoveLeft.stream().filter(u -> u instanceof CanAttack)
        .map(u -> (CanAttack)u)
        .forEach(ct -> ct.setTarget(units));

    // 1. Angreifende Einheiten sammeln und danach entfernen
    List<Unit> attacked = hasMoveLeft.stream()
        .filter(u -> u instanceof CanAttack)
        .map(u -> (CanAttack)u)
        .filter(ca -> ca.targetInRange())
        .peek(CanAttack::attack) // Führt die Attacke aus
        .map(u -> (Unit)u)
        .toList();
    hasMoveLeft.removeAll(attacked);

    // 2. Sich bewegende Einheiten sammeln und danach entfernen
    List<Unit> moved = hasMoveLeft.stream()
        .filter(u -> u instanceof CanMove)
        .peek(u -> {
          CanMove moveable = (CanMove) u;
          placeUnit(moveable.move(), u, game); // u ist Unit, moveable ist CanMove
        })
        .toList();
    hasMoveLeft.removeAll(moved);

    // 3. Verbleibende lebendige Einheiten agieren lassen
    hasMoveLeft.stream().filter(Unit::isAlive).forEach(u -> u.act(units));
  }



  private boolean checkGameEnd() {
    if(checkGameLost()) {
      System.out.println("Spiel verloren");
      return true;
    }
    if(checkGameWon()){
      System.out.println("Spiel gewonnen");
      return true;
    }
    return false;
  }

  private boolean checkGameWon() {
    long enemyCount = units.stream().filter(u -> u instanceof Enemy)
        .map(u -> (Enemy) u)
        .filter(e -> e.isLivingEnemy())
        .count();
    if (enemyCount == 0) {
      return true;
    }
    return false;
  }

  private boolean checkGameLost() {
    long plantCount = units.stream()
        .filter(u -> u instanceof Plant)
        .filter(p -> p.isAlive())
        .count();
    if (plantCount == 0) {
      return true;
    }
    return false;
  }

  private void sleep() {
    try {
      Thread.sleep(200);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
  }

  private void removeDeadUnits(GamePanel window) {
    units.stream()
        .filter(Unit::isDead)
        .forEach(u -> window.removeUnit(u.getRow(), u.getCol()));

    units = units.stream().filter(Unit::isAlive).collect(Collectors.toSet());
  }


}
