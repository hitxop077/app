package caylqlz;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI {
    public int ivfTYNl;
    public int[] zDWsfFRp;
    public int eszJ2B0a = 0;
    public int aXYSYCVY = -1;
    public int eLbhX59K = 0;

    public Lx1jI() {
        int[] iArr = new int[16];
        this.zDWsfFRp = iArr;
        this.ivfTYNl = iArr.length - 1;
    }

    public void aXYSYCVY() {
        this.eszJ2B0a = 0;
        this.aXYSYCVY = -1;
        this.eLbhX59K = 0;
    }

    public final void eLbhX59K() {
        int[] iArr = this.zDWsfFRp;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i10 = this.eszJ2B0a;
        int i11 = length2 - i10;
        System.arraycopy(iArr, i10, iArr2, 0, i11);
        System.arraycopy(this.zDWsfFRp, 0, iArr2, i11, i10);
        this.eszJ2B0a = 0;
        this.aXYSYCVY = this.eLbhX59K - 1;
        this.zDWsfFRp = iArr2;
        this.ivfTYNl = iArr2.length - 1;
    }

    public void eszJ2B0a(int i10) {
        if (this.eLbhX59K == this.zDWsfFRp.length) {
            eLbhX59K();
        }
        int i11 = (this.aXYSYCVY + 1) & this.ivfTYNl;
        this.aXYSYCVY = i11;
        this.zDWsfFRp[i11] = i10;
        this.eLbhX59K++;
    }

    public int ivfTYNl() {
        int i10 = this.eLbhX59K;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.zDWsfFRp;
        int i11 = this.eszJ2B0a;
        int i12 = iArr[i11];
        this.eszJ2B0a = (i11 + 1) & this.ivfTYNl;
        this.eLbhX59K = i10 - 1;
        return i12;
    }

    public boolean zDWsfFRp() {
        return this.eLbhX59K == 0;
    }
}
