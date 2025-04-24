package nz.ac.auckland.se281;
import java.util.ArrayList;

public class Operator {

  private final String operatorName;
  private final String opID;
  private final Types.Location location;
  private int activity_amount;

  private ArrayList<Activity> activities;

  public Operator(String operatorName, String opID, Types.Location location) {
    this.operatorName = operatorName;
    this.opID = opID;
    this.location = location;

    this.activities = new ArrayList<>();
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

  public void addActivityCount() {
    this.activity_amount += 1;
  }

  public void addActivity(Activity activity) {
    this.activities.add(activity);
    return;
  }

  public ArrayList<Activity> OperatorActivities() {
    return this.activities;
  }

  public Activity findActivity(String activityId) {
      for (Activity activity: activities) {
        if (activity.getActivityID().equals(activityId)) {
          return activity;
        }
      }
      return null;
  }

  public Review findReviewID(String reviewId) {
    for (Activity activity: activities) {
      for (Review review: activity.getReviews()) {
        if (review.getReviewID().equals(reviewId)) {
          return review;
        }
      }
    }
    return null;
  }

}