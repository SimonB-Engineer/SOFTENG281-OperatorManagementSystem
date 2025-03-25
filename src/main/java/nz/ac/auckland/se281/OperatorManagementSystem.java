package nz.ac.auckland.se281;
import java.util.ArrayList;

public class OperatorManagementSystem {

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  ArrayList<String> keep_operatorName = new ArrayList<>();
  ArrayList<String> keep_initial = new ArrayList<>();
  ArrayList<String> keep_number_format = new ArrayList<>();

  public void searchOperators(String keyword) {
    // TODO implement
    int m = 0;
    for (Types.Location locate: Types.Location.values()) {
      if (((locate.getNameEnglish()).equalsIgnoreCase(keyword) || (locate.getNameTeReo()).equalsIgnoreCase(keyword) || (locate.getLocationAbbreviation()).equalsIgnoreCase(keyword)) && duplicates[m] > 0) {
        if (duplicates[m] >= 2) {
          String format = String.format("%d",duplicates[m]);
          MessageCli.OPERATORS_FOUND.printMessage("are", format, "s", ":");
          for (int a = 0; a < duplicates[m]; a++) {
            MessageCli.OPERATOR_ENTRY.printMessage( keep_operatorName.get(a), keep_initial.get(a) + "-" + locate.getLocationAbbreviation() + "-" + keep_number_format.get(a), locate.getFullName());
          }
          break;
        } else {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
          break;
        } 
      } else if (locate == Types.Location.values()[Types.Location.values().length - 1]) {
        MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
      }
      m++;
    }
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
      keep_operatorName.add(operatorName);
      keep_initial.add(initial);
      keep_number_format.add(number_format);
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
