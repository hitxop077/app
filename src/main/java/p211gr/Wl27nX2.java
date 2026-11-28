package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public class Wl27nX2 {
    public int aXYSYCVY = 0;
    public String eszJ2B0a;

    public Wl27nX2(String str) {
        this.eszJ2B0a = str;
    }

    public String aXYSYCVY() {
        int i10 = this.aXYSYCVY;
        if (i10 == -1) {
            return null;
        }
        int iIndexOf = this.eszJ2B0a.indexOf(46, i10);
        if (iIndexOf == -1) {
            String strSubstring = this.eszJ2B0a.substring(this.aXYSYCVY);
            this.aXYSYCVY = -1;
            return strSubstring;
        }
        String strSubstring2 = this.eszJ2B0a.substring(this.aXYSYCVY, iIndexOf);
        this.aXYSYCVY = iIndexOf + 1;
        return strSubstring2;
    }

    public boolean eszJ2B0a() {
        return this.aXYSYCVY != -1;
    }
}
