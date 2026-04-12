public class Verwaltung {
    public static void main(String[] args){
        Verwaltung verwaltung = new Verwaltung();
    }

    public Verwaltung(){
        Schulgraph schulgraph = new Schulgraph();
        //schulgraph.knotenAnzeigen();
        //schulgraph.adListe();
        //schulgraph.zaehleKnoten();
        //schulgraph.admatrixRueckgabe();
        //schulgraph.tiefendurchlauf("Mensa");
        schulgraph.breitensuche("Mensa");
        System.out.println("-------------------------------------");
        //schulgraph.breitensucheIterativ("Mensa");
    }
}
