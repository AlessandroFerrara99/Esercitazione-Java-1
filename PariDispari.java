public class PariDispari {
    public static void verifica(int numero){
        if(numero % 2 == 0){
            System.out.println("il numero è pari");
        } else {
            System.out.println("il numero è dispari");
        }
    }

    public static void main(String[] args){
        int numeroDispari = 7;
        verifica(numeroDispari);

        int numeroPari = 10;
        verifica(numeroPari);
    }
}
