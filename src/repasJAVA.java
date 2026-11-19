import java.util.Scanner;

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

        //instrucciones de sortida de bloc (continue,break)
        //bucle amb continue, Imprimir: 0,1,2,3,4,_,6,7,8,9
        for (int i = 0 ; i < 10 ; i++){
            if(i==5){continue;}
            System.out.println(i);

        }
        //bucle amb continue, Imprimir: 0,1,2,3,4
        for (int i = 0 ; i < 10 ; i++){
            if(i==5){break;}
            System.out.println(i);

        }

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
            // 10) Entrada de dades
            Scanner input = new Scanner(System.in);
            int numSencer = input.nextInt();
            float numdecimal = input.nextFloat();
            boolean varBooleana = input.nextBoolean();
            String varString = input.next();
            String linea = input.nextLine();
            char varchar = input.next().charAt(0);

            // 11) Sortida de dades (print,println,printf)
            System.out.print("El teu nom és: "+ nom);
            System.out.print("Misatgee amb salt de línea final.\n");
            System.out.println("Misatgee amb salt de línea final.");

            //printf utiliza simbols--> %d, %f, %s, %c, (\n) (\t) %n, %t.
            System.out.printf("Missatge fometat amb %d",edat);
            System.out.printf("Missatge fometat amb %s i %d",nom,edat);





        }

        //Cridades a les funcions
        faCosa();
        int valorRetornat = retornaCosa();
        funcioAmbParametres(edat,'a');
    }
    // 12) Funcions (cridada, declaració, paràmetres, recutisves(v), recursives
    public static void faCosa() {}
    public static int retornaCosa () { return  0 ;}
    public static void funcioAmbParametres (int param1, char param2 ){}
    public static void funcioRecursiva1  (int pis){
        if (pis == 0){
            System.out.println("Arribada");  //CAS BASE (sense recursió)
        }else {
            System.out.println("Baixant ... ");
            funcioRecursiva1(pis-1); // Recursivitat
        }

    }




}
