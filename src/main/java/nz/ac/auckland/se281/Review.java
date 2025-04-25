package nz.ac.auckland.se281;
import java.util.ArrayList;

public abstract class Review {

  protected String[] details;
  protected String reviewId;

  private ArrayList<String> images;

  public Review(String[] details, String reviewId) {
    this.details = details;
    this.reviewId = reviewId;

    this.images = new ArrayList<>();
  }

  public String[] getDetails() {
    return this.details;
  }

  public String getReviewID() {
    return this.reviewId;
  }

  public void addImage(String imageName) {
    images.add(imageName);
  }

  public ArrayList<String> getImageArray() {
    return this.images;
  }

  public String getImages() {
    String pictures = String.join(",", images);
    return pictures;
  }

}