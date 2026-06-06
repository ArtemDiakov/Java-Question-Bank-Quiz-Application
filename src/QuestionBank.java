import java.util.ArrayList;
import java.util.List;

public class QuestionBank{
    private String uniqueIdentifier; // Unique identifier of the form moduleIdentifier:bankIdentifier
    private List<Question> questions;

    // Constructor
    public QuestionBank(String moduleIdentifier, String bankIdentifier) {
        this.uniqueIdentifier = moduleIdentifier + ":" + bankIdentifier;
        this.questions = new ArrayList<>();
    }

    // Getter for moduleIdentifier
    public String getModuleIdentifier() {
        // Split the uniqueIdentifier by ":" and return the first part
        return uniqueIdentifier.split(":")[0];
    }

    // Method to add a question to the question bank
    public void addQuestion(Question question) {
        questions.add(question);
    }

    // Method to remove a question from the question bank
    public void removeQuestion(Question question) {
        questions.remove(question);
    }

    // Getter for the uniqueIdentifier attribute
    public String getUniqueIdentifier() {
        return uniqueIdentifier;
    }

    // Method to get all questions
    public List<Question> getAllQuestions() {
        return questions;
    }
}
