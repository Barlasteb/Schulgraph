
public class Schulgraph {
    private Graph g;
    private double[][] admatrix;

    /**
     * Konstruktor für Objekte der Klasse Schulgraph
     */
    public Schulgraph()
    {
        // Aufbau des Schulgraphen
        g = new Graph();

        //alle Kanten und Knoten werden deklariert und initialisiert
        Vertex TorRk = new Vertex("Tor Rk");
        Vertex LZ = new Vertex("LZ");
        Vertex Sekretariat = new Vertex("Sekretariat");
        Vertex PZ = new Vertex("PZ");
        Vertex Radkeller = new Vertex("Radkeller");
        Vertex Mensa = new Vertex("Mensa");
        Vertex Cafeteria = new Vertex("Cafeteria");
        Vertex WC = new Vertex("WC");
        Vertex Aula = new Vertex("Aula");
        Vertex Kunstraum = new Vertex("Kunstraum");
        Vertex Inforaum = new Vertex("Inforaum");
        Vertex Musikraum = new Vertex("Musikraum");
        Vertex Inforaum1029 = new Vertex("Inforaum -1029");
        Vertex Sporthalle = new Vertex("Sporthalle");
        Vertex Tischtennisplatten = new Vertex("Tischtennisplatten");
        Vertex TorSF = new Vertex("Tor SF");
        Vertex Fußballplatz = new Vertex("Fußballplatz");
        Vertex Schulzoo = new Vertex("Schulzoo");
        Vertex Bioraum = new Vertex("Bioraum");
        Vertex Chemieraum = new Vertex("Chemieraum");
        Vertex NWTreppenhaus = new Vertex("NW Treppenhaus");



        //die Knoten und Kanten werden dem Graphen hinzugefügt
        g.addVertex(TorRk);
        g.addVertex(LZ);
        g.addVertex(Sekretariat);
        g.addVertex(PZ);
        g.addVertex(Radkeller);
        g.addVertex(Mensa);
        g.addVertex(Cafeteria);
        g.addVertex(WC);
        g.addVertex(Aula);
        g.addVertex(Kunstraum);
        g.addVertex(Inforaum);
        g.addVertex(Musikraum);
        g.addVertex(Inforaum1029);
        g.addVertex(Sporthalle);
        g.addVertex(Tischtennisplatten);
        g.addVertex(TorSF);
        g.addVertex(Fußballplatz);
        g.addVertex(Schulzoo);
        g.addVertex(Bioraum);
        g.addVertex(Chemieraum);
        g.addVertex(NWTreppenhaus);

        g.addEdge(new Edge(Mensa, LZ, 96));
        g.addEdge(new Edge(Mensa, Cafeteria, 7));
        g.addEdge(new Edge(Mensa, WC, 22));
        g.addEdge(new Edge(WC, Cafeteria, 22));
        g.addEdge(new Edge(Cafeteria, Aula, 7));
        g.addEdge(new Edge(Aula, WC, 15));
        g.addEdge(new Edge(Cafeteria, Kunstraum, 90));
        g.addEdge(new Edge(Kunstraum, Aula, 71));
        g.addEdge(new Edge(Kunstraum, Musikraum, 9));
        g.addEdge(new Edge(Kunstraum, Inforaum1029, 50));
        g.addEdge(new Edge(Kunstraum, Inforaum, 64));
        g.addEdge(new Edge(Musikraum, Inforaum1029, 55));
        g.addEdge(new Edge(Musikraum, Inforaum, 50));
        g.addEdge(new Edge(Inforaum, Inforaum1029, 5));
        g.addEdge(new Edge(Kunstraum, Inforaum1029, 50));
        g.addEdge(new Edge(Aula, Inforaum, 95));
        g.addEdge(new Edge(WC, Inforaum, 80));
        g.addEdge(new Edge(Inforaum, PZ, 96));
        g.addEdge(new Edge(PZ, TorRk, 98));
        g.addEdge(new Edge(PZ, Radkeller, 45));
        g.addEdge(new Edge(PZ, LZ, 37));
        g.addEdge(new Edge(PZ, Sekretariat, 37));
        g.addEdge(new Edge(TorRk, LZ, 79));
        g.addEdge(new Edge(TorRk, Sekretariat, 78));
        g.addEdge(new Edge(LZ, Sekretariat, 18));
        g.addEdge(new Edge(LZ, Radkeller, 27));
        g.addEdge(new Edge(Sekretariat, Radkeller, 26));
        g.addEdge(new Edge(Inforaum, Sporthalle, 95));
        g.addEdge(new Edge(Inforaum, Fußballplatz, 34));
        g.addEdge(new Edge(Sporthalle, Fußballplatz, 58));
        g.addEdge(new Edge(Sporthalle, Tischtennisplatten, 28));
        g.addEdge(new Edge(Sporthalle, TorSF, 63));
        g.addEdge(new Edge(Fußballplatz, Tischtennisplatten, 57));
        g.addEdge(new Edge(Fußballplatz, TorSF, 34));
        g.addEdge(new Edge(Tischtennisplatten, TorSF, 8));
        g.addEdge(new Edge(Inforaum, Schulzoo, 17));
        g.addEdge(new Edge(Inforaum, NWTreppenhaus, 13));
        g.addEdge(new Edge(Schulzoo, Chemieraum, 7));
        g.addEdge(new Edge(Chemieraum, NWTreppenhaus, 22));
        g.addEdge(new Edge(NWTreppenhaus, Bioraum, 21));
        g.addEdge(new Edge(Chemieraum, Bioraum, 4));
        g.addEdge(new Edge(Schulzoo, Bioraum, 7));


        //adListe();
    }

