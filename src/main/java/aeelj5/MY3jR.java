package aeelj5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public int aXYSYCVY;
    public int eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public boolean osx7Pl0E;
    public float zDWsfFRp;

    public MY3jR(MY3jR mY3jR) {
        this.eLbhX59K = Integer.MIN_VALUE;
        this.zDWsfFRp = Float.NaN;
        this.ivfTYNl = null;
        this.eszJ2B0a = mY3jR.eszJ2B0a;
        this.aXYSYCVY = mY3jR.aXYSYCVY;
        this.eLbhX59K = mY3jR.eLbhX59K;
        this.zDWsfFRp = mY3jR.zDWsfFRp;
        this.ivfTYNl = mY3jR.ivfTYNl;
        this.osx7Pl0E = mY3jR.osx7Pl0E;
    }

    public static String eszJ2B0a(int i10) {
        String str = "00000000" + Integer.toHexString(i10);
        return "#" + str.substring(str.length() - 8);
    }

    public MY3jR aXYSYCVY() {
        return new MY3jR(this);
    }

    public String dUI84() {
        return this.ivfTYNl;
    }

    public boolean eLbhX59K() {
        return this.osx7Pl0E;
    }

    public int ivfTYNl() {
        return this.eLbhX59K;
    }

    public int oZ7qYn() {
        return this.aXYSYCVY;
    }

    public String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public void rjljd6i(float f10) {
        this.zDWsfFRp = f10;
    }

    public String toString() {
        String str = this.eszJ2B0a + ':';
        switch (this.aXYSYCVY) {
            case 900:
                return str + this.eLbhX59K;
            case 901:
                return str + this.zDWsfFRp;
            case 902:
                return str + eszJ2B0a(this.eLbhX59K);
            case 903:
                return str + this.ivfTYNl;
            case 904:
                return str + Boolean.valueOf(this.osx7Pl0E);
            case 905:
                return str + this.zDWsfFRp;
            default:
                return str + "????";
        }
    }

    public float zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public void zPJpxWz(int i10) {
        this.eLbhX59K = i10;
    }

    public MY3jR(String str, int i10, int i11) {
        this.eLbhX59K = Integer.MIN_VALUE;
        this.zDWsfFRp = Float.NaN;
        this.ivfTYNl = null;
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        if (i10 == 901) {
            this.zDWsfFRp = i11;
        } else {
            this.eLbhX59K = i11;
        }
    }

    public MY3jR(String str, int i10, float f10) {
        this.eLbhX59K = Integer.MIN_VALUE;
        this.ivfTYNl = null;
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
        this.zDWsfFRp = f10;
    }
}
