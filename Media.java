public class Media {
    public static void calcolaMedie(int[] numeri){
        int numeriLenght = numeri.length;
        int sommaNumeri = 0;

        int sommaNumeriPari = 0;
        int contatoreNumeriPari = 0;

        int sommaNumeriDispari = 0;
        int contatoreNumeriDispari = 0;
        

        for (int numero : numeri){
            sommaNumeri += numero;
            if(numero % 2 == 0){
                sommaNumeriPari += numero;
                contatoreNumeriPari++;
            } else {
                sommaNumeriDispari += numero;
                contatoreNumeriDispari++;
            }
        }
        double mediaNumeri = (double) sommaNumeri / numeriLenght; 
        double mediaNumeriPari = (double) sommaNumeriPari / contatoreNumeriPari;
        double mediaNumeriDispari = (double) sommaNumeriDispari / contatoreNumeriDispari;

        System.out.println("La media dei numeri è " + mediaNumeri);
        System.out.println("La media dei numeri pari è " + mediaNumeriPari);
        System.out.println("La media dei numeri disapri è " + mediaNumeriDispari);
    }
    public static void main(String[] args){
        int[] arrayNumeri = {1, 8, 10, 23, 67, 4, 20};
        calcolaMedie(arrayNumeri);
    };
}
