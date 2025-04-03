package nz.ac.auckland.se281;

public class Activity {
  
  private final String activityName;
  private final Types.ActivityType activityType;
  private final String activity_ID;

  public Activity(String activityName, Types.ActivityType activityType, String activity_ID) {
    this.activityName = activityName;
    this.activityType = activityType;
    this.activity_ID = activity_ID;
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

}
