package h7sblt;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w {
    public final char aXYSYCVY;
    public final double eLbhX59K;
    public final List eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final double zDWsfFRp;

    public LNd998w(List list, char c10, double d10, double d11, String str, String str2) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = c10;
        this.eLbhX59K = d10;
        this.zDWsfFRp = d11;
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
    }

    public static int eLbhX59K(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public double aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return eLbhX59K(this.aXYSYCVY, this.osx7Pl0E, this.ivfTYNl);
    }
}
