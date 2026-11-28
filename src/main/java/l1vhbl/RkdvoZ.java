package l1vhbl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ {
    public boolean aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public final byte[] eszJ2B0a = new byte[10];
    public int ivfTYNl;
    public int osx7Pl0E;
    public long zDWsfFRp;

    public void aXYSYCVY() {
        this.aXYSYCVY = false;
        this.eLbhX59K = 0;
    }

    public void eLbhX59K(LksRT6 lksRT6, long j10, int i10, int i11, int i12, LksRT6.MY3jR mY3jR) {
        t3jmd7k.MY3jR.dUI84(this.dUI84 <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.aXYSYCVY) {
            int i13 = this.eLbhX59K;
            int i14 = i13 + 1;
            this.eLbhX59K = i14;
            if (i13 == 0) {
                this.zDWsfFRp = j10;
                this.ivfTYNl = i10;
                this.osx7Pl0E = 0;
            }
            this.osx7Pl0E += i11;
            this.dUI84 = i12;
            if (i14 >= 16) {
                eszJ2B0a(lksRT6, mY3jR);
            }
        }
    }

    public void eszJ2B0a(LksRT6 lksRT6, LksRT6.MY3jR mY3jR) {
        if (this.eLbhX59K > 0) {
            lksRT6.osx7Pl0E(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, mY3jR);
            this.eLbhX59K = 0;
        }
    }

    public void zDWsfFRp(HicDZW hicDZW) {
        if (this.aXYSYCVY) {
            return;
        }
        hicDZW.oZ7qYn(this.eszJ2B0a, 0, 10);
        hicDZW.zPJpxWz();
        if (q57uv07c.AAnYcst.rjljd6i(this.eszJ2B0a) == 0) {
            return;
        }
        this.aXYSYCVY = true;
    }
}
