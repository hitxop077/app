package org.bouncycastle.jce.provider;

import Or.AL02fFI;
import org.bouncycastle.crypto.AXWzg4r;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.H8UuVVi;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class BrokenKDF2BytesGenerator implements XR9Xco {
    private LksRT6 digest;
    private byte[] iv;
    private byte[] shared;

    public BrokenKDF2BytesGenerator(LksRT6 lksRT6) {
        this.digest = lksRT6;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public int generateBytes(byte[] bArr, int i10, int i11) throws AXWzg4r, IllegalArgumentException {
        if (bArr.length - i11 < i10) {
            throw new AfGFIA("output buffer too small");
        }
        long j10 = ((long) i11) * 8;
        if (j10 > ((long) this.digest.getDigestSize()) * 17179869184L) {
            throw new IllegalArgumentException("Output length too large");
        }
        int digestSize = (int) (j10 / ((long) this.digest.getDigestSize()));
        int digestSize2 = this.digest.getDigestSize();
        byte[] bArr2 = new byte[digestSize2];
        for (int i12 = 1; i12 <= digestSize; i12++) {
            LksRT6 lksRT6 = this.digest;
            byte[] bArr3 = this.shared;
            lksRT6.update(bArr3, 0, bArr3.length);
            this.digest.update((byte) (i12 & 255));
            this.digest.update((byte) ((i12 >> 8) & 255));
            this.digest.update((byte) ((i12 >> 16) & 255));
            this.digest.update((byte) ((i12 >> 24) & 255));
            LksRT6 lksRT7 = this.digest;
            byte[] bArr4 = this.iv;
            lksRT7.update(bArr4, 0, bArr4.length);
            this.digest.doFinal(bArr2, 0);
            int i13 = i11 - i10;
            if (i13 > digestSize2) {
                System.arraycopy(bArr2, 0, bArr, i10, digestSize2);
                i10 += digestSize2;
            } else {
                System.arraycopy(bArr2, 0, bArr, i10, i13);
            }
        }
        this.digest.reset();
        return i11;
    }

    public LksRT6 getDigest() {
        return this.digest;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public void init(H8UuVVi h8UuVVi) {
        if (!(h8UuVVi instanceof AL02fFI)) {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
        AL02fFI aL02fFI = (AL02fFI) h8UuVVi;
        this.shared = aL02fFI.aXYSYCVY();
        this.iv = aL02fFI.eszJ2B0a();
    }
}
