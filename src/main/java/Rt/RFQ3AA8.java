package Rt;

import St.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 {
    public byte[] aXYSYCVY;
    public Lx1jI dUI84;
    public int osx7Pl0E;
    public boolean eszJ2B0a = true;
    public int eLbhX59K = 1;
    public boolean zDWsfFRp = false;
    public boolean ivfTYNl = false;

    public RFQ3AA8(byte[] bArr) {
        oZ7qYn(bArr);
    }

    public static void q1ORKN(int i10) {
        if (i10 < 0 || i10 > 2) {
            throw new IllegalArgumentException();
        }
    }

    public byte[] aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public void dUI84(int i10) {
        this.osx7Pl0E = i10;
    }

    public Lx1jI eLbhX59K() {
        return this.dUI84;
    }

    public void eszJ2B0a() {
        if (!this.eszJ2B0a) {
            throw new IllegalStateException();
        }
    }

    public boolean ivfTYNl() {
        return this.ivfTYNl;
    }

    public void oZ7qYn(byte[] bArr) {
        eszJ2B0a();
        bArr.getClass();
        this.aXYSYCVY = bArr;
    }

    public boolean osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public void qLLw0g(boolean z10) {
        eszJ2B0a();
        this.zDWsfFRp = z10;
    }

    public void rjljd6i(Lx1jI lx1jI) {
        this.dUI84 = lx1jI;
    }

    public String toString() {
        return new String(this.aXYSYCVY);
    }

    public int zDWsfFRp() {
        return this.eLbhX59K;
    }

    public void zPJpxWz(int i10) {
        eszJ2B0a();
        q1ORKN(i10);
        this.eLbhX59K = i10;
    }

    public RFQ3AA8(byte[] bArr, int i10, boolean z10, Lx1jI lx1jI) {
        oZ7qYn(bArr);
        zPJpxWz(i10);
        qLLw0g(z10);
        rjljd6i(lx1jI);
    }
}
