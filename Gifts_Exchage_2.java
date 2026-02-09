//Problem Statement
/*The royal family exchanges gifts at Christmas, where the youngest member receives gifts from everyone but doesn't give any gifts. Given the data for all the exchanged gifts among the family members, you need to identify the youngest member, who is the one receiving gifts from everyone but not giving any.

Note: A family member does not give more than one gift to the same member.

Input Format
The first line of the input contains two integers n and m denoting the number of family members and the number of gifts that were exchanged.

The next m lines contain two integers each. In the ith line, two integers ai, bi represent that a gift was given by ai to bi.

Output Format
Print a single integer, the number that represents the youngest member of the family.

If no such member is found, print “-1” instead.

Constraints
1 <= n <= 104

0 <= m <= 105

1 <= ai, bi, <= n

Sample Testcase 0
Testcase Input
2 1
1 2
Testcase Output
2
Explanation
Family member 1 gave a gift to family member 2. Now, we can see that 2 did not give any gift to anyone but received a gift from all other members (member 1). Hence, 2 is the youngest member.
Sample Testcase 1
Testcase Input
3 2
1 3
2 3
Testcase Output
3*/

import java.util.Scanner;
public class Gifts_Exchage_2{
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter no.of family memnbers:");
    int n=sc.nextInt();
    System.out.println("Enter no.of gifts exchanged:");
    int m=sc.nextInt();
    int[] gives=new int[n+1];
    int[] recieves=new int[n+1];

    for(int i=0;i<m;i++)
    {
        int a=sc.nextInt();
        int b=sc.nextInt();

        gives[a]++;
        recieves[b]++;
    }
    int answer=-1;
    for(int i=1;i<=n;i++)
    {
       if(gives[i]==0 && recieves[i]==n-1)
        {
             answer=i;
             break;
        } 
    }
    System.out.println("The youngestone is: "+ answer);
    sc.close();
}
}