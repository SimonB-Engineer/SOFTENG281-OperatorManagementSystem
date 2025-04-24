package nz.ac.auckland.se281;

public class Review {

  private String[] details;
  private String reviewId;
  private String reviewType;

  public Review(String[] details, String reviewId, String reviewType) {
    this.details = details;
    this.reviewId = reviewId;
    this.reviewType = reviewType;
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


}