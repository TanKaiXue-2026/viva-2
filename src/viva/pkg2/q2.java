package viva.pkg2;
import java.util.Scanner;

public class q2 {
   
    public static String compress(String message){
        String result = "";
        int i=0;
         while (i < message.length()) {
            char letter=message.charAt(i);
            int count=0;
            // 一直到字母不一样为止
            while(i < message.length() && message.charAt(i) == letter){
                count++;
                i++;
            }
            result = result + letter + count;
        //这里是输出A几个，然后轮到B几个这样
        }
        return result;
    }
    
    public static boolean isValidEncoded(String encoded){
        //第二个条规，1到100
        if(encoded.length()<1||encoded.length()>100){
            return false;
        }
        for (int i = 0; i < encoded.length(); i++) {
            char letter=encoded.charAt(i);
            //第一个条规，一定大字母
             if(letter<'A'||letter>'Z'){
                  return false;
             }
             //这个是确保每个字母后面要有数字，比如一个A后面也要有A1这样
            i++;
            if(i>=encoded.length()){
                return false;
            }
            //看看有没有0
            char temp=encoded.charAt(i);
            if(temp<'1'||temp>'9'){
                return false;
            }
            //这个比较熟悉，就是看如果有二位数，跳过
            if(i+1<encoded.length()&&encoded.charAt(i+1)>='0'&&encoded.charAt(i+1)<='9'){
                i++;
            }
           
        }
        return true;
    }
    
    public static String decompress(String encoded){
        String result = "";
        for (int i = 0; i < encoded.length(); i++) {
            char letter=encoded.charAt(i);
            i++;
            
            int count=encoded.charAt(i)-'0';
            if(i+1<encoded.length()&&encoded.charAt(i+1)>='0'&&encoded.charAt(i+1)<='9'){
                i++;
                count=count*10+(encoded.charAt(i)-'0');
            }
            for (int j = 0; j < count; j++) {
                result=result+letter;
            }
        }
        return result;
    }
    
    
    //pdf没给这个method，我要自己加
    public static boolean isValidMessage(String message){
        if(message.length()<1||message.length()>99){
            return false;
        }
        for (int i = 0; i < message.length(); i++) {
            char letter=message.charAt(i);
            if(letter<'A'||letter>'Z'){
                return false;
            }
        }
        return true;
    }
    
    
    
    public static void main(String[] args) {
        boolean keepgoing=true;
        Scanner in= new Scanner(System.in);
        
        while(keepgoing==true){
        System.out.print("1. Compress \n2. Decompress \n0. Exit \nEnter choice: ");
        int choice=in.nextInt();
        
        switch(choice){
            case 1:
                System.out.print("Enter message: ");
                String message=in.next();
                boolean yes_or_no=isValidMessage(message);
                
                if(yes_or_no==true){
                    String compress_message=compress(message);
                    System.out.println("Compressed message: "+compress_message);
                }
                else{
                    System.out.println("Invalid Input");
                }
                break;
            
            case 2:
                System.out.print("Enter encoded message: ");
                String message2=in.next();
                if(isValidEncoded(message2)==true){
                String decompressed_message=decompress(message2);
                System.out.println("Decompressed message: "+decompressed_message);
                }
                else{
                    System.out.println("Invalid encoded message");
                }
                break;
                
            case 0:
                System.out.println("Program ended");
                keepgoing=false;
                break;
                
            default:
                    System.out.println("Invalid choice.");
            }
        System.out.println();
        }
        
    }
}

