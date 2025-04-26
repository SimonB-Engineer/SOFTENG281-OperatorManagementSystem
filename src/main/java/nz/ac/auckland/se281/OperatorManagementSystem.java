package nz.ac.auckland.se281;

import java.util.ArrayList;

public class OperatorManagementSystem {

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  // ArrayList used to store operators created
  ArrayList<Operator> operators = new ArrayList<>();
  // Array which records the amount of times a specific location has been made
  int[] location_duplicate = new int[Types.Location.values().length];

  public void searchOperators(String keyword) {
    // ArrayList used to store operators containing/ matching keyword
    ArrayList<Operator> operator_match = new ArrayList<>();
    // Removing extra spaces from string keyword
    keyword = keyword.toLowerCase().trim();
    // Checking the presence of operators with keyword "*" 
    if ((keyword.equals("*") && operators.size() == 0) || keyword.isEmpty()) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
      return;
    }
    // Scenario where the keyword is "*" and operators.size() is at least 1
    if (keyword.equals("*")) {
      // Displaying all operators which were created
      if (operators.size() == 1) {
        MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
      } else {
        MessageCli.OPERATORS_FOUND.printMessage("are", "" + operators.size(), "s", ":");
      }
      for (Operator op : operators) {
        MessageCli.OPERATOR_ENTRY.printMessage(
          op.getOperatorName(), 
          op.getInitial(), 
          op.getLocation().getFullName()
          );
      }
      return;
    }
    // loop to determine of each created operators contains or matches the keyword
    for (Operator ops : operators) {
      Types.Location locate = ops.getLocation();
      // Checking if keyword matches with operators
      if (locate.getNameEnglish().toLowerCase().contains(keyword) 
      || locate.getNameTeReo().toLowerCase().contains(keyword) 
      || locate.getLocationAbbreviation().toLowerCase().contains(keyword)) {
        // Adding operator which matches keyword to operator_match ArrayList
        operator_match.add(ops);
        continue;
      }
      // Checking for substring from keyword inside operator name
      if (ops.getOperatorName().toLowerCase().contains(keyword)) {
        // Adding operator which name contains keyword to operator_match ArrayList
        operator_match.add(ops);
        continue;
      }
    }
    // Displaying number of matching operators depending on the amount
    if (operator_match.size() >= 2) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "" + operator_match.size(), "s", ":");
      // Loop to print out all operators inside ArrayList operator_match
      for (Operator op : operator_match) {
        MessageCli.OPERATOR_ENTRY.printMessage(
          op.getOperatorName(), 
          op.getInitial(), 
          op.getLocation().getFullName()
          );
      }
    } else if (operator_match.size() == 1) {
      // Grab singular operator inside operator_match ArrayList
      Operator op = operator_match.get(0);
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
      MessageCli.OPERATOR_ENTRY.printMessage(
        op.getOperatorName(), 
        op.getInitial(), 
        op.getLocation().getFullName()
        );
    } else {
      // Scenario where no operators match or contain the keyword
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    }
  }

  public void createOperator(String operatorName, String location) {
    // Removing extra spaces from input strings
    operatorName = operatorName.trim();
    location = location.trim();
    // Check to see if the operator to be created has aleady been made previously
    for (Operator op : operators) {
      Types.Location same = op.getLocation();
      if (op.getOperatorName().equalsIgnoreCase(operatorName) 
      && (same.getNameEnglish().equalsIgnoreCase(location) 
      || same.getNameTeReo().equalsIgnoreCase(location) 
      || same.getLocationAbbreviation().equalsIgnoreCase(location))) {
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
          operatorName, 
          same.getFullName()
          );
        return;
      }
    }
    // Condition to check whether operatorName is valid
    if (operatorName.length() >= 3 && Types.Location.fromString(location) != null) {
      Types.Location place = Types.Location.fromString(location);
      // Method to gather initials of the operatorName
      String initial = "";
      String[] words = operatorName.split("\\s+");
      for (String word : words) {
        initial += word.charAt(0);
      }
      // Adding a new record of the specific location being recorded
      int n = 0;
      for (Types.Location check : Types.Location.values()) {
        if (("" + check).equals("" + place)) {
          location_duplicate[n] += 001;
        }
        n++;
      }
      // Setting up the format of the operator_ID
      String number_format = String.format("%03d", location_duplicate[place.ordinal()]);
      String operator_ID = initial.toUpperCase() + 
      "-" + 
      place.getLocationAbbreviation() + 
      "-" + 
      number_format;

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
    for (Operator op : operators) {
      // Check if operatorId input matches with another created operator
      if (op.getInitial().equalsIgnoreCase(operatorId)) {
        // Checking how many activities are under that operator 
        // and outputting a message based on that number
        if (op.getActivityCount() == 0) {
          MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
          return;
        }
        if (op.getActivityCount() >= 2) {
          MessageCli.ACTIVITIES_FOUND.printMessage("are", "" + op.getActivityCount(), "ies", ":");
        } else {
          MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
        } 
        // Printing out all the activities under that operator
        for (Activity activity : op.getOperatorActivities()) {
          MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getActivityName(), 
            activity.getActivityId(), 
            "" + activity.getActivityType(), 
            op.getOperatorName()
            );
        }
        return;
      }
    }
    // Invalid operatorId input from user
    MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    // Removing surrounding spaces from each input
    activityName = activityName.trim();
    activityType = activityType.trim();
    operatorId = operatorId.trim();
    // Checking for valid activity name
    if (activityName.length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }
    // Checking to see if the operatorId input exists 
    for (Operator op : operators) {
      if (op.getInitial().equalsIgnoreCase(operatorId)) {
        // Adding a record of an activity being created for the specific operator
        op.addActivityCount();
        // Creating the format of the activity_ID
        String number_format = String.format("%03d", op.getActivityCount());
        String activityId = op.getInitial() + "-" + number_format;
        // Finding the type of activity the activity provided is based on the ActivityType enum
        Types.ActivityType typeActivity = Types.ActivityType.fromString(activityType);

        MessageCli.ACTIVITY_CREATED.printMessage(
          activityName, activityId, 
          "" + typeActivity, 
          op.getOperatorName()
          );
        // Recording made activity for specific operator
        Activity activity = new Activity(
          activityName, 
          typeActivity, 
          activityId, 
          op.getOperatorName()
          );
        op.addActivity(activity);
        return;
      }
    }
    // No matching operatorId
    MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
  }

  public void searchActivities(String keyword) {
    // Removing surrounding spaces from keyword
    keyword = keyword.toLowerCase().trim();
    // Scenario where keyword is "*"
    if (keyword.equals("*")) {
      // Finding the total number of activities across all operators
      int totalActivities = 0;
      for (Operator op : operators) {
        totalActivities += op.getOperatorActivities().size();
      }
      // Printing out messages based on the number of total activities
      if (totalActivities == 0) {
        MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
        return;
      }
      if (totalActivities >= 2) {
        MessageCli.ACTIVITIES_FOUND.printMessage("are", "" + totalActivities, "ies", ":");
      } else {
        MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
      }
      // Printing out all activities
      for (Operator op : operators) {
        for (Activity activity : op.getOperatorActivities()) {
          MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getActivityName(), 
            activity.getActivityId(), 
            "" + activity.getActivityType(), 
            op.getOperatorName()
            );
        }
      }
      return;
    }
    // ArrayList to store activities which contains keyword
    ArrayList<Activity> activityMatch = new ArrayList<>();
    // Check to see if activity name, activity type, or operator location contains keyword
    for (Operator op : operators) {
      for (Activity activity : op.getOperatorActivities()) {
        // Check if keyword is inside activity name or activity type
        if (activity.getActivityName().toLowerCase().contains(keyword) 
        || ("" + activity.getActivityType()).toLowerCase().contains(keyword)) {
          activityMatch.add(activity);
          continue;
        }
        Types.Location locate = op.getLocation();
        // Check if operator location contains the keyword
        if (locate.getNameEnglish().toLowerCase().contains(keyword) 
        || locate.getNameTeReo().toLowerCase().contains(keyword) 
        || locate.getLocationAbbreviation().toLowerCase().contains(keyword)) {
          activityMatch.add(activity);
          continue;
        }
      }
    }
    // Printing out number of activities found message
    if (activityMatch.size() >= 2) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "" + activityMatch.size(), "ies", ":");
    } else if (activityMatch.size() == 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
    } else {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
      return;
    }
    // Print out all activities which match or contain the keyword
    for (Activity activity : activityMatch) {
      MessageCli.ACTIVITY_ENTRY.printMessage(
        activity.getActivityName(), 
        activity.getActivityId(), 
        "" + activity.getActivityType(), 
        activity.getActivityOperatorName()
        );
    }
  }

  public void addPublicReview(String activityId, String[] options) {
    // Initialize activity value
    Activity valid = null;
    for (Operator op : operators) {
      // Calling findActivity function from Operator class to check if activityId is valid
      valid = op.findActivity(activityId);
      // If activityId has been found early, then break the loop
      if (valid != null) {
        break;
      }
    }
    if (valid != null) {
      // Creating reviewId format
      activityId += "-R" + valid.reviewCount();
      MessageCli.REVIEW_ADDED.printMessage("Public", activityId, valid.getActivityName());
      // Creating new review class instance based on added review
      Review review = new Public(options, activityId);
      // Changing rating number if it is not in range
      review.correctRating();
      // Storing review in an ArrayList inside the activity instance
      valid.addReview(review);
      // Recording the amount of reviews added for specific activity
      valid.reviewCountAdd();
      return;
    }
    // Message prints out if activityId is not valid
    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void addPrivateReview(String activityId, String[] options) {
    // Initialize activity value
    Activity valid = null;
    for (Operator op : operators) {
      // Calling findActivity function from Operator class to check if activityId is valid
      valid = op.findActivity(activityId);
      // If activityId has been found early, then break the loop
      if (valid != null) {
        break;
      }
    }
    if (valid != null) {
      // Creating reviewId format
      activityId += "-R" + valid.reviewCount();
      MessageCli.REVIEW_ADDED.printMessage("Private", activityId,valid.getActivityName());
      // Creating new review class instance based on added review
      Review review = new Private(options, activityId);
      // Changing rating number if it is not in range
      review.correctRating();
      // Storing review in an ArrayList inside the activity instance
      valid.addReview(review);
      // Recording the amount of reviews added for specific activity
      valid.reviewCountAdd();
      return;
    }
    // Message prints out if activityId is not valid
    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void addExpertReview(String activityId, String[] options) {
    // Initialize activity value
    Activity valid = null;
    for (Operator op : operators) {
      // Calling findActivity function from Operator class to check if activityId is valid
      valid = op.findActivity(activityId);
      // If activityId has been found early, then break the loop
      if (valid != null) {
        break;
      }
    }
    if (valid != null) {
      // Creating reviewId format
      activityId += "-R" + valid.reviewCount();
      MessageCli.REVIEW_ADDED.printMessage("Expert", activityId,valid.getActivityName());
      // Creating new review class instance based on added review
      Review review = new Expert(options, activityId);
      // Changing rating number if it is not in range
      review.correctRating();
      // Storing review in an ArrayList inside the activity instance
      valid.addReview(review);
      // Recording the amount of reviews added for specific activity
      valid.reviewCountAdd();
      return;
    }
    // Message prints out if activityId is not valid
    MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
  }

  public void displayReviews(String activityId) {
    // Initialize activity value
    Activity review = null;
    for (Operator op : operators) {
      // Calling findActivity function from Operator class to check if activityId is valid
      review = op.findActivity(activityId);
      // If activityId has been found early, then break the loop
      if (review != null) {
        break;
      }
    }
    // Check to see if activityId was ever found
    if (review == null) {
      MessageCli.ACTIVITY_NOT_FOUND.printMessage(activityId);
      return;
    }
    // Printing out message based on the number of reviews under activity
    if (review.reviewCount() == 1) {
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", review.getActivityName());
      return;
    } else if (review.reviewCount() == 2) {
      MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", review.getActivityName());
    } else {
      MessageCli.REVIEWS_FOUND.printMessage(
        "are",
        "" + (review.reviewCount()-1),
        "s",
        review.getActivityName()
        );
    }
    for (Review rate : review.getReviews()) {
      // Printing format for expert reviews
      if (rate instanceof Expert) {
        // Polymorph rate variable to expert class
        Expert analysis = (Expert) rate;
        MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          analysis.getDetails()[1],
          "5",
          "" + analysis.getName(),
          analysis.getReviewId(),analysis.getDetails()[0]
          );
        MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(analysis.getDetails()[2]);
        // Checking to see if the activity is recommended
        if (analysis.getDetails()[3].equals("y")) {
          MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
        }
        // Printing out the images if they do exist
        if (analysis.getImageArray().size() >= 1) {
          MessageCli.REVIEW_ENTRY_IMAGES.printMessage(analysis.getImages());
        }
      } else {
        // Checking if public reviewer wants to be anonymous
        if (rate.getDetails()[1].equals("y")) {
          rate.getDetails()[0] = "Anonymous";
        }
        MessageCli.REVIEW_ENTRY_HEADER.printMessage(
          rate.getDetails()[2],
          "5",
          "" + rate.getName(),
          rate.getReviewId(),rate.getDetails()[0]
          );
        MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(rate.getDetails()[3]);
        // Checking if the review is public and has been endorsed
        if (rate instanceof Public) {
          // Polymorph rate variable to public class
          Public analysis = (Public) rate;
          if (analysis.getEndorsed()) {
            MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
          }
        } else {
          // Polymorph rate variable to private class
          Private analysis = (Private) rate;
          // Checking if private review has a follow-up message
          if (analysis.getMessage() != null) {
            MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(analysis.getMessage());
          } else {
            // Printing statement based on whether the private review requests a follow-up or not
            if (analysis.getDetails()[4].equals("y")) {
              MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(analysis.getDetails()[1]);
            } else {
              MessageCli.REVIEW_ENTRY_RESOLVED.printMessage("-");
            }
          }
        }
      }
    }
  }
  
  public void endorseReview(String reviewId) {
    // Initialize review value
    Review review = null;
    for (Operator op : operators) {
      // Calling findActivity function from Operator class to check if activityId is valid
      review = op.findReviewId(reviewId);
      // If activityId has been found early, then break the loop
      if (review != null) {
        break;
      }
    }
    if (review != null) {
      // Only public reviews are allowed to be endorsed
      if (review instanceof Public) {
        // Polymorph review variable to public class
        Public rate = (Public) review;
        MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
        // Calling function in Review class which makes evaluated value true
        rate.setEndorsed();
        return;
      } else {
        // Print statement which displays if reviewId provided is not public
        MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
        return;
      }
    }
    // Print statement which runs if reviewId is not valid
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void resolveReview(String reviewId, String response) {
    // Initialize review value
    Review review = null;
    for (Operator op : operators) {
      // Calling findActivity function from Operator class to check if activityId is valid
      review = op.findReviewId(reviewId);
      // If activityId has been found early, then break the loop
      if (review != null) {
        break;
      }
    }
    if (review != null) {
      // Only private reviews can be resolved
      if (review instanceof Private) {
        // Polymorph review variable to private class
        Private rate = (Private) review;
        MessageCli.REVIEW_RESOLVED.printMessage(reviewId);
        // Providing follow-up response to the private review
        rate.setMessage(response);
        // Calling function in Review class which makes evaluated value true
        rate.setFollowedUp();
        return;
      } else {
        // Print statement which displays if reviewId provided is not private
        MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
        return;
      }
    }
    // Print statement which runs if reviewId is not valid
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // Initialize review value
    Review review = null;
    for (Operator op : operators) {
      // Calling findActivity function from Operator class to check if activityId is valid
      review = op.findReviewId(reviewId);
      // If activityId has been found early, then break the loop
      if (review != null) {
        break;
      }
    }
    if (review != null) {
      // Can only upload review images to expert reviews
      if (review instanceof Expert) {
        // Polymorph review variable to expert class
        Expert rate = (Expert) review;
        MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
        // Adding review image to ArrayList in Review class
        rate.addImage(imageName);
        return;
      } else {
        // Print statement which displays if reviewId provided is not expert
        MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
        return;
      }
    }
    // Print statement which runs if reviewId is not valid
    MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
  }

  public void displayTopActivities() {
    // Initializing storing values
    Activity highestActivity = null;
    int highestRating = 0;
    // Multiple for loops to find highest rated activity on average per location
    for (Types.Location location : Types.Location.values()) {
      for (Operator op : operators) {
        // Checking for operators in the same location
        if (op.getLocation() == location) {
          for (Activity activity : op.getOperatorActivities()) {
            // Initializing values for number of reviews (total) 
            // and summed ratings (rating) for each activity
            int total = 0;
            int rating = 0;
            for (Review review : activity.getReviews()) {
              // Private ratings not included in the calculation
              if (!(review instanceof Private)) {
                rating += review.getRating();
                total++;
              }
            }
            // Calculate average rating if there are any reviews in the activity
            if (total > 0) {
              int average_rating = rating / total;
              // Checking if the average rating of this activity is 
              // the highest across all other activities in said location
              if (average_rating > highestRating) {
                // Setting highest rating and highest activity to new highest
                highestRating = average_rating;
                highestActivity = activity;
              }
            }
          }
        }
      }
      if (highestActivity == null) {
        // No activities were found in the given location
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
      } else {
        // Print statement showing the highest rated activity in a specific location
        MessageCli.TOP_ACTIVITY.printMessage(
          location.getFullName(),
          highestActivity.getActivityName(),
          "" + highestRating
          );
      }
    }
  }
}