package nz.ac.auckland.se281;
import java.util.ArrayList;

public class Operator {

  private final String operatorName;
  private final String opID;
  private final Types.Location location;
  private int activity_amount;

  public ArrayList<Activity> activities = new ArrayList<>();

  public Operator(String operatorName, String opID, Types.Location location) {
    this.operatorName = operatorName;
    this.opID = opID;
    this.location = location;
    this.activity_amount = 0;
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

  public int getActivityCount() {
    return this.activity_amount;
  }

  public int addActivityCount() {
    this.activity_amount += 1;
    return this.activity_amount;
  }

  public void addActivity(Activity activity) {
    activities.add(activity);
    return;
  }

}