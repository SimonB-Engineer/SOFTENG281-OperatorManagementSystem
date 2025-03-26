package nz.ac.auckland.se281;

public class Operator {

  private final String operatorName;
  private final String opID;
  private final Types.Location location;

  public Operator(String operatorName, String opID, Types.Location location) {
    this.operatorName = operatorName;
    this.opID = opID;
    this.location = location;
  }

  public String getOperatorName() {
    return this.operatorName;
  }

  public String getInitial() {
    return this.opID;
  }

  public Types.Location getLocation() {
    return this.location;
  }

}