public class ders {
    String teacher;
    String homework;
    int exammark;
    int quizmark;

    public ders(String teacher, String homework, int exammark, int quizmark) {
        this.teacher = teacher;
        this.homework = homework;
        this.exammark = exammark;
        this.quizmark = quizmark;
    }

    @Override
    public String toString() {
        return teacher + " | Ödev: " + homework + " | Yazılı: " + exammark + " | Sözlü: " + quizmark;
    }
}


