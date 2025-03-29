package nz.ac.auckland.se281;
import java.util.ArrayList;

public class OperatorManagementSystem {

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  // ArrayList used to store operators created
  ArrayList<Operator> operators = new ArrayList<>();
  // Array which records the amount of times a specific location has been made
  int[] duplicates = new int[Types.Location.values().length];


  public void searchOperators(String keyword) {
    // Removing extra spaces from string keyword
    keyword = keyword.toLowerCase().trim();
    // Checking the presence of operators with keyword "*" 
    if ((keyword.equals("*") && operators.size() == 0) || keyword.isEmpty()) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
      return;
    }

    for (Operator ops: operators) {

      Types.Location locate = ops.getLocation();
      // Scenario where the keyword is "*" and operators.size() is at least 1
      if (keyword.equals("*")) {
        // Finding the total amount of operators created
        int sum = 0;
        for (int number : duplicates) {
          sum += number;
        }
        // Displaying all operators which were created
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
        return;
      }
      // Checking for substring from keyword inside location and converting it to correct format
      for (Types.Location location : Types.Location.values()) {
        if (location.getNameEnglish().toLowerCase().contains(keyword)) {
          keyword = location.getNameEnglish();
          break;
        } else if (location.getNameTeReo().toLowerCase().contains(keyword)) {
          keyword = location.getNameTeReo();
          break;
        } else if (location.getLocationAbbreviation().toLowerCase().contains(keyword)) {
          keyword = location.getLocationAbbreviation();
          break;
        }
      }
      // Checking if keyword matches with operators
      if (locate.getNameEnglish().equalsIgnoreCase(keyword) || locate.getNameTeReo().equalsIgnoreCase(keyword) || locate.getLocationAbbreviation().equalsIgnoreCase(keyword)) {
        // Displaying operators based on number of times repeated
        if (duplicates[locate.ordinal()] >= 2) {
          
          MessageCli.OPERATORS_FOUND.printMessage("are", "" + duplicates[locate.ordinal()], "s", ":");

          for (Operator op: operators) {

            if (op.getLocation() == locate) {
              MessageCli.OPERATOR_ENTRY.printMessage(op.getOperatorName(), op.getInitial(), op.getLocation().getFullName());
            }
          }
          return;

        } else {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
          MessageCli.OPERATOR_ENTRY.printMessage(ops.getOperatorName(), ops.getInitial(), locate.getFullName());
          return;
        }
      }
      // Checking for substring from keyword inside operator name and then printing it out
      if (ops.getOperatorName().toLowerCase().contains(keyword)) {
        // Integer to record amount of operators contain the keyword
        int name_copy = 0;
        // ArrayList to store operators that contain the keyword
        ArrayList<Operator> operator_copies = new ArrayList<>();
        for (Operator op: operators) {
          if (op.getOperatorName().toLowerCase().contains(keyword)) {
            operator_copies.add(op);
            name_copy++;
          }
        }
        if (name_copy == 1) {
          MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
        } else {
          MessageCli.OPERATORS_FOUND.printMessage("are", "" + name_copy, "s", ":");
        }
        for (Operator op: operator_copies) {
          MessageCli.OPERATOR_ENTRY.printMessage(op.getOperatorName(), op.getInitial(), op.getLocation().getFullName());
        }
        operator_copies.clear();
        return;
      }
      if (operators.indexOf(ops) == operators.size() - 1) {
        MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
      }
    }
  }


  public void createOperator(String operatorName, String location) {
    // Removing extra spaces from input strings
    operatorName = operatorName.trim();
    location = location.trim();
    // Check to see if the operator to be created has aleady been made previously
    for (Operator op: operators) {
      Types.Location same = op.getLocation();
      if (op.getOperatorName().equalsIgnoreCase(operatorName) && 
      (same.getNameEnglish().equalsIgnoreCase(location) || same.getNameTeReo().equalsIgnoreCase(location) || same.getLocationAbbreviation().equalsIgnoreCase(location))) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(operatorName, same.getFullName());
        return;
      }
    }
    // Condition to check whether operatorName is valid
    if (operatorName.length() >= 3 && Types.Location.fromString(location) != null) {
      Types.Location place = Types.Location.fromString(location);
      // Method to gather initials of the operatorName
      String initial = "";
      String[] words = operatorName.split(" ");
      for (String word : words) {
        initial = initial + word.charAt(0);
      }
      // Adding a new record of the specific location being recorded
      int n = 0;
      for (Types.Location check: Types.Location.values()) {
        if (("" + check).equals("" + place)) {
          duplicates[n] = duplicates[n] + 001;
        }
        n++;
      }
      // Setting up the format of the operator_ID
      String number_format = String.format("%03d",duplicates[place.ordinal()]);
      String operator_ID = initial.toUpperCase() + "-" + place.getLocationAbbreviation() + "-" + number_format;

      MessageCli.OPERATOR_CREATED.printMessage(operatorName, operator_ID, place.getFullName());
      // Recording operator and saving it in the operators ArrayList
      Operator op = new Operator(operatorName, operator_ID, place);
      operators.add(op);
    } else {
      if (operatorName.length() < 3) {
        MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
      }
      if (Types.Location.fromString(location) == null) {
        MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
      }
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
