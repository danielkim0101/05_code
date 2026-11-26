import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.io.*;
public class Homework9 {
    public static void main(String[] args) {
        Map<String, String> db= new HashMap<>();
        String filename= "db.txt";
        
        try{
            FileReader fr= new FileReader(filename);
            BufferedReader f= new BufferedReader(fr);
            String data;
            while((data=f.readLine())!=null){
                String parts[]= data.trim().split("\\s+");
                db.put(parts[0],parts[1]);
               
            }
            f.close();    
        }
        catch(Exception e){
            e.printStackTrace();
        }
        Scanner sc= new Scanner(System.in);
        while(true){
            System.out.println("id와 password를 입력해주세요.");
            System.out.print("id: ");
            String id= sc.nextLine();
            id=id.trim();
        if (db.containsKey(id)){
            System.out.printf("password: ");
            String pw= sc.nextLine();
            pw=pw.trim();
            if(db.get(id).equals(pw)){
                System.out.println("id와 비밀번호가 일치합니다.");
                break;
            }
            else{
                System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
                continue;
            }
        }
        else{
            System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
        }
        }  
        sc.close();
    }   
}
