/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lcs;

/**
 *
 * @author omari
 */
public class LCSResult {
    public int length;
    public String lcs;
    public long timeMs;
    public long subsequenceCount;

    public LCSResult(int length, String lcs, long timeMs, long subsequenceCount) {
        this.length = length;
        this.lcs = lcs;
        this.timeMs = timeMs;
        this.subsequenceCount = subsequenceCount;
    }
}
