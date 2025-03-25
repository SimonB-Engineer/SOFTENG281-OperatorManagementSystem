package nz.ac.auckland.se281;

public class OperatorManagementSystem {

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    // TODO implement
    System.out.println("There are no matching operators found.");
  }

  int[] duplicates = new int[8];
  public void createOperator(String operatorName, String location) {
    // TODO implement
    operatorName = operatorName.trim();
    location = location.trim();

    if (operatorName.length() >= 3 && Types.Location.fromString(location) != null) {
      char initials = operatorName.charAt(0);
      String initial = "" + initials;
      Types.Location place = Types.Location.fromString(location);

      int i = 0;
      for (char capital: operatorName.toCharArray()) {
        i++;
        if (capital == 32) {
          initial = initial + operatorName.charAt(i);
        }
      }

      int n = 0;

      for (Types.Location check: Types.Location.values()) {
        if (("" + check).equals("" + place)) {
          duplicates[n] = duplicates[n] + 001;
        }
        n++;
      }

      String number_format = String.format("%03d",duplicates[place.ordinal()]);
      MessageCli.OPERATOR_CREATED.printMessage(operatorName, initial + "-" + place.getLocationAbbreviation() + "-" + number_format, place.getFullName());
    }
  }

  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
