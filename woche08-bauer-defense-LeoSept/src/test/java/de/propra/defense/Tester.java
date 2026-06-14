package de.propra.defense;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Tester {
  static void main(String[] args) throws Exception {
    Class <?>[] classes = {Main.class};
    System.out.println( "Testen von " + classes.length + " Klassen");
    for (Class<?> c : classes) {
      System.out.println("Test von " + c.getName());
    }
    System.out.println("------------------------");
    Class<?> k = Class.forName("de.propra.defense.TestMain");
    Method[] methods = k.getDeclaredMethods();
    for (Method m : methods) {
      System.out.println(m.getName());
    }
    System.out.println("------------------------");


    Constructor<?> constructor = k.getDeclaredConstructor();
    Object instanz = constructor.newInstance();
    // Nur parameterlose Methoden ausführen (da JUnit-Tests keine Parameter haben)
    for (Method method : methods) {
      // Nur parameterlose Methoden ausführen (da JUnit-Tests keine Parameter haben)
      if (method.getParameterCount() == 0) {
        try {
          method.setAccessible(true);

          // Methode ausführen
          method.invoke(instanz);

          System.out.println("[ERFOLG] " + method.getName());

        } catch (InvocationTargetException e) {
          // InvocationTargetException kapselt die echte Exception,
          // die AUS der Methode geworfen wurde (z.B. AssertionError)
          Throwable echteUrsache = e.getCause();
          System.out.println("[FEHLER] " + method.getName() + " fehlgeschlagen!");
          System.out.println("         Ursache: " + echteUrsache.getMessage());
        }
      }
    }
  }
}
