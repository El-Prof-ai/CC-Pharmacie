package com.example.cc_pharmacie;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class Builder {

    public void build(List<Matrix> matriceList, String animation ){
        // Matrix pour le fichier du haut
        int[][] matriceDuHaut = {
                {0, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 1, 1, 1, 1, 1, 1},
                {1, 1, 0, 1, 1, 1, 1, 1},
                {1, 1, 1, 0, 1, 1, 1, 1},
                {1, 1, 1, 1, 0, 1, 1, 1},
                {1, 1, 1, 1, 1, 0, 1, 1},
                {1, 1, 1, 1, 1, 1, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 0}
        };
        // Matrix pour le fichier du bas
        int[][] matriceDuBas = new int[8][8];
        List<List<Integer>> Format = Arrays.asList(
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0),
                Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0)
        );

        //Matrix du fichier du bas pour éteindre la matrice alert
        Matrix matriceEteinte = new Matrix("Eteinte");
        matriceEteinte.setLedStates(Format);

        List<Matrix> matriceListeModifiable = matriceList;
        matriceListeModifiable.add(matriceEteinte);
        matriceListeModifiable.add(matriceEteinte);
        matriceListeModifiable.add(matriceEteinte);
        int nbMatrices = matriceListeModifiable.size();

        // choix de la matrice pour laquelle je veux générer les fichiers
        for(int numeroMatrice = 0; numeroMatrice < nbMatrices-3; numeroMatrice++){
            byte[] fichierDuHaut = new byte[8];
            byte[] fichierDuBas = new byte[8];
            //Noms des fichiers ou seront stockés les fichiers binaires
            String fichierBinaireDuHaut = matriceListeModifiable.get(numeroMatrice).getMatrixName() + "FichierDuHaut.bin";
            String fichierBinaireDuBas = matriceListeModifiable.get(numeroMatrice).getMatrixName() + "FichierDuBas.bin";

            for (int k = 0; k < 5; k++){
                afficherMatrice(convertListToArray(matriceListeModifiable.get(numeroMatrice).getLedStates()),matriceDuHaut, fichierDuHaut, fichierDuBas,fichierBinaireDuHaut,fichierBinaireDuBas);
            }

            switch (animation) {
                case "déplacementDroit":
                    //Déplacer la première matrice
                    if(numeroMatrice == 0){
                        for(int position = 0; position < 8; position++){
                            matriceDuBas = grandDeplacementDroit(convertListToArray(matriceListeModifiable.get(numeroMatrice).getLedStates()), convertListToArray(matriceListeModifiable.get(nbMatrices-3).getLedStates()),position);
                            writter(matriceDuHaut, matriceDuBas, fichierDuHaut, fichierDuBas, fichierBinaireDuHaut, fichierBinaireDuBas);
                        }
                    }
                    else{
                        for(int position = 0; position < 8; position++){
                            afficherMatrice(convertListToArray(matriceListeModifiable.get(numeroMatrice).getLedStates()),matriceDuHaut, fichierDuHaut, fichierDuBas,fichierBinaireDuHaut,fichierBinaireDuBas);
                        }
                    }
                    //choix des deux symboles à déplacer
                    for(int k = numeroMatrice; k >= 1; k--){
                        //déplacement
                        for(int position = 0; position < 8; position++){
                            matriceDuBas = grandDeplacementDroit(convertListToArray(matriceListeModifiable.get(k).getLedStates()), convertListToArray(matriceListeModifiable.get(k-1).getLedStates()),position);
                            writter(matriceDuHaut, matriceDuBas, fichierDuHaut, fichierDuBas, fichierBinaireDuHaut, fichierBinaireDuBas);
                        }
                    }
                    //choix des deux symboles à déplacer
                    for(int k = nbMatrices-1; k > numeroMatrice; k--){
                        //déplacement
                        for(int position = 0; position < 8; position++){
                            matriceDuBas = grandDeplacementDroit(convertListToArray(matriceListeModifiable.get(k).getLedStates()), convertListToArray(matriceListeModifiable.get(k-1).getLedStates()),position);
                            writter(matriceDuHaut, matriceDuBas, fichierDuHaut, fichierDuBas, fichierBinaireDuHaut, fichierBinaireDuBas);
                        }
                    }
                    for (int k = 0; k < 50; k++){
                        afficherMatrice(convertListToArray(matriceListeModifiable.get(numeroMatrice).getLedStates()),matriceDuHaut, fichierDuHaut, fichierDuBas,fichierBinaireDuHaut,fichierBinaireDuBas);
                    }
                    break;
                case "déplacementGauche":
                    //choix des deux symboles à déplacer
                    for(int k = numeroMatrice; k < nbMatrices-1; k++){
                        //déplacement
                        for(int position = 7; position >= 0; position--){
                            matriceDuBas = grandDeplacementGauche(convertListToArray(matriceListeModifiable.get(k).getLedStates()), convertListToArray(matriceListeModifiable.get(k+1).getLedStates()),position);
                            writter(matriceDuHaut, matriceDuBas, fichierDuHaut, fichierDuBas, fichierBinaireDuHaut, fichierBinaireDuBas);
                        }
                    }
                    // transition entre la dernière matrice et la première
                    for(int position = 7; position >= 0; position--){
                        matriceDuBas = grandDeplacementGauche(convertListToArray(matriceListeModifiable.get(nbMatrices-1).getLedStates()), convertListToArray(matriceListeModifiable.get(0).getLedStates()),position);
                        writter(matriceDuHaut, matriceDuBas, fichierDuHaut, fichierDuBas, fichierBinaireDuHaut, fichierBinaireDuBas);
                    }
                    //choix des deux symboles à déplacer
                    for(int k = 0; k < numeroMatrice; k++){
                        //déplacement
                        for(int position = 7; position >= 0; position--){
                            matriceDuBas = grandDeplacementGauche(convertListToArray(matriceListeModifiable.get(k).getLedStates()), convertListToArray(matriceListeModifiable.get(k+1).getLedStates()),position);
                            writter(matriceDuHaut, matriceDuBas, fichierDuHaut, fichierDuBas, fichierBinaireDuHaut, fichierBinaireDuBas);
                        }
                    }
                    for (int k = 0; k < 50; k++){
                        afficherMatrice(convertListToArray(matriceListeModifiable.get(numeroMatrice).getLedStates()),matriceDuHaut, fichierDuHaut, fichierDuBas,fichierBinaireDuHaut,fichierBinaireDuBas);
                    }
                    break;
                case "clignotement":
                    for(int i = 0; i< 8; i++){
                        grandClignotement(convertListToArray(matriceListeModifiable.get(numeroMatrice).getLedStates()), matriceDuHaut, fichierDuBas, fichierBinaireDuHaut, fichierBinaireDuBas, convertListToArray(Format));
                    }
                    break;
                default:
                    for (int k = 0; k < 300; k++) {
                        afficherMatrice(convertListToArray(matriceListeModifiable.get(numeroMatrice).getLedStates()),matriceDuHaut, fichierDuHaut, fichierDuBas,fichierBinaireDuHaut,fichierBinaireDuBas);
                    }
                    break;
            }
        }

    }

    private int[][] grandDeplacementDroit(int[][] matrice1, int[][] matrice2, int indice){
        int[][] matriceSortante = matrice1;
        int[][] matriceEntrante = matrice2;
        int[][] matriceDanimation = new int[8][8];
        for (int i = 0; i < matriceSortante.length; i++) {
            for (int j = 0; j < matriceSortante[i].length; j++) {
                if(j <= indice){
                    matriceDanimation[i][j] = matriceEntrante[i][7+j-indice];
                }
                else{
                    matriceDanimation[i][j] = matriceSortante[i][j-indice-1];
                }
            }
        }
        return matriceDanimation;
    }
    private int[][] grandDeplacementGauche(int[][] matrice1, int[][] matrice2, int indice){
        int[][] matriceSortante = matrice1;
        int[][] matriceEntrante = matrice2;
        int[][] matriceDanimation = new int[8][8];
        for (int i = 0; i < matriceSortante.length; i++) {
            for (int j = matriceSortante[i].length-1; j >= 0; j--) {
                if(j <= indice){
                    matriceDanimation[i][j] = matriceSortante[i][7+j-indice];
                }
                else{
                    matriceDanimation[i][j] = matriceEntrante[i][j-indice-1];
                }
            }
        }
        return matriceDanimation;
    }
    private void grandClignotement(int[][] matrice, int[][] matriceDuHaut, byte[] fichierDuBas, String fichierBinaireDuHaut, String fichierBinaireDuBas, int[][] matriceClignotemnt){
        if (matrice.length < 8 || matriceDuHaut.length < 8) {
            throw new IllegalArgumentException("Les matrices doivent avoir une taille minimale de 8x8.");
        }
        byte[] fichierDuBasClignotemnt = new byte[8];

        byte[] fichierDuHaut = new byte[8];
        for (int i = 0; i < matriceDuHaut.length; i++) {
            fichierDuHaut[i] = convertRowToByte(matriceDuHaut[i]);
        }

        for(int i = 0; i< 8; i++){
            fichierDuBasClignotemnt[i] = convertRowToByte(matriceClignotemnt[i]);
            fichierDuBas[i] = convertRowToByte(matrice[i]);
        }

        //Ecrire dans le fichier du bas
        for (int k = 0; k < 10; k++) {
            for (int l = 0; l < 20; l++) {
                try (FileOutputStream fos = new FileOutputStream(fichierBinaireDuBas, true)) {
                    fos.write(fichierDuBasClignotemnt);
                } catch (IOException e) {
                    System.out.println("Erreur lors de l'écriture dans le fichier du haut : " + e.getMessage());
                }
            }
            for (int l = 0; l < 9; l++) {
                try (FileOutputStream fos1 = new FileOutputStream(fichierBinaireDuBas, true)) {
                    fos1.write(fichierDuBas);
                } catch (IOException e) {
                    System.out.println("Erreur lors de l'écriture dans le fichier du haut : " + e.getMessage());
                }
            }
            try (FileOutputStream fos1 = new FileOutputStream(fichierBinaireDuBas, true)) {
                fos1.write(fichierDuBas);
                System.out.println("déplacement réussi");
            } catch (IOException e) {
                System.out.println("Erreur lors de l'écriture dans le fichier du haut : " + e.getMessage());
            }
        }

        //Ecrire dans le fichier du haut
        for (int k = 0; k < 10; k++) {
            for (int l = 0; l < 29; l++) {
                try (FileOutputStream tes = new FileOutputStream(fichierBinaireDuHaut, true)) {
                    tes.write(fichierDuHaut);
                } catch (IOException e) {
                    System.out.println("Erreur lors de l'écriture dans le fichier du haut : " + e.getMessage());
                }
            }
            try (FileOutputStream tes1 = new FileOutputStream(fichierBinaireDuHaut, true)) {
                tes1.write(fichierDuHaut);
                System.out.println("déplacement réussi");
            } catch (IOException e) {
                System.out.println("Erreur lors de l'écriture dans le fichier du haut : " + e.getMessage());
            }
        }
    }
    private void afficherMatrice(int[][] matrix, int[][] matriceDuHaut, byte[] fichierDuHaut, byte[] fichierDuBas, String fichierBinaireDuHaut, String fichierBinaireDuBas){
        // Matrix pour le fichier du bas
        int[][] matriceDuBas = new int[8][8];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matriceDuBas[i][j] = matrix[i][j] == 1 ? 1 : 0;
            }
            fichierDuHaut[i] = convertRowToByte(matriceDuHaut[i]);
            fichierDuBas[i] = convertRowToByte(matriceDuBas[i]);
        }

        // Écrire dans le fichier binaire du haut
        try (FileOutputStream fos = new FileOutputStream(fichierBinaireDuHaut, true)) {
            for (int k = 0; k < 10; k++) {
                fos.write(fichierDuHaut);
            }
            System.out.println("Fichier binaire du haut généré avec succès : fichierDuHaut.bin");
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture dans le fichier du haut : " + e.getMessage());
        }

        // Écrire dans le fichier binaire du bas
        try (FileOutputStream tes = new FileOutputStream(fichierBinaireDuBas, true)) {
            for (int k = 0; k < 10; k++) {
                tes.write(fichierDuBas);
            }
            System.out.println("Fichier binaire du bas généré avec succès : fichierDuBas.bin");
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture dans le fichier du bas : " + e.getMessage());
        }
    }
    private byte convertRowToByte(int[] row) {
        byte result = 0;
        for (int i = 0; i < 8; i++) {
            result |= (row[i] << (7 - i)); // Les bits les plus significatifs à gauche
        }
        return result;
    }
    public static int[][] convertListToArray(List<List<Integer>> listOfLists) {
        // Initialisation du tableau principal
        int[][] result = new int[listOfLists.size()][];

        for (int i = 0; i < listOfLists.size(); i++) {
            // Convertir chaque sous-liste en tableau
            List<Integer> sublist = listOfLists.get(i);
            result[i] = sublist.stream().mapToInt(Integer::intValue).toArray();
        }

        return result;
    }
    private void writter(int[][] matriceDuHaut, int[][] matriceDuBas, byte[] fichierDuHaut, byte[] fichierDuBas, String fichierBinaireDuHaut, String fichierBinaireDuBas){
        for (int i = 0; i < matriceDuBas.length; i++) {
            fichierDuHaut[i] = convertRowToByte(matriceDuHaut[i]);
            fichierDuBas[i] = convertRowToByte(matriceDuBas[i]);
        }
        // Écrire dans le fichier binaire du haut
        try (FileOutputStream fos = new FileOutputStream(fichierBinaireDuHaut, true)) {
            for (int k = 0; k < 10; k++) {
                fos.write(fichierDuHaut);
            }
            System.out.println("Fichier binaire du haut généré avec succès : fichierDuHaut.bin");
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture dans le fichier du haut : " + e.getMessage());
        }

        // Écrire dans le fichier binaire du bas
        try (FileOutputStream tes = new FileOutputStream(fichierBinaireDuBas, true)) {
            for (int k = 0; k < 10; k++) {
                tes.write(fichierDuBas);
            }
            System.out.println("Fichier binaire du bas généré avec succès : fichierDuBas.bin");
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture dans le fichier du bas : " + e.getMessage());
        }
    }
}
