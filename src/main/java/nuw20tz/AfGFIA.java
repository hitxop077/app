package nuw20tz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AfGFIA {
    public final int aXYSYCVY;
    public final int eszJ2B0a;
    public static final AfGFIA eLbhX59K = new AfGFIA(0, 0);
    public static final AfGFIA zDWsfFRp = new AfGFIA(1, 8);
    public static final AfGFIA ivfTYNl = new AfGFIA(2, 10);
    public static final AfGFIA osx7Pl0E = new AfGFIA(3, 10);
    public static final AfGFIA dUI84 = new AfGFIA(4, 10);
    public static final AfGFIA oZ7qYn = new AfGFIA(5, 10);
    public static final AfGFIA rjljd6i = new AfGFIA(6, 10);
    public static final AfGFIA zPJpxWz = new AfGFIA(6, 8);

    public AfGFIA(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public static String eLbhX59K(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AfGFIA) {
            AfGFIA afGFIA = (AfGFIA) obj;
            if (this.eszJ2B0a == afGFIA.aXYSYCVY() && this.aXYSYCVY == afGFIA.eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY;
    }

    public boolean ivfTYNl() {
        return (aXYSYCVY() == 0 || aXYSYCVY() == 2 || eszJ2B0a() == 0) ? false : true;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + eLbhX59K(this.eszJ2B0a) + ", bitDepth=" + this.aXYSYCVY + "}";
    }

    public boolean zDWsfFRp() {
        return ivfTYNl() && aXYSYCVY() != 1 && eszJ2B0a() == 10;
    }
}
