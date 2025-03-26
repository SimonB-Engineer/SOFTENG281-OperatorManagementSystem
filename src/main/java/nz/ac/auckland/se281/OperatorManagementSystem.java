package nz.ac.auckland.se281;
import java.util.ArrayList;

public class OperatorManagementSystem {

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  ArrayList<Operator> operators = new ArrayList<>();
  int[] duplicates = new int[Types.Location.values().length];


  public void searchOperators(String keyword) {
    
    if (keyword.trim().equals("*") && operators.size() == 0) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    }

    for (Operator ops: operators) {

      Types.Location locate = ops.getLocation();

      if (keyword.trim().equals("*")) {

        int sum = 0;
        for (int number : duplicates) {
          sum += number;
        }

        if (sum == 0) {
          MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
          break;
        } else if (sum == 1) {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
        } else {
          MessageCli.OPERATORS_FOUND.printMessage("are", "" + sum, "s", ":");
        }
        for (Operator op: operators) {
          MessageCli.OPERATOR_ENTRY.printMessage(op.getOperatorName(), op.getInitial(), op.getLocation().getFullName());
        }
        break;
      }
      
      for (Types.Location location : Types.Location.values()) {
        if (location.getNameEnglish().toLowerCase().contains(keyword.toLowerCase()) 
        || location.getNameTeReo().toLowerCase().contains(keyword.toLowerCase()) 
        || location.getLocationAbbreviation().toLowerCase().contains(keyword.toLowerCase())) {
          keyword = location.getNameEnglish();
        }
      }

      if (locate.getNameEnglish().equalsIgnoreCase(keyword) || locate.getNameTeReo().equalsIgnoreCase(keyword) || locate.getLocationAbbreviation().equalsIgnoreCase(keyword)) {

        if (duplicates[locate.ordinal()] >= 2) {
          
          String format = String.format("%d",duplicates[locate.ordinal()]);
          MessageCli.OPERATORS_FOUND.printMessage("are", format, "s", ":");

          for (Operator op: operators) {

            if (op.getLocation() == locate) {
              MessageCli.OPERATOR_ENTRY.printMessage(op.getOperatorName(), op.getInitial(), op.getLocation().getFullName());
            }
          }
          break;

        } else {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
          MessageCli.OPERATOR_ENTRY.printMessage(ops.getOperatorName(), ops.getInitial(), locate.getFullName());
          break;
        }
      } else if (locate == Types.Location.values()[Types.Location.values().length - 1]) {
        MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
      }
    }
  }


  public void createOperator(String operatorName, String location) {
    // TODO implement
    operatorName = operatorName.trim();
    location = location.trim();

    for (Operator op: operators) {
      Types.Location same = op.getLocation();
      if ((op.getOperatorName().equalsIgnoreCase(operatorName) || same.getNameTeReo().equalsIgnoreCase(location)) && same.getLocationAbbreviation().equalsIgnoreCase(location)) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(operatorName, same.getFullName());
        return;
      }
    }

    if (operatorName.length() >= 3 && Types.Location.fromString(location) != null) {
      Types.Location place = Types.Location.fromString(location);

      String initial = "";
      String[] words = operatorName.split(" ");
      for (String word : words) {
        initial = initial + word.charAt(0);
      }

      int n = 0;
      for (Types.Location check: Types.Location.values()) {
        if (("" + check).equals("" + place)) {
          duplicates[n] = duplicates[n] + 001;
        }
        n++;
      }

      String number_format = String.format("%03d",duplicates[place.ordinal()]);
      String operator_ID = initial + "-" + place.getLocationAbbreviation() + "-" + number_format;

      MessageCli.OPERATOR_CREATED.printMessage(operatorName, operator_ID, place.getFullName());

      Operator op = new Operator(operatorName, operator_ID, place);
      operators.add(op);
    } else {
      MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorName);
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