    /**
     * Die Anfrage gibt die ID aller Knoten auf der Konsole aus.
     */
    public void knotenAnzeigen(){
        List<Vertex> list = g.getVertices();
        if(!list.isEmpty()){
            list.toFirst();
            while (list.hasAccess()){
                System.out.println(list.getContent().getID());
                list.next();
            }
        }
    }

    /**
     * man erstellt eine Liste mit allen Knoten und durchläuft diese - hierbei werden vom jeden einzelnen
     * Knoten die Verbindungen mit anderen Knoten ausgegeben und ebenso das Gewicht der Kanten
     */
    public void adListe(){
        List<Vertex> list = g.getVertices();

        if(!list.isEmpty()){
            list.toFirst();
            while (list.hasAccess()){
                System.out.println("Kanten von "+ list.getContent().getID());
                List<Edge> edgesliste = g.getEdges(list.getContent());
                if(!edgesliste.isEmpty()){
                    edgesliste.toFirst();
                    while (edgesliste.hasAccess()){
                        Vertex[] v = edgesliste.getContent().getVertices();
                        System.out.println(v[0].getID() + " ----" + edgesliste.getContent().getWeight()+ "---- " + v[1].getID());
                        edgesliste.next();
                    }
                }
                list.next();
                System.out.println();
            }
        }
    }

    /**
     * Alle direkt verbundenen Knoten des übergebenen Knoten sollen ausgegeben werden.
     * @param pVertex
     */
    public void NachbarknotenAnzeigen(Vertex pVertex){
       List<Vertex> list = g.getNeighbours(pVertex);
        if(!list.isEmpty()){
            list.toFirst();
            while (list.hasAccess()){
                System.out.println(list.getContent().getID());
                list.next();
            }
        }
    }

    /**
     * Die Anzahl aller Knoten im Graph wird zurückgegeben und gleichzeitig auf der konsole ausgegeben.
     * @return anzahl : int
     */
    public int zaehleKnoten(){
        int anzahl=0;
        List<Vertex> list = g.getVertices();
        if(!list.isEmpty()){
            list.toFirst();
            while (list.hasAccess()){
                anzahl+=1;
                list.next();
            }
        }

        System.out.println(anzahl);
        return anzahl;
    }

    /**
     * Die Anfrage liefert den Graph als Adjazenzmatrix in Form eines zweidimensionalen Arrays zurück
     *
     * @return admatrix : [][]double
     */

    public double[][] admatrixRueckgabe(){
        List<Vertex> list = g.getVertices();
        list.toFirst();

        Vertex[] arr = new Vertex[zaehleKnoten()];

        for (int a=0; a<arr.length;a++){
            arr[a] = list.getContent();
            list.next();
        }

        admatrix = new double[arr.length][arr.length];

        for (int i=0; i< admatrix.length; i++){
            Vertex a = arr[i];
            for (int x =0; x<admatrix[i].length; x++){
                Vertex b = arr[x];
                Edge tmp = g.getEdge(a,b);
                admatrix[i][x] = (tmp != null) ? tmp.getWeight() : 0;
            }
        }

        // Tabellenausgabe mit Indizes als Kopfzeile.
        System.out.println("Adjazenzmatrix:");
        System.out.print("     ");
        for (int i = 0; i < admatrix.length; i++) {
            System.out.printf("%6d", i);
        }
        System.out.println();

        for (int i = 0; i < admatrix.length; i++) {
            System.out.printf("%4d ", i);
            for (int j = 0; j < admatrix[i].length; j++) {
                System.out.printf("%6.0f", admatrix[i][j]);
            }
            System.out.println();
        }

        return admatrix;
    }

