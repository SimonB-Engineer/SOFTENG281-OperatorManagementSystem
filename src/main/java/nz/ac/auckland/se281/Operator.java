package nz.ac.auckland.se281;

public class Operator {

  private String operatorName;
  private String initial;
  private String location;

  Operator(String operatorName, String initial, String location) {
    this.operatorName = operatorName;
    this.initial = initial;
    this.location = location;
  }

  public String getOperatorName() {
    return this.operatorName;
  }

  public String getInitial() {
    return this.initial;
  }

  public String getLocation() {
    return this.location;
  }
}