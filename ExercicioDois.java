public class ExercicioDois {
    
    public static int ANO_ATUAL = 2026;

    public static int bornIn(int idade){
        return (ANO_ATUAL-idade);
    }
    public static int twentyYearsBefore(){
        return bornIn(20);
    }

    public static void main(String[] args) {
        System.out.println("Ano de nascimento de quem tem 20 anos: "+ twentyYearsBefore());
    }

}
