package com.exemple;

public class AppTest {
    public static void main(String[] args) {
        int nbTests = 0;
        int nbEchecs = 0;

        // Test 1
        nbTests++;
        if (App.additionner(2, 3) != 5) {
            System.err.println("ECHEC: additionner(2,3) devrait donner 5");
            nbEchecs++;
        }

        // Test 2
        nbTests++;
        if (App.additionner(-1, 1) != 0) {
            System.err.println("ECHEC: additionner(-1,1) devrait donner 0");
            nbEchecs++;
        }

        // Test 3
        nbTests++;
        if (App.additionner(0, 0) != 0) {
            System.err.println("ECHEC: additionner(0,0) devrait donner 0");
            nbEchecs++;
        }

        System.out.println("Tests exécutés : " + nbTests + ", échecs : " + nbEchecs);
        System.exit(nbEchecs);
    }
}
