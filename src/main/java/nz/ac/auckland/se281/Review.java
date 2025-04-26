package nz.ac.auckland.se281;

public abstract class Review {

  protected String[] details;
  protected String reviewId;
  protected String name;

  public Review(String[] details, String reviewId) {
    this.details = details;
    this.reviewId = reviewId;
    
    if (this instanceof Public) {
      this.name = "Public";
    } else if (this instanceof Private) {
      this.name = "Private";
    } else {
      this.name = "Expert";
    }
  }

  public abstract int getRating();

  public abstract void setRating(String rating);

  public void CorrectRating() {
    if (this.getRating()<1) {
      this.setRating("1");
    } else if (this.getRating()>5) {
      this.setRating("5");
    }
  }

  public String[] getDetails() {
    return this.details;
  }

  public String getReviewID() {
    return this.reviewId;
  }

  public String getName() {
    return this.name;
  }
}