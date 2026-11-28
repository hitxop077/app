package p521r1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public int eszJ2B0a = 0;
    public MY3jR aXYSYCVY = MY3jR.NUMERIC;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    public void aXYSYCVY(int i10) {
        this.eszJ2B0a += i10;
    }

    public void dUI84() {
        this.aXYSYCVY = MY3jR.NUMERIC;
    }

    public boolean eLbhX59K() {
        return this.aXYSYCVY == MY3jR.ALPHA;
    }

    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public void ivfTYNl() {
        this.aXYSYCVY = MY3jR.ALPHA;
    }

    public void oZ7qYn(int i10) {
        this.eszJ2B0a = i10;
    }

    public void osx7Pl0E() {
        this.aXYSYCVY = MY3jR.ISO_IEC_646;
    }

    public boolean zDWsfFRp() {
        return this.aXYSYCVY == MY3jR.ISO_IEC_646;
    }
}
