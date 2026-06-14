class User {
  private String name;
  private String password;

  User(String name, String password) {
    this.name = name;
    this.password = password;
  }

  String getName() {
    return name;
  }

  boolean passwortMatches(String passwortInput) {
    return this.password.equals(passwortInput);
  }
}