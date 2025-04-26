package nz.ac.auckland.se281;

public class Private extends Review {

  private boolean followup;
  private String message;

  public Private(String[] details, String reviewId) {
    super(details,reviewId);
    this.followup = false;
    this.message = null;
  }

  public void setFollowedUp() {
    this.followup = true;
  }
  
  public boolean getFollowedUp() {
    return this.followup;
  }

  public void setMessage(String msg) {
    this.message = msg;
  }

  public String getMessage() {
    return this.message;
  }

  public int getRating() {
    return Integer.valueOf(this.details[2]);
  }

  public void setRating(String rating) {
    this.details[2] = rating;
  }

}