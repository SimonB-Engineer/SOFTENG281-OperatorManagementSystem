package nz.ac.auckland.se281;
import java.util.ArrayList;

public class Review {

  private String[] details;
  private String reviewId;
  private String reviewType;
  private boolean evaluated;

  private ArrayList<String> images;

  public Review(String[] details, String reviewId, String reviewType) {
    this.details = details;
    this.reviewId = reviewId;
    this.reviewType = reviewType;
    this.evaluated = false;

    this.images = new ArrayList<>();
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