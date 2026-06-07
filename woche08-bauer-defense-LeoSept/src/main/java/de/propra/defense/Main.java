package de.propra.defense;

import static de.propra.defense.UnitType.BUG1;
import static de.propra.defense.UnitType.BUG2;
import static de.propra.defense.UnitType.FROG;
import static de.propra.defense.UnitType.PLANT;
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

  Random random = new Random();

  private Set<Unit> units = new HashSet<>();

  private boolean running = true;

  public static void main(String[] args) {
    Main main = new Main();
    main.start();
  }

  private void start() {
    GamePanel window = setupGamePanel();

    units.addAll(List.of(
        new Unit(window, FROG, 3, 6),
        // new Unit(window, SCARECROW, 8, 4),
        new Unit(window, BUG1, 9, 28),
        new Unit(window, BUG2, 4, 22),
        //  new Unit(window, CROW, 12, 26),
        new Unit(window, PLANT, 12, 2),
        new Unit(window, PLANT, 12, 3),
        new Unit(window, PLANT, 13, 2),
        new Unit(window, PLANT, 13, 3)));

    initializePositions();

    while (running) {
      allUnitsAct();
      removeDeadUnits(window);
      window.repaint();
      sleep();
      if(checkGameEnd()){
        running = false;
      }
    }
  }
  public boolean testStartWon(){
    GamePanel window = setupGamePanel();

    units.addAll(List.of(
        new Frog(window, FROG, 3, 6),
        // new Unit(window, SCARECROW, 8, 4),
        new Bug(window, BUG1, 9, 28),
        new Bug(window, BUG2, 4, 22),
        //  new Unit(window, CROW, 12, 26),
        new Unit(window, PLANT, 12, 2),
        new Unit(window, PLANT, 12, 3),
        new Unit(window, PLANT, 13, 2),
        new Unit(window, PLANT, 13, 3)));

    initializePositions();

    while (running) {
      allUnitsAct();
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

  private void initializePositions() {
    for (Unit unit : units) {
      unit.placeUnit(unit.getRow(), unit.getCol());
    }
  }

  private void allUnitsAct() {
    units.stream().filter(Unit::isAlive).forEach(u -> u.act(units));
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
        .map(u -> (Bug) u).count();
    if (enemyCount == 0) {
      return true;
    }
    return false;
  }

  private boolean checkGameLost() {
    long plantCount = units.stream().filter(u -> u instanceof Plant)
        .map(u -> (Plant) u)
        .filter(p->p.isLivingPlant()).count();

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
