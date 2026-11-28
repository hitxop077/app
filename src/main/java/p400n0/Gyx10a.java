package p400n0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a implements p369m0.Gyx10a {
    public final int aXYSYCVY;
    public final String eszJ2B0a;

    public Gyx10a(String str, int i10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
    }

    @Override // p369m0.Gyx10a
    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void dUI84() {
        if (this.eszJ2B0a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // p369m0.Gyx10a
    public double eLbhX59K() {
        if (this.aXYSYCVY == 0) {
            return 0.0d;
        }
        String strOsx7Pl0E = osx7Pl0E();
        try {
            return Double.valueOf(strOsx7Pl0E).doubleValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strOsx7Pl0E, "double"), e10);
        }
    }

    @Override // p369m0.Gyx10a
    public long eszJ2B0a() {
        if (this.aXYSYCVY == 0) {
            return 0L;
        }
        String strOsx7Pl0E = osx7Pl0E();
        try {
            return Long.valueOf(strOsx7Pl0E).longValue();
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strOsx7Pl0E, "long"), e10);
        }
    }

    @Override // p369m0.Gyx10a
    public boolean ivfTYNl() {
        if (this.aXYSYCVY == 0) {
            return false;
        }
        String strOsx7Pl0E = osx7Pl0E();
        if (Bv3FS.osx7Pl0E.matcher(strOsx7Pl0E).matches()) {
            return true;
        }
        if (Bv3FS.dUI84.matcher(strOsx7Pl0E).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strOsx7Pl0E, "boolean"));
    }

    public final String osx7Pl0E() {
        return zDWsfFRp().trim();
    }

    @Override // p369m0.Gyx10a
    public String zDWsfFRp() {
        if (this.aXYSYCVY == 0) {
            return "";
        }
        dUI84();
        return this.eszJ2B0a;
    }
}
