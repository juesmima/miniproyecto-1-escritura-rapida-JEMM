package com.escriturarapida.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Manages the bank of words and phrases used in the game.
 *
 * @author JUAN ESTEBAN MINA
 * @version 1.0
 */
public class WordBank {

    private final List<String> words;
    private final Random random;

    public WordBank() {
        this.random = new Random();
        this.words = new ArrayList<>();
        loadWords();
    }

    private void loadWords() {
        words.add("casa");
        words.add("perro");
        words.add("gato");
        words.add("libro");
        words.add("mesa");
        words.add("silla");
        words.add("agua");
        words.add("fuego");
        words.add("arbol");
        words.add("flor");
        words.add("cielo");
        words.add("tierra");
        words.add("luna");
        words.add("sol");
        words.add("mar");
        words.add("pez");
        words.add("ave");
        words.add("luz");
        words.add("paz");
        words.add("rey");
        words.add("computadora");
        words.add("mariposa");
        words.add("ventana");
        words.add("jardin");
        words.add("camino");
        words.add("musica");
        words.add("estrella");
        words.add("montaña");
        words.add("familia");
        words.add("amigos");
        words.add("ciudad");
        words.add("puente");
        words.add("escuela");
        words.add("trabajo");
        words.add("tiempo");
        words.add("noche");
        words.add("tarde");
        words.add("mañana");
        words.add("verano");
        words.add("invierno");
        words.add("programacion");
        words.add("universidad");
        words.add("inteligencia");
        words.add("responsabilidad");
        words.add("extraordinario");
        words.add("conocimiento");
        words.add("comunicacion");
        words.add("arquitectura");
        words.add("desarrollador");
        words.add("tecnologia");
        words.add("zapato");
        words.add("reloj");
        words.add("espejo");
        words.add("puerta");
        words.add("techo");
        words.add("piedra");
        words.add("nube");
        words.add("viento");
        words.add("lluvia");
        words.add("nieve");
        words.add("bosque");
        words.add("desierto");
        words.add("volcan");
        words.add("rio");
        words.add("lago");
        words.add("oceano");
        words.add("isla");
        words.add("cueva");
        words.add("campo");
        words.add("valle");
        words.add("dragon");
        words.add("fantasma");
        words.add("robot");
        words.add("cohete");
        words.add("planeta");
        words.add("galaxia");
        words.add("universo");
        words.add("atomo");
        words.add("energia");
        words.add("gravedad");
        words.add("hospital");
        words.add("biblioteca");
        words.add("aeropuerto");
        words.add("estadio");
        words.add("laboratorio");
        words.add("diccionario");
        words.add("calculadora");
        words.add("microscopio");
        words.add("telescopio");
        words.add("termometro");
        Collections.shuffle(words, random);
    }

    /**
     * Returns a randomly selected word or phrase.
     * @return a random word or phrase
     */
    public String getRandomWord() {
        return words.get(random.nextInt(words.size()));
    }

    /**
     * Returns the total number of words in the bank.
     * @return size of the word bank
     */
    public int getSize() {
        return words.size();
    }
}
