package nz.ac.auckland.se281;

public class Public extends Review {

  private boolean endorsed;

  public Public(String[] details, String reviewId) {
    super(details, reviewId);
    this.endorsed = false;

    if (this.getDetails()[1].equals("y")) {
      this.getDetails()[0] = "Anonymous";
    }
  }

  public void setEndorsed() {
    this.endorsed = true;
  }

  public boolean getEndorsed() {
    return this.endorsed;
  }
}
