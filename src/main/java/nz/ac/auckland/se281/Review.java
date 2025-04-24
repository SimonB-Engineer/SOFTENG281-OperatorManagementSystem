package nz.ac.auckland.se281;

public class Review {

  private String[] details;
  private String reviewId;
  private String reviewType;
  private boolean evaluated;

  public Review(String[] details, String reviewId, String reviewType) {
    this.details = details;
    this.reviewId = reviewId;
    this.reviewType = reviewType;
    this.evaluated = false;
  }

  public String[] getDetails() {
    return this.details;
  }

  public String getReviewID() {
    return this.reviewId;
  }

  public String getReviewType() {
    return this.reviewType;
  }

  public void setEvaluated() {
    this.evaluated = true;
  }

  public boolean getEvaluated() {
    return this.evaluated;
  }

}