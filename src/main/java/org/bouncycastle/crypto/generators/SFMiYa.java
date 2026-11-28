package org.bouncycastle.crypto.generators;

import Or.ECK8f;
import Or.VX4rr;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa implements org.bouncycastle.crypto.XR9Xco {
    public int aXYSYCVY;
    public byte[] eLbhX59K;
    public Jr.W7Cnq5 eszJ2B0a;
    public int ivfTYNl;
    public byte[] zDWsfFRp;

    public SFMiYa(LksRT6 lksRT6) {
        this.eszJ2B0a = new Jr.W7Cnq5(lksRT6);
        this.aXYSYCVY = lksRT6.getDigestSize();
    }

    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            this.eszJ2B0a.init(new VX4rr(new byte[this.aXYSYCVY]));
        } else {
            this.eszJ2B0a.init(new VX4rr(bArr));
        }
        this.eszJ2B0a.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.aXYSYCVY];
        this.eszJ2B0a.doFinal(bArr3, 0);
        return bArr3;
    }

    public final void eszJ2B0a() {
        int i10 = this.ivfTYNl;
        int i11 = this.aXYSYCVY;
        int i12 = (i10 / i11) + 1;
        if (i12 >= 256) {
            throw new org.bouncycastle.crypto.AXWzg4r("HKDF cannot generate more than 255 blocks of HashLen size");
        }
        if (i10 != 0) {
            this.eszJ2B0a.update(this.zDWsfFRp, 0, i11);
        }
        Jr.W7Cnq5 w7Cnq5 = this.eszJ2B0a;
        byte[] bArr = this.eLbhX59K;
        w7Cnq5.update(bArr, 0, bArr.length);
        this.eszJ2B0a.update((byte) i12);
        this.eszJ2B0a.doFinal(this.zDWsfFRp, 0);
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public int generateBytes(byte[] bArr, int i10, int i11) {
        int i12 = this.ivfTYNl;
        int i13 = i12 + i11;
        int i14 = this.aXYSYCVY;
        if (i13 > i14 * 255) {
            throw new org.bouncycastle.crypto.AXWzg4r("HKDF may only be used for 255 * HashLen bytes of output");
        }
        if (i12 % i14 == 0) {
            eszJ2B0a();
        }
        int i15 = this.ivfTYNl;
        int i16 = this.aXYSYCVY;
        int i17 = i15 % i16;
        int iMin = Math.min(i16 - (i15 % i16), i11);
        System.arraycopy(this.zDWsfFRp, i17, bArr, i10, iMin);
        this.ivfTYNl += iMin;
        int i18 = i11 - iMin;
        while (true) {
            i10 += iMin;
            if (i18 <= 0) {
                return i11;
            }
            eszJ2B0a();
            iMin = Math.min(this.aXYSYCVY, i18);
            System.arraycopy(this.zDWsfFRp, 0, bArr, i10, iMin);
            this.ivfTYNl += iMin;
            i18 -= iMin;
        }
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public void init(org.bouncycastle.crypto.H8UuVVi h8UuVVi) {
        Jr.W7Cnq5 w7Cnq5;
        VX4rr vX4rr;
        if (!(h8UuVVi instanceof ECK8f)) {
            throw new IllegalArgumentException("HKDF parameters required for HKDFBytesGenerator");
        }
        ECK8f eCK8f = (ECK8f) h8UuVVi;
        if (eCK8f.zDWsfFRp()) {
            w7Cnq5 = this.eszJ2B0a;
            vX4rr = new VX4rr(eCK8f.eszJ2B0a());
        } else {
            w7Cnq5 = this.eszJ2B0a;
            vX4rr = new VX4rr(aXYSYCVY(eCK8f.eLbhX59K(), eCK8f.eszJ2B0a()));
        }
        w7Cnq5.init(vX4rr);
        this.eLbhX59K = eCK8f.aXYSYCVY();
        this.ivfTYNl = 0;
        this.zDWsfFRp = new byte[this.aXYSYCVY];
    }
}
