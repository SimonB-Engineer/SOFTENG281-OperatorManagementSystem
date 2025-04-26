package nz.ac.auckland.se281;

public class Public extends Review {

  private boolean endorsed;

  public Public(String[] details, String reviewId) {
    super(details,reviewId);
    this.endorsed = false;
  }

  public void setEndorsed() {
    this.endorsed = true;
  }

  public boolean getEndorsed() {
    return this.endorsed;
  }

  public int getRating() {
    return Integer.valueOf(this.details[2]);
  }

  public void setRating(String rating) {
    this.details[2] = rating;
  }

}