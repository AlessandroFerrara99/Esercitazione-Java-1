public class IndiciPariArray {
    public static void stampaIndiciPari(String [] array){
        for(int i = 0; i < array.length; i++){
            if(i % 2 == 0){
                System.out.println(array[i] + " è in posizione pari");     
            }
        }
    }
    public static void main(String[] args){
        String[] arrayDaStampare = {"primo", "secondo", "terzo", "quarto", "quinto"};
        stampaIndiciPari(arrayDaStampare);
    }
}
