package l1vhbl;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn {
    public final int aXYSYCVY;
    public int eLbhX59K;
    public final byte[] eszJ2B0a;
    public int zDWsfFRp;

    public IMpOqqn(byte[] bArr) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = bArr.length;
    }

    public int aXYSYCVY() {
        return (this.eLbhX59K * 8) + this.zDWsfFRp;
    }

    public boolean eLbhX59K() {
        boolean z10 = (((this.eszJ2B0a[this.eLbhX59K] & UByte.MAX_VALUE) >> this.zDWsfFRp) & 1) == 1;
        ivfTYNl(1);
        return z10;
    }

    public final void eszJ2B0a() {
        int i10;
        int i11 = this.eLbhX59K;
        t3jmd7k.MY3jR.osx7Pl0E(i11 >= 0 && (i11 < (i10 = this.aXYSYCVY) || (i11 == i10 && this.zDWsfFRp == 0)));
    }

    public void ivfTYNl(int i10) {
        int i11 = i10 / 8;
        int i12 = this.eLbhX59K + i11;
        this.eLbhX59K = i12;
        int i13 = this.zDWsfFRp + (i10 - (i11 * 8));
        this.zDWsfFRp = i13;
        if (i13 > 7) {
            this.eLbhX59K = i12 + 1;
            this.zDWsfFRp = i13 - 8;
        }
        eszJ2B0a();
    }

    public int zDWsfFRp(int i10) {
        int i11 = this.eLbhX59K;
        int iMin = Math.min(i10, 8 - this.zDWsfFRp);
        int i12 = i11 + 1;
        int i13 = ((this.eszJ2B0a[i11] & UByte.MAX_VALUE) >> this.zDWsfFRp) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.eszJ2B0a[i12] & UByte.MAX_VALUE) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        ivfTYNl(i10);
        return i14;
    }
}
