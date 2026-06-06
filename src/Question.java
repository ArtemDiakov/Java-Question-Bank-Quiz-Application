public class Question{
    private String text;
    private QuestionType type;
    private String[] answers; // for single choice questions
    private String[] correctAnswers; // for both single choice and fill-in-the-blank questions

// Constructor
    public Question(String text, QuestionType type, String[] answers, String[] correctAnswers) {
        this.text = text;
        this.type = type;
        this.answers = answers;
        this.correctAnswers = correctAnswers;
    }

    // Getters and Setters
    // Getter method for question type
    public QuestionType getType() {
        return type;
    }

    // Getter method for choices (for single choice questions)
    public String[] getAnswers() {
        return answers;
    }

    // Getter method for correct answers
    public String[] getCorrectAnswer() {
        return correctAnswers;
    }
    public String getText() {return text;}
}
