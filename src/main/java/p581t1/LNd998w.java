package p581t1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public int ivfTYNl = -1;
    public final int zDWsfFRp;

    public LNd998w(int i10, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
    }

    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean dUI84() {
        return oZ7qYn(this.ivfTYNl);
    }

    public int eLbhX59K() {
        return this.ivfTYNl;
    }

    public int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public boolean oZ7qYn(int i10) {
        return i10 != -1 && this.eLbhX59K == (i10 % 3) * 3;
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY - this.eszJ2B0a;
    }

    public void rjljd6i(int i10) {
        this.ivfTYNl = i10;
    }

    public String toString() {
        return this.ivfTYNl + "|" + this.zDWsfFRp;
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public void zPJpxWz() {
        this.ivfTYNl = ((this.zDWsfFRp / 30) * 3) + (this.eLbhX59K / 3);
    }
}
