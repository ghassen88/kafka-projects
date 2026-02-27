package com.gh.constant;


/**
 * Classe contenant toutes les constantes techniques du batch.
 * Bonne pratique : éviter les valeurs en dur dans le code.
 */
public final class BatchConstants {

    // Constructeur privé pour empêcher l’instanciation
    private BatchConstants() {}

    public static final String JOB_NAME = "clientUniciteJob";
    public static final String STEP_NAME = "clientUniciteStep";

    // Taille du chunk (nombre d’éléments traités par transaction)
    public static final int CHUNK_SIZE = 20;

    // Chemin du fichier CSV dans resources
    public static final String CSV_PATH = "csv/client_unicite.csv";
}