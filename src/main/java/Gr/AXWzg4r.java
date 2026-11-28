package Gr;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r implements org.bouncycastle.crypto.FsJiNjAN {
    public O5Z56VT6 aXYSYCVY;
    public ArrayList dUI84;
    public byte[] eLbhX59K;
    public boolean eszJ2B0a;
    public byte[] ivfTYNl;
    public byte[] osx7Pl0E;
    public byte[] zDWsfFRp;

    public AXWzg4r(int i10) {
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(i10);
        this.aXYSYCVY = o5z56vt6;
        this.eLbhX59K = new byte[o5z56vt6.eszJ2B0a() / 2];
        this.ivfTYNl = new byte[this.aXYSYCVY.eszJ2B0a()];
        this.osx7Pl0E = new byte[this.aXYSYCVY.eszJ2B0a()];
        this.dUI84 = new ArrayList();
        this.zDWsfFRp = new byte[4];
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        if (this.eszJ2B0a) {
            throw new IllegalStateException("not set for unwrapping");
        }
        if (i11 % this.aXYSYCVY.eszJ2B0a() != 0) {
            throw new org.bouncycastle.crypto.AXWzg4r("unwrap data must be a multiple of " + this.aXYSYCVY.eszJ2B0a() + " bytes");
        }
        int iEszJ2B0a = (i11 * 2) / this.aXYSYCVY.eszJ2B0a();
        int i12 = iEszJ2B0a - 1;
        int i13 = i12 * 6;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        byte[] bArr3 = new byte[this.aXYSYCVY.eszJ2B0a() / 2];
        System.arraycopy(bArr2, 0, bArr3, 0, this.aXYSYCVY.eszJ2B0a() / 2);
        this.dUI84.clear();
        int iEszJ2B0a2 = i11 - (this.aXYSYCVY.eszJ2B0a() / 2);
        int iEszJ2B0a3 = this.aXYSYCVY.eszJ2B0a() / 2;
        while (iEszJ2B0a2 != 0) {
            byte[] bArr4 = new byte[this.aXYSYCVY.eszJ2B0a() / 2];
            System.arraycopy(bArr2, iEszJ2B0a3, bArr4, 0, this.aXYSYCVY.eszJ2B0a() / 2);
            this.dUI84.add(bArr4);
            iEszJ2B0a2 -= this.aXYSYCVY.eszJ2B0a() / 2;
            iEszJ2B0a3 += this.aXYSYCVY.eszJ2B0a() / 2;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            System.arraycopy(this.dUI84.get(iEszJ2B0a - 2), 0, bArr2, 0, this.aXYSYCVY.eszJ2B0a() / 2);
            System.arraycopy(bArr3, 0, bArr2, this.aXYSYCVY.eszJ2B0a() / 2, this.aXYSYCVY.eszJ2B0a() / 2);
            eLbhX59K(i13 - i14, this.zDWsfFRp, 0);
            for (int i15 = 0; i15 < 4; i15++) {
                int iEszJ2B0a4 = (this.aXYSYCVY.eszJ2B0a() / 2) + i15;
                bArr2[iEszJ2B0a4] = (byte) (bArr2[iEszJ2B0a4] ^ this.zDWsfFRp[i15]);
            }
            this.aXYSYCVY.eLbhX59K(bArr2, 0, bArr2, 0);
            System.arraycopy(bArr2, 0, bArr3, 0, this.aXYSYCVY.eszJ2B0a() / 2);
            for (int i16 = 2; i16 < iEszJ2B0a; i16++) {
                int i17 = iEszJ2B0a - i16;
                System.arraycopy(this.dUI84.get(i17 - 1), 0, this.dUI84.get(i17), 0, this.aXYSYCVY.eszJ2B0a() / 2);
            }
            System.arraycopy(bArr2, this.aXYSYCVY.eszJ2B0a() / 2, this.dUI84.get(0), 0, this.aXYSYCVY.eszJ2B0a() / 2);
        }
        System.arraycopy(bArr3, 0, bArr2, 0, this.aXYSYCVY.eszJ2B0a() / 2);
        int iEszJ2B0a5 = this.aXYSYCVY.eszJ2B0a() / 2;
        for (int i18 = 0; i18 < i12; i18++) {
            System.arraycopy(this.dUI84.get(i18), 0, bArr2, iEszJ2B0a5, this.aXYSYCVY.eszJ2B0a() / 2);
            iEszJ2B0a5 += this.aXYSYCVY.eszJ2B0a() / 2;
        }
        System.arraycopy(bArr2, i11 - this.aXYSYCVY.eszJ2B0a(), this.ivfTYNl, 0, this.aXYSYCVY.eszJ2B0a());
        byte[] bArr5 = new byte[i11 - this.aXYSYCVY.eszJ2B0a()];
        if (!wt.MY3jR.eLbhX59K(this.ivfTYNl, this.osx7Pl0E)) {
            throw new org.bouncycastle.crypto.PGzD6265("checksum failed");
        }
        System.arraycopy(bArr2, 0, bArr5, 0, i11 - this.aXYSYCVY.eszJ2B0a());
        return bArr5;
    }

    public final void eLbhX59K(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >> 24);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (!this.eszJ2B0a) {
            throw new IllegalStateException("not set for wrapping");
        }
        if (i11 % this.aXYSYCVY.eszJ2B0a() != 0) {
            throw new org.bouncycastle.crypto.AXWzg4r("wrap data must be a multiple of " + this.aXYSYCVY.eszJ2B0a() + " bytes");
        }
        if (i10 + i11 > bArr.length) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        int iEszJ2B0a = ((i11 / this.aXYSYCVY.eszJ2B0a()) + 1) * 2;
        int i12 = iEszJ2B0a - 1;
        int i13 = i12 * 6;
        int iEszJ2B0a2 = this.aXYSYCVY.eszJ2B0a() + i11;
        byte[] bArr2 = new byte[iEszJ2B0a2];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        System.arraycopy(bArr2, 0, this.eLbhX59K, 0, this.aXYSYCVY.eszJ2B0a() / 2);
        this.dUI84.clear();
        int iEszJ2B0a3 = iEszJ2B0a2 - (this.aXYSYCVY.eszJ2B0a() / 2);
        int iEszJ2B0a4 = this.aXYSYCVY.eszJ2B0a() / 2;
        while (iEszJ2B0a3 != 0) {
            byte[] bArr3 = new byte[this.aXYSYCVY.eszJ2B0a() / 2];
            System.arraycopy(bArr2, iEszJ2B0a4, bArr3, 0, this.aXYSYCVY.eszJ2B0a() / 2);
            this.dUI84.add(bArr3);
            iEszJ2B0a3 -= this.aXYSYCVY.eszJ2B0a() / 2;
            iEszJ2B0a4 += this.aXYSYCVY.eszJ2B0a() / 2;
        }
        int i14 = 0;
        while (i14 < i13) {
            System.arraycopy(this.eLbhX59K, 0, bArr2, 0, this.aXYSYCVY.eszJ2B0a() / 2);
            System.arraycopy(this.dUI84.get(0), 0, bArr2, this.aXYSYCVY.eszJ2B0a() / 2, this.aXYSYCVY.eszJ2B0a() / 2);
            this.aXYSYCVY.eLbhX59K(bArr2, 0, bArr2, 0);
            i14++;
            eLbhX59K(i14, this.zDWsfFRp, 0);
            for (int i15 = 0; i15 < 4; i15++) {
                int iEszJ2B0a5 = (this.aXYSYCVY.eszJ2B0a() / 2) + i15;
                bArr2[iEszJ2B0a5] = (byte) (bArr2[iEszJ2B0a5] ^ this.zDWsfFRp[i15]);
            }
            System.arraycopy(bArr2, this.aXYSYCVY.eszJ2B0a() / 2, this.eLbhX59K, 0, this.aXYSYCVY.eszJ2B0a() / 2);
            for (int i16 = 2; i16 < iEszJ2B0a; i16++) {
                System.arraycopy(this.dUI84.get(i16 - 1), 0, this.dUI84.get(i16 - 2), 0, this.aXYSYCVY.eszJ2B0a() / 2);
            }
            System.arraycopy(bArr2, 0, this.dUI84.get(iEszJ2B0a - 2), 0, this.aXYSYCVY.eszJ2B0a() / 2);
        }
        System.arraycopy(this.eLbhX59K, 0, bArr2, 0, this.aXYSYCVY.eszJ2B0a() / 2);
        int iEszJ2B0a6 = this.aXYSYCVY.eszJ2B0a() / 2;
        for (int i17 = 0; i17 < i12; i17++) {
            System.arraycopy(this.dUI84.get(i17), 0, bArr2, iEszJ2B0a6, this.aXYSYCVY.eszJ2B0a() / 2);
            iEszJ2B0a6 += this.aXYSYCVY.eszJ2B0a() / 2;
        }
        return bArr2;
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public String getAlgorithmName() {
        return "DSTU7624WrapEngine";
    }

    @Override // org.bouncycastle.crypto.FsJiNjAN
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof Or.TPlO3) {
            jqavh = ((Or.TPlO3) jqavh).eszJ2B0a();
        }
        this.eszJ2B0a = z10;
        if (!(jqavh instanceof Or.VX4rr)) {
            throw new IllegalArgumentException("invalid parameters passed to DSTU7624WrapEngine");
        }
        this.aXYSYCVY.init(z10, jqavh);
    }
}
