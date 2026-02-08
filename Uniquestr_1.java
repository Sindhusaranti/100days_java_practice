import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.Map;
public class Uniquestr_1
{
    public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the no.of test cases:");
            int n=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter "+n+ " strings:");

            LinkedHashMap<String, Integer> map=new LinkedHashMap<>();

            for(int i=0;i<n;i++)
            {
                String s=sc.nextLine();
                map.put(s,map.getOrDefault(s,0)+1);
            }
            int count=0;
            String result="-1";
            System.out.println("Enter the no.of time one key must repeat:");
             int k=sc.nextInt();
            for(Map.Entry<String,Integer> entry:map.entrySet())
            {
                  if(entry.getValue()==1)
                    count++;
                if(count==k)
                {
                    result=entry.getKey();
                    break;
                }

            }
            System.out.println("The key is :"+ result);
            sc.close();
                }
    
}