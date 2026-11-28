package Cr;

import Or.AL02fFI;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.H8UuVVi;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements XR9Xco {
    public byte[] aXYSYCVY;
    public byte[] eLbhX59K;
    public LksRT6 eszJ2B0a;
    public int zDWsfFRp;

    public MY3jR(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
        this.zDWsfFRp = lksRT6.getDigestSize();
    }

    public final void eszJ2B0a(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public int generateBytes(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        if (i11 <= 0) {
            throw new IllegalArgumentException("len must be > 0");
        }
        if (bArr.length - i11 < i10) {
            throw new AfGFIA("output buffer too small");
        }
        byte[] bArr2 = new byte[this.zDWsfFRp];
        byte[] bArr3 = new byte[4];
        this.eszJ2B0a.reset();
        int i14 = 1;
        if (i11 > this.zDWsfFRp) {
            i12 = 0;
            while (true) {
                eszJ2B0a(i14, bArr3);
                this.eszJ2B0a.update(bArr3, 0, 4);
                LksRT6 lksRT6 = this.eszJ2B0a;
                byte[] bArr4 = this.aXYSYCVY;
                lksRT6.update(bArr4, 0, bArr4.length);
                LksRT6 lksRT7 = this.eszJ2B0a;
                byte[] bArr5 = this.eLbhX59K;
                lksRT7.update(bArr5, 0, bArr5.length);
                this.eszJ2B0a.doFinal(bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i10 + i12, this.zDWsfFRp);
                int i15 = this.zDWsfFRp;
                i12 += i15;
                i13 = i14 + 1;
                if (i14 >= i11 / i15) {
                    break;
                }
                i14 = i13;
            }
            i14 = i13;
        } else {
            i12 = 0;
        }
        if (i12 < i11) {
            eszJ2B0a(i14, bArr3);
            this.eszJ2B0a.update(bArr3, 0, 4);
            LksRT6 lksRT8 = this.eszJ2B0a;
            byte[] bArr6 = this.aXYSYCVY;
            lksRT8.update(bArr6, 0, bArr6.length);
            LksRT6 lksRT9 = this.eszJ2B0a;
            byte[] bArr7 = this.eLbhX59K;
            lksRT9.update(bArr7, 0, bArr7.length);
            this.eszJ2B0a.doFinal(bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, i10 + i12, i11 - i12);
        }
        return i11;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public void init(H8UuVVi h8UuVVi) {
        if (!(h8UuVVi instanceof AL02fFI)) {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
        AL02fFI aL02fFI = (AL02fFI) h8UuVVi;
        this.aXYSYCVY = aL02fFI.aXYSYCVY();
        this.eLbhX59K = aL02fFI.eszJ2B0a();
    }
}
