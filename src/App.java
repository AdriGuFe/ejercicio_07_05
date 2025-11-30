public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Vaya introduciendo números enteros y pulsando INTRO:");
        int []num=new int[8];
        for (int i=0;i<num.length;i++){
            num[i]=Integer.parseInt(System.console().readLine());
        }
        System.out.println();
        int max=num[0];
        int min=num[0];
        for (int i=0;i<num.length;i++){
            if (num[i]>max){
                max=num[i];
            }
            if (num[i]<min){
                min=num[i];
            }
        }

        for (int i=0;i<num.length;i++){
            System.out.println((num[i]==max)?num[i]+" máximo":(num[i]==min)?num[i]+" mínimo":num[i]);
        }
    }
}
