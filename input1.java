import java.io.InputStreamReader;
import java.io.IOException;
import java.io.BufferedReader;

class Main {
    public static void main(String[] args) throws IOException{
        System.out.println("Enter a Number:-");
        
        InputStreamReader in=new InputStreamReader(System.in);
        BufferedReader bf=new BufferedReader(in);
        
        int num=Integer.parseInt(bf.readLine());
        System.out.println(num);
    }
}