/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lcs;

/**
 *
 * @author omari
 */
public class LCSResultDynamic {
    public int length;
    public String lcs;
    public long timeMs;
    public long subsequenceCount;
    int[][] x;

    public LCSResultDynamic(int length, String lcs, long timeMs, long subsequenceCount, int[][] x) {
        this.length = length;
        this.lcs = lcs;
        this.timeMs = timeMs;
        this.subsequenceCount = subsequenceCount;
        this.x=x;
    }
}
