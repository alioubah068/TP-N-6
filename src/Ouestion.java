public class Ouestion {
    private String question ;
    private String solution;
    private String proposition;

    // Constructeur demandé
    public Ouestion(String q, String s) {
        this.question = q; 
        this.solution = s;
        this.proposition = "";
    }

    // Accesseurs en lecture
    public String getQuestion() {
        return question;
    }

    public String getSolution() {
        return solution;
    }

    public String getProposition() {
        return proposition;
    }

    // Accesseur en écriture UNIQUEMENT pour proposition
    public void setProposition(String p) {
        this.proposition = p;
    }
    static public boolean estCorrecte(Ouestion q) {
        return q.getProposition().equals(q.getSolution());
    }
}
