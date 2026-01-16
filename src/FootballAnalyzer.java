package server;

public class FootballAnalyzer {

    public String calcolaProbabilita(int goalFatti, int goalSubiti, int possesso, int tiri) {

        int forzaAttacco = goalFatti * 10 + tiri * 3;
        int forzaDifesa = 50 - goalSubiti * 5;
        int controllo = possesso / 2;

        int probabilita = forzaAttacco + forzaDifesa + controllo;

        if (probabilita > 100)
            probabilita = 100;
        if (probabilita < 0)
            probabilita = 0;

        return "Probabilità di vittoria stimata: " + probabilita + "%";
    }
}
