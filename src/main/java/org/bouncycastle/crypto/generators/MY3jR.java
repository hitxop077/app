package org.bouncycastle.crypto.generators;

import Or.AL02fFI;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR implements org.bouncycastle.crypto.XR9Xco {
    public LksRT6 aXYSYCVY;
    public byte[] eLbhX59K;
    public int eszJ2B0a;
    public byte[] zDWsfFRp;

    public MY3jR(int i10, LksRT6 lksRT6) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = lksRT6;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public int generateBytes(byte[] bArr, int i10, int i11) {
        int i12 = i11;
        int i13 = i10;
        if (bArr.length - i12 < i13) {
            throw new AfGFIA("output buffer too small");
        }
        long j10 = i12;
        int digestSize = this.aXYSYCVY.getDigestSize();
        if (j10 > 8589934591L) {
            throw new IllegalArgumentException("Output length too large");
        }
        long j11 = digestSize;
        int i14 = (int) (((j10 + j11) - 1) / j11);
        byte[] bArr2 = new byte[this.aXYSYCVY.getDigestSize()];
        byte[] bArr3 = new byte[4];
        wt.SFMiYa.dUI84(this.eszJ2B0a, bArr3, 0);
        int i15 = this.eszJ2B0a & (-256);
        for (int i16 = 0; i16 < i14; i16++) {
            LksRT6 lksRT6 = this.aXYSYCVY;
            byte[] bArr4 = this.eLbhX59K;
            lksRT6.update(bArr4, 0, bArr4.length);
            this.aXYSYCVY.update(bArr3, 0, 4);
            byte[] bArr5 = this.zDWsfFRp;
            if (bArr5 != null) {
                this.aXYSYCVY.update(bArr5, 0, bArr5.length);
            }
            this.aXYSYCVY.doFinal(bArr2, 0);
            if (i12 > digestSize) {
                System.arraycopy(bArr2, 0, bArr, i13, digestSize);
                i13 += digestSize;
                i12 -= digestSize;
            } else {
                System.arraycopy(bArr2, 0, bArr, i13, i12);
            }
            byte b10 = (byte) (bArr3[3] + 1);
            bArr3[3] = b10;
            if (b10 == 0) {
                i15 += 256;
                wt.SFMiYa.dUI84(i15, bArr3, 0);
            }
        }
        this.aXYSYCVY.reset();
        return (int) j10;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public void init(org.bouncycastle.crypto.H8UuVVi h8UuVVi) {
        if (!(h8UuVVi instanceof AL02fFI)) {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
        AL02fFI aL02fFI = (AL02fFI) h8UuVVi;
        this.eLbhX59K = aL02fFI.aXYSYCVY();
        this.zDWsfFRp = aL02fFI.eszJ2B0a();
    }
}
