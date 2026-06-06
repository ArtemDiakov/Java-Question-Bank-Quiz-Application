import java.util.*;
import java.io.*;


public class QuizApplication {
    private static ModuleIdentifier moduleIdentifier;
    private static BankIdentifier bankIdentifier;
    private static QuestionBankRegistry questionBankRegistry;

    public static void main(String[] args) {
         moduleIdentifier = new ModuleIdentifier();
         bankIdentifier = new BankIdentifier();
         questionBankRegistry = new QuestionBankRegistry();
        displayMainMenu();
    }

    ////////////////////////////////// Main Menu//////////////////////////////////////////////////
    public static void displayMainMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========== Quiz Program ==========");
            System.out.println("1. Teacher Menu");
            System.out.println("2. Student Menu");
            System.out.println("3. Exit");
            System.out.println("===================================");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displayTeacherMenu();
                    break;
                case 2:
                    displayStudentMenu();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        } while (choice != 3);

        scanner.close();
    }

    ////////////////////////////////// Teacher Menu//////////////////////////////////////////////////
    public static void displayTeacherMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========== Teacher Menu ==========");
            System.out.println("1. Create Question Bank");
            System.out.println("2. List Question Banks");
            System.out.println("3. Go to Question Banks");
            System.out.println("4. List all question bank for a specific module");
            System.out.println("5. Write to a file");
            System.out.println("6. Back to Main Menu");
            System.out.println("===================================");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    createQuestionBank();
                    break;
                case 2:
                    // List Question Banks
                    listAllUniqueIdentifiers();
                    break;
                case 3:
                    // Go to Question Banks
                    goToQuestionBank();
                    break;
                case 4:
                    listQuestionBanksForModule();
                    break;
                case 5:
                    writeToTextFile();
                    break;
                case 6:
                    System.out.println("Returning to Main Menu...");
                    displayMainMenu();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        } while (choice != 6);

        scanner.close();
    }

    ////////////////////////////// Submenu for creating a question bank//////////////////////////////////
    public static void displayCreateQuestionBankSubMenu(QuestionBank uniqueIdentifier) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========== Create Question Bank Submenu ==========");
            System.out.println("1. Add Single Choice Question");
            System.out.println("2. Add Fill-in-the-Blank Question");
            System.out.println("3. Remove the question");
            System.out.println("4. List all the questions");
            System.out.println("5. Delete Question Bank");
            System.out.println("6. Back to Teacher Menu");
            System.out.println("===================================");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addSingleChoiceQuestion(uniqueIdentifier);
                    break;
                case 2:
                    addFillInTheBlankQuestion(uniqueIdentifier);
                    break;
                case 3:
                    removeQuestionFromQuestionBank(uniqueIdentifier);
                    break;
                case 4:
                    listQuestionsInQuestionBank(uniqueIdentifier);
                    break;
                case 5:
                    deleteQuestionBankIfEmpty(uniqueIdentifier);
                    displayTeacherMenu();
                    break;
                case 6:
                    System.out.println("Returning to Teacher Menu...");
                    displayTeacherMenu();
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        } while (choice != 6);

        scanner.close();
    }

    ///////////////////////////////// Student Menu////////////////////////////////////////////////
    public static void displayStudentMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========== Student Menu ==========");
            System.out.println("1. List Question Banks for Module");
            System.out.println("2. Back to Main Menu");
            System.out.println("===================================");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    listAndNavigateToQuestionBank();
                    break;
                case 2:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        } while (choice != 2);

        scanner.close();
    }

    ////////////////////////////// Creating a question bank FUNCTIONS//////////////////////////////////
    // Method for adding a single choice question
    public static void addSingleChoiceQuestion(QuestionBank questionBank) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the question text:");
        String questionText = scanner.nextLine();

        int numChoices;
        do {
            System.out.println("Enter the number of choices (1-10):");
            numChoices = scanner.nextInt();
            scanner.nextLine(); // Consume newline character
            if (numChoices<0 || numChoices>10){
                System.out.println("Please enter the value between 1-10");
            }
        }while(numChoices<0 || numChoices>10);


        String[] choices = new String[numChoices];

        for (int i = 0; i < numChoices; i++) {
            System.out.println("Enter choice " + (i + 1) + ":");
            choices[i] = scanner.nextLine();
        }

        int correctChoiceIndex;
        do {
            System.out.println("Enter the index of the correct choice (1-" + numChoices + "):");
            correctChoiceIndex = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            if (correctChoiceIndex < 1 || correctChoiceIndex > numChoices) {
                System.out.println("Invalid choice index. Please enter a number between 1 and " + numChoices + ".");
            }
        } while (correctChoiceIndex < 1 || correctChoiceIndex > numChoices);

        String[] correctAnswer = {choices[correctChoiceIndex - 1]};

        Question question = new Question(questionText, QuestionType.SINGLE_CHOICE, choices, correctAnswer);

        // Add the question to the question bank
        questionBank.addQuestion(question);

        System.out.println("Single choice question added successfully to question bank " + questionBank.getUniqueIdentifier() + "!");
    }


    // Method for adding a fill-in-the-blank question
    public static void addFillInTheBlankQuestion(QuestionBank questionBank) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the question text with blanks (use '[BLANK]' for each blank):");
        String questionText = scanner.nextLine();

        System.out.println("Enter the correct answers for the blanks (comma-separated):");
        String[] correctAnswers = scanner.nextLine().toLowerCase().split(",");
        for (int i = 0; i < correctAnswers.length; i++) {
            correctAnswers[i] = correctAnswers[i].trim(); // Trim each answer
        }

        // Create the fill-in-the-blank question
        Question question = new Question(questionText, QuestionType.FILL_IN_THE_BLANK, null, correctAnswers);

        // Add the question to the specified question bank
        questionBank.addQuestion(question);

        System.out.println("Fill-in-the-blank question added successfully!");
    }

    //Main body for validation checks before creating a Question bank
    public static void createQuestionBank() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Creating a new question bank...");

        // Prompt the user for module identifier
        String moduleIdentifierInput = promptModuleIdentifier(scanner);

        // Prompt the user for bank identifier
        String bankIdentifierInput = promptBankIdentifier(scanner, moduleIdentifierInput);

        // Check if the combination of module identifier and bank identifier already exists
        String uniqueIdentifier = moduleIdentifierInput + ":" + bankIdentifierInput;
        if (bankIdentifier.isBankIdentifierInUse(moduleIdentifierInput, bankIdentifierInput)) {
            System.out.println("Error: Question bank with identifier '" + uniqueIdentifier + "' already exists.");
            displayTeacherMenu();
        }

        // Add module identifier if it doesn't exist
        if (!moduleIdentifier.isModuleIdentifierInUse(moduleIdentifierInput)) {
            moduleIdentifier.addModuleIdentifier(moduleIdentifierInput);
        }

        // Add bank identifier
        bankIdentifier.addBankIdentifier(moduleIdentifierInput, bankIdentifierInput);

        // Create the question bank with valid identifiers
        QuestionBank questionBank = new QuestionBank(moduleIdentifierInput, bankIdentifierInput);

        // Add the question bank to the registry
        questionBankRegistry.addUniqueIdentifier(questionBank);

        System.out.println("Question bank created successfully!");
        displayCreateQuestionBankSubMenu(questionBank);
    }



    //Take input for the ModuleID and validate
    public static String promptModuleIdentifier(Scanner scanner) {
        String moduleIdentifierInput;
        do {
            System.out.println("Enter Module Identifier (maximum 7 characters):");
            moduleIdentifierInput = scanner.nextLine().toLowerCase();

            // Check if module identifier is valid
            if (moduleIdentifierInput.length() > 7) {
                System.out.println("Module identifier exceeds maximum length of 7 characters.");
            }
        } while (moduleIdentifierInput.length() > 7);
        return moduleIdentifierInput;
    }


    //Take input for BankID and validate
    public static String promptBankIdentifier(Scanner scanner, String moduleIdentifier) {
        String bankIdentifierInput;
        do {
            System.out.println("Enter Bank Identifier (maximum 15 characters):");
            bankIdentifierInput = scanner.nextLine();

            // Check if bank identifier is valid
            if (bankIdentifierInput.length() > 15) {
                System.out.println("Bank identifier exceeds maximum length of 15 characters.");
            }
            if (bankIdentifier.isBankIdentifierInUse(moduleIdentifier, bankIdentifierInput)) {
                System.out.println("Bank identifier already in use for the specified module.");
            }
        } while (bankIdentifierInput.length() > 15 || bankIdentifier.isBankIdentifierInUse(moduleIdentifier, bankIdentifierInput));
        return bankIdentifierInput;
    }

    ////////////////////////////// Go to Question Banks FUNCTIONS//////////////////////////////////
    // Search for Question Banks
    public static void goToQuestionBank() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the unique identifier of the question bank:");
        String uniqueIdentifier = scanner.nextLine();

        boolean found = false;

        List<QuestionBank> allQuestionBanks = questionBankRegistry.getAllUniqueIdentifiers();
        for (QuestionBank questionBank : allQuestionBanks) {
            if (questionBank.getUniqueIdentifier().equals(uniqueIdentifier)) {
                found = true;
                System.out.println("Successfully navigated to question bank: " + uniqueIdentifier);
                displayCreateQuestionBankSubMenu(questionBank);
                break;
            }
        }

        if (!found) {
            System.out.println("Error: Question bank with unique identifier '" + uniqueIdentifier + "' not found.");
        }
    }

    // Function to list all available unique identifiers
    public static void listAllUniqueIdentifiers() {
        List<QuestionBank> allIdentifiers = questionBankRegistry.getAllUniqueIdentifiers();

        System.out.println("Available Unique Identifiers:");
        for (QuestionBank questionBank : allIdentifiers) {
            System.out.println(questionBank.getUniqueIdentifier());
        }
    }


    //List all the questions in the current question bank
    public static void listQuestionsInQuestionBank(QuestionBank questionBank) {
        List<Question> questions = questionBank.getAllQuestions();
        if (!questions.isEmpty()) {
            System.out.println("Questions in Question Bank " + questionBank.getUniqueIdentifier() + ":");
            for (int i = 0; i < questions.size(); i++) {
                System.out.println((i + 1) + ". " + questions.get(i).getText());
            }
        } else {
            System.out.println("No questions found in the question bank.");
        }
    }

    //remove one question form the question bank
    public static void removeQuestionFromQuestionBank(QuestionBank questionBank) {
        List<Question> questions = questionBank.getAllQuestions();
        if (!questions.isEmpty()) {
            System.out.println("Questions in Question Bank " + questionBank.getUniqueIdentifier() + ":");
            for (int i = 0; i < questions.size(); i++) {
                System.out.println((i + 1) + ". " + questions.get(i).getText());
            }

            // Ask the user for the index of the question to remove
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the index of the question to remove: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            if (choice >= 1 && choice <= questions.size()) {
                // Remove the selected question
                Question questionToRemove = questions.get(choice - 1);
                questionBank.removeQuestion(questionToRemove);
                System.out.println("Question removed successfully.");
            } else {
                System.out.println("Invalid choice. No question removed.");
            }
        } else {
            System.out.println("No questions found in the question bank.");
        }
    }

    //Delete the entire question bank if empty
    public static void deleteQuestionBankIfEmpty(QuestionBank questionBank) {
        Scanner scanner = new Scanner(System.in);

        if (questionBank != null && questionBank.getAllQuestions().isEmpty()) {
            // Retrieve the module identifier from the question bank
            String moduleIdentifier = questionBank.getModuleIdentifier();

            // Prompt the user for confirmation
            System.out.println("Are you sure you want to delete the question bank? (yes/no)");
            String confirmation = scanner.nextLine().toLowerCase();

            if (confirmation.equals("yes")) {
                // Delete the question bank
                questionBankRegistry.deleteQuestionBankIfEmpty(questionBank);

                // Remove the current question bank from the bank identifier
                bankIdentifier.removeBankIdentifier(moduleIdentifier, questionBank.getUniqueIdentifier());

                System.out.println("Question bank deleted successfully.");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("Question bank has questions and cannot be deleted.");
        }
    }

    //List all the question banks that correspond to the specific module (input)
    public static void listQuestionBanksForModule() {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the module identifier
        System.out.println("Enter the module identifier:");
        String moduleIdentifier = scanner.nextLine();

        // Retrieve the set of bank identifiers associated with the module
        Set<String> bankIdentifiers = bankIdentifier.getBankIdentifiersForModule(moduleIdentifier);

        if (!bankIdentifiers.isEmpty()) {
            System.out.println("Question Banks associated with Module " + moduleIdentifier + ":");
            for (String bankIDs : bankIdentifiers) {
                System.out.println(bankIDs);
            }
        } else {
            System.out.println("No question banks found for module " + moduleIdentifier);
        }
    }

    /////////////////////////////////// Student menu Functions ///////////////////////////////////////

    // List and navigate to the question bank
    public static void listAndNavigateToQuestionBank() {
        Scanner scanner = new Scanner(System.in);

        // Check if there are no unique identifiers in the registry
        List<QuestionBank> allQuestionBanks = questionBankRegistry.getAllUniqueIdentifiers();
        if (allQuestionBanks.isEmpty()) {
            System.out.println("There are no question banks available.");
            displayStudentMenu();
        }

        // List all available unique identifiers
        listAllUniqueIdentifiers();

        // Prompt the user to input the unique identifier
        System.out.println("Enter the unique identifier (moduleIdentifier:bankIdentifier) of the question bank you want to navigate to:");
        String uniqueIdentifier = scanner.nextLine();

        // Find the question bank with the specified unique identifier
        boolean found = false;
        for (QuestionBank questionBank : allQuestionBanks) {
            if (questionBank.getUniqueIdentifier().equals(uniqueIdentifier)) {
                found = true;
                System.out.println("Successfully navigated to question bank: " + uniqueIdentifier);
                startQuizSession(questionBank, scanner);
                break;
            }
        }

        // Display error message if the specified unique identifier is not found
        if (!found) {
            System.out.println("Error: Question bank with unique identifier '" + uniqueIdentifier + "' not found.");
        }
    }

    public static void startQuizSession(QuestionBank questionBank, Scanner scanner) {
        System.out.println("Starting quiz session for question bank: " + questionBank.getUniqueIdentifier());

        /////////// Loop until a valid input is provided///////
        int numberOfQuestions = 0;
        boolean validInput = false;

        while (!validInput) {
            // Prompt the student for the number of questions to display
            System.out.print("Enter the number of questions to display: ");
            String input = scanner.nextLine();

            try {
                numberOfQuestions = Integer.parseInt(input);
                if (numberOfQuestions <= 0) {
                    System.out.println("Please enter a positive number.");
                } else {
                    validInput = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }/////////////////////////////////////////////////////////////

        // Ensure that numberOfQuestions is not greater than the number of questions in the bank
        int maxQuestions = questionBank.getAllQuestions().size();
        if (numberOfQuestions > maxQuestions) {
            numberOfQuestions = maxQuestions;
        }

        // Shuffle the questions to display them in random order
        List<Question> shuffledQuestions = new ArrayList<>(questionBank.getAllQuestions());
        Collections.shuffle(shuffledQuestions);

        // Initialize variables for tracking quiz progress
        boolean quizSessionActive = true;
        int currentQuestionIndex = 0;
        int correctAnswers = 0;
        long startTime = System.currentTimeMillis();
        boolean[] answeredStatus = new boolean[numberOfQuestions];
        Arrays.fill(answeredStatus, false); // Initialize with false values

        // Start displaying questions
        while (quizSessionActive) {
            Question currentQuestion = shuffledQuestions.get(currentQuestionIndex);

            // Display the current question number and the question text
            System.out.println("Question " + (currentQuestionIndex + 1) + ": " + currentQuestion.getText());

            // Display choices for single-choice questions or prompt for fill-in-the-blank questions
            if (currentQuestion.getType() == QuestionType.SINGLE_CHOICE) {
                // Display single-choice question options
                String[] choices = currentQuestion.getAnswers();
                for (int i = 0; i < choices.length; i++) {
                    System.out.println((i + 1) + ". " + choices[i]);
                }

                /////////// Loop until a valid input is provided///////
                int choice = 0;
                boolean validInputChoice = false;

                while (!validInputChoice) {
                    // Prompt the student for their choice
                    System.out.print("Enter your choice (1-" + choices.length + "): ");
                    String input = scanner.nextLine();

                    try {
                        choice = Integer.parseInt(input);
                        if (choice < 1 || choice > choices.length) {
                            System.out.println("Please enter a number between 1 and " + choices.length + ".");
                        } else {
                            validInputChoice = true;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                    }
                }/////////////////////////////////////////////////////////////

                // Check if the choice is correct
                if (choices[choice - 1].equals(currentQuestion.getCorrectAnswer()[0])) {
                    correctAnswers++;
                }
            }else if (currentQuestion.getType() == QuestionType.FILL_IN_THE_BLANK) {
                // Prompt the student to fill in the blanks
                String[] correctAnswersQuiz = currentQuestion.getCorrectAnswer();

                for (int i = 0; i < correctAnswersQuiz.length; i++) {
                    System.out.print("Blank " + (i + 1) + ": ");
                    String userResponse = scanner.nextLine().trim(); // Get user's response

                    // Compare user's response with the correct answer for the blank
                    if (!userResponse.equalsIgnoreCase(correctAnswersQuiz[i])) {
                        correctAnswers++;
                    }
                }
            }


            // Mark the current question as answered
            answeredStatus[currentQuestionIndex] = true;

            // Prompt the student to move to the next question, go back to the previous question, or end the quiz session
            System.out.print("Do you want to move to the next question (n), go back to the previous question (b), or end the quiz (e)? (n/b/e): ");
            String moveOption = scanner.nextLine().toLowerCase();
            switch (moveOption) {
                case "b":
                    // Move back to the previous question if available
                    if (currentQuestionIndex > 0) {
                        currentQuestionIndex--; // Move back to the previous question

                    } else {
                        System.out.println("You are already at the first question.");
                    }
                    break;
                case "n":
                    // Move to the next question if available
                    if (currentQuestionIndex < numberOfQuestions - 1) {
                        currentQuestionIndex++; // Move to the next question

                    } else {
                        System.out.println("You are already at the last question.");
                    }
                    break;
                case "e":
                    currentQuestionIndex = numberOfQuestions - 1;
                    break;
            }

            // Check if the quiz session has ended
            if (currentQuestionIndex == numberOfQuestions - 1) {
                // Calculate elapsed time
                long endTime = System.currentTimeMillis();
                long elapsedTime = endTime - startTime;

                // Calculate the number of unanswered questions
                int unansweredQuestions = 0;
                for (boolean answered : answeredStatus) {
                    if (!answered) {
                        unansweredQuestions++;
                    }
                }

                // Display quiz statistics
                System.out.println("Quiz session ended.");
                System.out.println("Score: " + correctAnswers + "/" + numberOfQuestions);
                System.out.println("Unanswered questions: " + unansweredQuestions);
                System.out.println("Elapsed time: " + elapsedTime + " milliseconds");
                quizSessionActive = false;
            }
        }
        displayStudentMenu();
    }

    // Method to write question banks to a text file
    public static void writeToTextFile() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Do you want to append to the file? (yes/no)");
            String choice = scanner.nextLine().toLowerCase();

            FileWriter fileWriter;
            if (choice.equals("yes")) {
                fileWriter = new FileWriter("question_banks.txt", true); // Open the file in append mode
            } else {
                fileWriter = new FileWriter("question_banks.txt"); // Open the file in write mode (replace)
            }

            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            List<QuestionBank> questionBanks = questionBankRegistry.getAllUniqueIdentifiers();
            for (QuestionBank questionBank : questionBanks) {
                // Write the unique identifier of the question bank
                bufferedWriter.write(questionBank.getUniqueIdentifier());
                bufferedWriter.newLine();

                // Write the questions in the question bank
                List<Question> questions = questionBank.getAllQuestions();
                for (Question question : questions) {
                    // Write the question text and type
                    bufferedWriter.write(question.getText());
                    bufferedWriter.newLine();
                    bufferedWriter.write(question.getType().toString());
                    bufferedWriter.newLine();

                    // Write the answers
                    String[] answers = question.getAnswers();
                    if (answers != null) {
                        for (String answer : answers) {
                            if (answer != null) {
                                bufferedWriter.write(answer);
                                bufferedWriter.newLine();
                            }
                        }
                        // Add a separator between answers and correct answers
                        bufferedWriter.write("[CorrectAnswer]");
                        bufferedWriter.newLine();
                    }

                    // Write the correct answers
                    String[] correctAnswers = question.getCorrectAnswer();
                    if (correctAnswers != null) {
                        for (String correctAnswer : correctAnswers) {
                            bufferedWriter.write(correctAnswer);
                            bufferedWriter.newLine();
                        }
                    }

                    bufferedWriter.newLine(); // Add a blank line between questions
                }

                bufferedWriter.newLine(); // Add a blank line between question banks
            }

            bufferedWriter.close();
            System.out.println("Question banks written to file successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to file: " + e.getMessage());
        }
    }
}
