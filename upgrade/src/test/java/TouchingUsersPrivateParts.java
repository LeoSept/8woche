import java.lang.reflect.Field;
import java.net.URL;

public class TouchingUsersPrivateParts {
  static void main(String[] args) throws Exception {

    User u = new User("lara", "croft");

    Class<?> k = Class.forName("User");
    Field[] allParts = k.getDeclaredFields();

    for (Field f : allParts) {

      f.setAccessible(true);
      System.out.println(f.getName() +"  "+ f.getType()+"   " +f.get(u)) ;

    }
    System.out.println("--------------------\n");
    String packageName = "TouchingUsersPrivateParts.class";
//    String path = packageName.replace('.', '/');
    ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
    URL resource = classLoader.getResource(packageName);
    System.out.println(resource);
//    System.out.println(resource.getPath());

  }
}
