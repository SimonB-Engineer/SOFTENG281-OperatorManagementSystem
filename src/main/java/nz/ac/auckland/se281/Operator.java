package nz.ac.auckland.se281;

public class Operator {

  private final String operatorName;
  private final String opID;
  private final String location;
  private final Types.Location Abbreviation;

  public Operator(String operatorName, String opID, String location, Types.Location Abbreviation) {
    this.operatorName = operatorName;
    this.opID = opID;
    this.location = location;
    this.Abbreviation = Abbreviation;
  }

  public String getOperatorName() {
    return this.operatorName;
  }

  public String getInitial() {
    return this.opID;
  }

  public String getLocation() {
    return this.location;
  }

  public Types.Location getAbbreviation() {
    return this.Abbreviation;
  }

}