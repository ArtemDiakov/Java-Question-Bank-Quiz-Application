import java.util.ArrayList;
import java.util.List;

public class QuestionBankRegistry {
    private List<QuestionBank> uniqueIdentifiers;

    // Constructor
    public QuestionBankRegistry() {
        this.uniqueIdentifiers = new ArrayList<>();
    }



    // Method to add a unique identifier
    public void addUniqueIdentifier(QuestionBank identifier) {
        uniqueIdentifiers.add(identifier);
    }

    // Method to retrieve all unique identifiers
    public List<QuestionBank> getAllUniqueIdentifiers() {
        return new ArrayList<>(uniqueIdentifiers); // Return a copy to prevent modification of the original list
    }

    // Method to delete a question bank if it has no questions
    public void deleteQuestionBankIfEmpty(QuestionBank questionBank) {
        if (questionBank != null && questionBank.getAllQuestions().isEmpty()) {
            uniqueIdentifiers.remove(questionBank);
            System.out.println("Question bank deleted successfully.");
        } else {
            System.out.println("Question bank has questions and cannot be deleted.");
        }
    }

    // Method to get a QuestionBank by its unique identifier
    public QuestionBank getQuestionBankByUniqueIdentifier(String uniqueIdentifier) {
        for (QuestionBank questionBank : uniqueIdentifiers) {
            if (questionBank.getUniqueIdentifier().equals(uniqueIdentifier)) {
                return questionBank;
            }
        }
        return null; // Return null if no matching QuestionBank is found
    }
}
