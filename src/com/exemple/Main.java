package com.exemple;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Gestion d'étudiants ===");

        String[] etudiants = {"Alice", "Bob", "Carlos"};
        int[] notes = {17, 12, 15};

        for (int i = 0; i < etudiants.length; i++) {
            System.out.println("Étudiant : " + etudiants[i] + " | Note : " + notes[i] + "/20");
        }

        double moyenne = calculerMoyenne(notes);
        System.out.println("Moyenne de la classe : " + moyenne + "/20");
    }

    public static double calculerMoyenne(int[] notes) {
        int somme = 0;
        for (int note : notes) {
            somme += note;
        }
        return (double) somme / notes.length;
    }
}
