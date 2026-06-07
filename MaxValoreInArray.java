public class MaxValoreInArray {
    public static void max(int[] arrayDaControllare){
        int valoreVincente = 0;
        for(int numero : arrayDaControllare){
           valoreVincente = (numero > valoreVincente) ? numero : valoreVincente;  
        } 
        System.out.println(valoreVincente + " è il numero più grande nell'array");
    }
    public static void main(String[] args){
        int[] arrayDaControllare = { 1, -4, 6, -8, 9, 30, 43, 12, 54, 32, 1, 0}; 
        max(arrayDaControllare);
    }
}
