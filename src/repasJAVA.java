public class repasJAVA {

    static void main() {

        // 1) Declaració de variables (tipus nom;)
        int edat = 20; float pes = 70.f; String nom; boolean casat = true; char grup;

        // 2)Declaració de constants ( final tipus NOM = valor;)
        final int NUM_ALUMNES = 10;

        // 3) Operacions aritmètiques ( + , - , * , / , % )
        edat = edat+1;
        pes = pes*2;

        // 4) Operacions bo0leanes ( &&, || , ! , < , <=, > , >= , != , == )
        boolean retirat = (edat > 60) && !casat;
        boolean menor = (edat <= 17) || (pes<35);

        // 5) Operacions d'assignació ( = , += )
        edat = 44;
        edat += 5;
        pes *=2;

        // 6) Estructures concicionals ( if , if-else , if-else if-else , switch, Operador concicional ) */
        if ( edat >= 18 ){}

        if ( edat>= 18 ) {} else {}

        if ( edat >6 ) {} else if (edat<10) {} else {}

        switch ( edat ) {
            case 10 : {break; }
            case 20 : {break; }
            default:{}  //''else''
        }

        boolean majorEdat = edat<=10 ? true : false;

        String etiqueta= edat >65? "JUBILAT" : "TREBALLADOR";

        // 7) Estructures iteratives(bucles:while, do-while, for )

        int x = 0;        //INIT
        while (x<10){     //CONDICIÓ
            x++;          //UPDATE
        }

        int y = 0;
        do { y++; }while(y<10);

        for ( int z=0; z<10; z++){}

        for (int a = 0, b = 10; a<5 && b>5; a++, b--){}

        // 8) Operacions amb Strings ( )
        nom = "Manacor";
        int llarg = nom.length();                  //  7
        char c = nom.charAt(2);                    // 'n'
        int posA = nom.indexOf('a');               //  1
        int posA2 = nom.lastIndexOf('a');      //  4
        String tros1 = nom.substring(3); // 'acor'
        String tros2 = nom.substring(2,4);         // 'na'
        String majuscules = nom.toUpperCase();     // "MANACOR"
        String minuscules = nom.toLowerCase();     // "manacor"
        String nom2 = nom.replace( 'a', 'e');  // "Menecor"
        String nomComplet = nom + " " + "Mallorca";            // Manacor Mallorca
        String nomcomplet2 = nom.concat("Mallorca" );      // Manacor Mallorca

        //9) Arrays
        String [] pobles = {"Porreres", "Vilafranca", "Manacor"};
        pobles [2] = "Manaclot"; // Manacor --> Manaclot

        String [] fills = new String [5];
        for (int i= 0; i< fills.length; i++){
            fills [i] = "FIlls " + i ;
        }

        int [][] a ={
            {2, 5, 6, 4},
            {1, 3, 4, 5},
            {2, 4, 5, 4}
        };
        int numFiles = a.length; //3
        int numColumnes = a[0].length; //4

        for (int i = 0 ; i<a.length;i++){
            for (int j=0 ; j<a[0].length; j++){

            }
        }


        faCosa();
        int valorRetornat = retornaCosa();
    }
    // 10) Funcions (cridada, declaració, paràmetres, recutisves(v), recursives
    public static void faCosa() {}
    public static int retornaCosa () { return  0 ;}
    public static void funcioAmbParametres (int patam, char param 2 ){}



}
