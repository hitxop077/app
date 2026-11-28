package fu36n3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public float aXYSYCVY;
    public float eLbhX59K;
    public float eszJ2B0a;
    public float zDWsfFRp;

    public N1vNRFSd(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void dUI84(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }

    public final float eLbhX59K() {
        return this.eLbhX59K;
    }

    public final float eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public final void ivfTYNl(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = Math.max(f10, this.eszJ2B0a);
        this.aXYSYCVY = Math.max(f11, this.aXYSYCVY);
        this.eLbhX59K = Math.min(f12, this.eLbhX59K);
        this.zDWsfFRp = Math.min(f13, this.zDWsfFRp);
    }

    public final void oZ7qYn(float f10) {
        this.zDWsfFRp = f10;
    }

    public final boolean osx7Pl0E() {
        return this.eszJ2B0a >= this.eLbhX59K || this.aXYSYCVY >= this.zDWsfFRp;
    }

    public final void qLLw0g(float f10) {
        this.aXYSYCVY = f10;
    }

    public final void rjljd6i(float f10) {
        this.eszJ2B0a = f10;
    }

    public String toString() {
        return "MutableRect(" + RFQ3AA8.eszJ2B0a(this.eszJ2B0a, 1) + ", " + RFQ3AA8.eszJ2B0a(this.aXYSYCVY, 1) + ", " + RFQ3AA8.eszJ2B0a(this.eLbhX59K, 1) + ", " + RFQ3AA8.eszJ2B0a(this.zDWsfFRp, 1) + ')';
    }

    public final float zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final void zPJpxWz(float f10) {
        this.eLbhX59K = f10;
    }
}
