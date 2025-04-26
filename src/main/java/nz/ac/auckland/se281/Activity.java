package nz.ac.auckland.se281;

import java.util.ArrayList;

public class Activity {
  
  private final String activityName;
  private final Types.ActivityType activityType;
  private final String activityId;
  private final String operatorName;


  private int review_count;
  private ArrayList<Review> reviews;

  public Activity(
    String activityName, 
    Types.ActivityType activityType, 
    String activityId, 
    String operatorName
    ) {
    this.activityName = activityName;
    this.activityType = activityType;
    this.activityId = activityId;
    this.operatorName = operatorName;

    this.reviews = new ArrayList<>();
    this.review_count = 1;
  }

  public String getActivityName() {
    return this.activityName;
  }

  public Types.ActivityType getActivityType() {
    return this.activityType;
  }

  public String getActivityId() {
    return this.activityId;
  }

  public String getActivityOperatorName() {
    return this.operatorName;
  }

  public void addReview(Review details) {
    this.reviews.add(details);
  }

  public ArrayList<Review> getReviews() {
    return this.reviews;
  }

  public int reviewCount() {
    return this.review_count;
  }

  public void reviewCountAdd() {
    this.review_count++;
  }

}
