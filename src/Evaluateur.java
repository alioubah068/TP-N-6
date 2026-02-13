
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Vector;


public class Evaluateur { 

    private Vector<Ouestion> liste_question; 

    // Constructeur
    public Evaluateur(String name_file) {
        liste_question = new Vector<Ouestion>();

        try {
            Scanner fichier = new Scanner(new File(name_file));

            while (fichier.hasNextLine()) {
                String enonce = fichier.nextLine() ;// ligne question

                if (fichier.hasNextLine()) {
                    String solution = fichier.nextLine();  // ligne solution
                    Ouestion q = new Ouestion(enonce, solution);
                    liste_question.add(q);
                }
            }

            fichier.close();
            
            // Exercice3

        } catch (FileNotFoundException e) {
            System.out.println("Fichier introuvable !");
        }
        System.out.println("Nombre de questions sont permis : " + liste_question.size());
    }public static void main(String[] args) {
        Evaluateur eval = new Evaluateur("questions.txt");
    }


      
}
