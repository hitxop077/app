package Er;

import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JQAVH implements org.bouncycastle.crypto.IMpOqqn, wt.Lx1jI {
    public final byte[] aXYSYCVY;
    public int eLbhX59K;
    public final org.bouncycastle.crypto.SFMiYa eszJ2B0a;
    public long zDWsfFRp;

    public JQAVH(JQAVH jqavh) {
        this.aXYSYCVY = new byte[4];
        this.eszJ2B0a = jqavh.eszJ2B0a;
        eLbhX59K(jqavh);
    }

    public abstract void dUI84(byte[] bArr, int i10);

    public void eLbhX59K(JQAVH jqavh) {
        byte[] bArr = jqavh.aXYSYCVY;
        System.arraycopy(bArr, 0, this.aXYSYCVY, 0, bArr.length);
        this.eLbhX59K = jqavh.eLbhX59K;
        this.zDWsfFRp = jqavh.zDWsfFRp;
    }

    @Override // org.bouncycastle.crypto.IMpOqqn
    public int getByteLength() {
        return 64;
    }

    public abstract void ivfTYNl();

    public abstract void osx7Pl0E(long j10);

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.zDWsfFRp = 0L;
        this.eLbhX59K = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.aXYSYCVY;
            if (i10 >= bArr.length) {
                return;
            }
            bArr[i10] = 0;
            i10++;
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) {
        byte[] bArr = this.aXYSYCVY;
        int i10 = this.eLbhX59K;
        int i11 = i10 + 1;
        this.eLbhX59K = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            dUI84(bArr, 0);
            this.eLbhX59K = 0;
        }
        this.zDWsfFRp++;
    }

    public void zDWsfFRp() {
        long j10 = this.zDWsfFRp << 3;
        byte b10 = ByteCompanionObject.MIN_VALUE;
        while (true) {
            update(b10);
            if (this.eLbhX59K == 0) {
                osx7Pl0E(j10);
                ivfTYNl();
                return;
            }
            b10 = 0;
        }
    }

    public JQAVH(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        this.aXYSYCVY = new byte[4];
        this.eszJ2B0a = sFMiYa;
        this.eLbhX59K = 0;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        int iMax = Math.max(0, i11);
        if (this.eLbhX59K != 0) {
            int i13 = 0;
            while (true) {
                if (i13 >= iMax) {
                    i12 = i13;
                    break;
                }
                byte[] bArr2 = this.aXYSYCVY;
                int i14 = this.eLbhX59K;
                int i15 = i14 + 1;
                this.eLbhX59K = i15;
                int i16 = i13 + 1;
                bArr2[i14] = bArr[i13 + i10];
                if (i15 == 4) {
                    dUI84(bArr2, 0);
                    this.eLbhX59K = 0;
                    i12 = i16;
                    break;
                }
                i13 = i16;
            }
        }
        int i17 = iMax - 3;
        while (i12 < i17) {
            dUI84(bArr, i10 + i12);
            i12 += 4;
        }
        while (i12 < iMax) {
            byte[] bArr3 = this.aXYSYCVY;
            int i18 = this.eLbhX59K;
            this.eLbhX59K = i18 + 1;
            bArr3[i18] = bArr[i12 + i10];
            i12++;
        }
        this.zDWsfFRp += (long) iMax;
    }
}
