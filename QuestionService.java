import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String selection[] = new String[5];
    public QuestionService() {
        questions[0] = new Question(1, "what year java intantiated?", "1995", "2006", "1991", "2008", "1991");
        questions[1] = new Question(2, "what is the size of int?", "1", "2", "4", "6", "4");
        questions[2] = new Question(3, "what is the size of double?", "8", "2", "4", "6", "8");
        questions[3] = new Question(4, "what is the size of bolean?", "1", "2", "4", "6", "1");
        questions[4] = new Question(5, "what is the size of long?", "1", "8", "4", "6", "8");



    }

    public void playQuiz() {
        int i = 0;
        for (Question q : questions) {
            System.out.println("Question no. : " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;
        }
        for (String s : selection) {
            System.out.println(s);
        }
    }
    
    public void printScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            Question que = questions[i];
            String actualAnswer = que.getAnswer();

            String userAnswer = selection[i];
            if (actualAnswer.equals(userAnswer)) {
                score++;
            }
        }
        System.out.println("your score is : "+score);
    }
}
