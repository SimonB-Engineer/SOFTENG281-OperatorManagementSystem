package nz.ac.auckland.se281;
import java.util.ArrayList;

public class Expert extends Review {

  private ArrayList<String> images;

  public Expert(String[] details, String reviewId) {
    super(details,reviewId);
    this.images = new ArrayList<>();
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

  public int getRating() {
    return Integer.valueOf(this.details[1]);
  }

  public void setRating(String rating) {
    this.details[1] = rating;
  }

}