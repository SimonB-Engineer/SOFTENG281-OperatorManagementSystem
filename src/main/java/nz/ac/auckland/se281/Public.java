package nz.ac.auckland.se281;

public class Public extends Review {

  private boolean endorsed;

  public Public(String[] details, String reviewId) {
    super(details, reviewId);
    this.endorsed = false;
  }

  public void setEndorsed() {
    this.endorsed = true;
  }

  public boolean getEndorsed() {
    return this.endorsed;
  }
}
