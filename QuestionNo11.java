package Week1;


public class QuestionNo11 {
    private String title;
    private String author;
    private int year;

    public QuestionNo11(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {
        return "Book [Title: \"" + title + "\", Author: " + author + ", Year: " + year + "]";
    }

    public static void main(String[] args) {
        QuestionNo11 book = new QuestionNo11("Effective Java", "Joshua Bloch", 2018);
        System.out.println(book);
    }
}