    /**
     * Breitensuche: Weitere Informationen zur Breitensuche findest du im Buch! Der Parameter gibt den Startknoten an
     * @param pStart : String
     * @return Ergebnisliste der Breitensuche
     */
    public List<Vertex> breitensuche(String pStart)
    {
        List<Vertex> ergebnisListe = new List<>();
        Queue<Vertex> warteschlange = new Queue<>();
        Vertex gesuchterKnoten = g.getVertex(pStart);
        breitensucheIntern(gesuchterKnoten, warteschlange, ergebnisListe);
        return ergebnisListe;
    }

    /**
     * Interne Methode zur rekursiven Breitensuche.
     */
    private void breitensucheIntern(Vertex aktuelleNode, Queue<Vertex> warteschlange, List<Vertex> ergebnisListe) {
        if (aktuelleNode == null) return;

        ergebnisListe.append(aktuelleNode);
        System.out.println(aktuelleNode.getID());
        List<Vertex> neighbours = g.getNeighbours(aktuelleNode);
        neighbours.toFirst();

        while (neighbours.hasAccess()) {
            Vertex neighbour = neighbours.getContent();
            if (!neighbour.isMarked()) {
                neighbour.setMark(true);
                warteschlange.enqueue(neighbour);
            }
            neighbours.next();
        }

        if (!warteschlange.isEmpty()) {
            Vertex nextNode = warteschlange.front();
            warteschlange.dequeue();
            breitensucheIntern(nextNode, warteschlange, ergebnisListe);
        }
    }




    public List<Vertex> breitensucheIterativ(String pStart) {
        List<Vertex> ergebnisliste = new List<>();
        Queue<Vertex> queue = new Queue<>();
        Vertex gesuchterKnoten = g.getVertex(pStart);
        queue.enqueue(gesuchterKnoten);

        while(!queue.isEmpty()){
            Vertex v = queue.front();
            queue.dequeue();

            if(!v.isMarked()){
                v.setMark(true);
                List<Vertex> nachbarn = g.getNeighbours(v);
                nachbarn.toFirst();
                while(nachbarn.hasAccess()){
                    if(!nachbarn.getContent().isMarked()){
                        queue.enqueue(nachbarn.getContent());
                    }
                    nachbarn.next();
                }

                ergebnisliste.append(v);
            }

        }

        Listenausgabe(ergebnisliste);

        return ergebnisliste;

    }

    /**
     * Tiefensuche: Weitere Informationen zur Tiefensuche findest du im Buch! Der Parameter gibt den Startknoten an
     * @param pStart : String
     * @return Ergebnisliste der Tiefensuche
     */
    public List<Vertex> tiefendurchlauf(String pStart)
    {
        List<Vertex> ergebnisListe = new List<>();
        Vertex gesuchterKnoten = g.getVertex(pStart);
        g.setAllVertexMarks(false);

        tiefendurchlaufIntern(gesuchterKnoten, ergebnisListe);


        Listenausgabe(ergebnisListe);
        return ergebnisListe;

    }

    /**
     * Interne Methode zur rekursiven Tiefensuche.
     */
    private void tiefendurchlaufInternmitStack(Vertex pStart, List<Vertex> ergebnisListe) {
        Stack<Vertex> stack = new Stack<>();
        stack.push(pStart);

        while(!stack.isEmpty()){
            Vertex v = stack.top();
            stack.pop();

            if(!v.isMarked()){
                v.setMark(true);

                List<Vertex> nachbarn = g.getNeighbours(v);
                nachbarn.toFirst();
                while(nachbarn.hasAccess()){
                    if(!nachbarn.getContent().isMarked()){
                        stack.push(nachbarn.getContent());
                    }
                    nachbarn.next();
                }

                ergebnisListe.append(v);
            }

            tiefendurchlaufInternmitStack(stack.top(), ergebnisListe);
            stack.pop();
        }
    }

    private void tiefendurchlaufIntern(Vertex pStart, List<Vertex> ergebnisListe){
        List<Vertex> nachbarn = g.getNeighbours(pStart);
        pStart.setMark(true);
        ergebnisListe.append(pStart);

        nachbarn.toFirst();
        while(nachbarn.hasAccess()){
            if(!nachbarn.getContent().isMarked()){
                tiefendurchlaufIntern(nachbarn.getContent(), ergebnisListe);
            }

            nachbarn.next();
        }
    }

    private void Listenausgabe(List<Vertex> list){
        list.toFirst();
        while(list.hasAccess()){
            System.out.println(list.getContent().getID());
            list.next();
        }
    }
}
