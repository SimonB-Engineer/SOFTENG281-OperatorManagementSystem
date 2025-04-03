package nz.ac.auckland.se281;

public class Activity {
  
  private final String activityName;
  private final Types.ActivityType activityType;
  private final String activity_ID;
  private final String operatorName;

  public Activity(String activityName, Types.ActivityType activityType, String activity_ID, String operatorName) {
    this.activityName = activityName;
    this.activityType = activityType;
    this.activity_ID = activity_ID;
    this.operatorName = operatorName;
  }

  public String getActivityName() {
    return this.activityName;
  }

  public Types.ActivityType getActivityType() {
    return this.activityType;
  }

  public String getActivityID() {
    return this.activity_ID;
  }

  public String getActivityOperatorName() {
    return this.operatorName;
  }

}
