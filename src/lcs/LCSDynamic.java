/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lcs;

/**
 *
 * @author omari
 */
public class LCSDynamic {

    public LCSDynamic() {
    }
    
    public static LCSResultDynamic run(String x, String y)
    {
        int n=x.length();
        int m=y.length();
        String best ="";
        int count=0;
        int[][] table = new int[n<m ? n + 1 : m + 1][n>m ? n + 1 : m + 1 ];
        String shortstr,longstr;
        if(n>=m)
        {
            longstr=x;
            shortstr=y;
        }
        else
        {
            longstr=y;
            shortstr=x;
        }
        long start = System.nanoTime();
        
        for(int i = 1;i < table.length;i++)
        {
            for(int j = 1;j < table[0].length;j++)
            {
                count++;
                if(shortstr.toLowerCase().charAt(i-1)==longstr.toLowerCase().charAt(j-1))
                {
                    table[i][j]=table[i-1][j-1]+1;
                }
                else
                {
                    table[i][j]=Math.max(table[i-1][j], table[i][j-1]);
                }
            }
        }
        
        int s=shortstr.length();
        int l=longstr.length();
        String rev="";
        while(s>0 && l>0)
        {
            if(shortstr.toLowerCase().charAt(s-1)==longstr.toLowerCase().charAt(l-1))
            {
                rev+=shortstr.charAt(s-1);
                s--;
                l--;
            }
            else if(table[s-1][l]>=table[s][l-1])
            {
                s--;
            }
            else
            {
                l--;
            }
        }
        
        for(int i=rev.length()-1;i>=0;i--)
        {
            best+=rev.charAt(i);
        }
        
        best=best.toUpperCase();
        
        long end = System.nanoTime();
        long timeMs = (end - start);
        
        return new LCSResultDynamic(best.length(), best, timeMs, count,table);
    }
}
