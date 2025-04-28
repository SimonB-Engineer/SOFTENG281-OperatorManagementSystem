package nz.ac.auckland.se281;

import java.util.ArrayList;

public class Operator {

  private final String operatorName;
  private final String opId;
  private final Types.Location location;
  private int activityAmount;

  private ArrayList<Activity> activities;

  public Operator(String operatorName, String opId, Types.Location location) {
    this.operatorName = operatorName;
    this.opId = opId;
    this.location = location;

    this.activities = new ArrayList<>();
    this.activityAmount = 0;
  }

  public String getOperatorName() {
    return this.operatorName;
  }

  public String getInitial() {
    return this.opId;
  }

  public Types.Location getLocation() {
    return this.location;
  }

  public int getActivityCount() {
    return this.activityAmount;
  }

  public void addActivityCount() {
    this.activityAmount += 1;
  }

  public void addActivity(Activity activity) {
    this.activities.add(activity);
    return;
  }

  public ArrayList<Activity> getOperatorActivities() {
    return this.activities;
  }

  public Activity findActivity(String activityId) {
    activityId = activityId.trim();
    for (Activity activity : activities) {
      if (activity.getActivityId().equalsIgnoreCase(activityId)) {
        return activity;
      }
    }
    return null;
  }

  public Review findReviewId(String reviewId) {
    reviewId = reviewId.trim();
    for (Activity activity : activities) {
      for (Review review : activity.getReviews()) {
        if (review.getReviewId().equalsIgnoreCase(reviewId)) {
          return review;
        }
      }
    }
    return null;
  }
}
