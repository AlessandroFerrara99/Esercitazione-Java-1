import java.util.Scanner;

public class GeneratoreArray {
    public static int[] arrayIntAssign(int[] emptyArray, Scanner numberInput){
        int numeroDaInserire;
        for(int i = 0; i < emptyArray.length; i++){
            System.out.println("che numero vuoi inserire all'indice " + i + "?");
            numeroDaInserire = numberInput.nextInt();
            emptyArray[i] = numeroDaInserire;
        }
        return emptyArray;
    }

    public static void calculateArraySum(int[] array){
        int total = 0;
        for(int elemento : array){
            total += elemento;
        }
        System.out.println("La sommatoria del tuo array è: " + total);
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in); 
        System.out.println("Inserisci la grandezza del tuo Array: ");
        
        int lunghezzaArray = input.nextInt();

        

        int[] arrayUtente = new int[lunghezzaArray];

        arrayUtente = arrayIntAssign(arrayUtente, input);

        calculateArraySum(arrayUtente);
        input.close();
    }
}
