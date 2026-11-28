package Cr;

import java.io.IOException;
import org.bouncycastle.crypto.AfGFIA;
import org.bouncycastle.crypto.H8UuVVi;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.XR9Xco;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.MCUSO;
import p211gr.W7Cnq5;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements XR9Xco {
    public JmXmcSi aXYSYCVY;
    public int eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public byte[] ivfTYNl;
    public byte[] zDWsfFRp;

    public RFQ3AA8(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public int generateBytes(byte[] bArr, int i10, int i11) {
        boolean z10;
        int i12 = i11;
        int i13 = i10;
        if (bArr.length - i12 < i13) {
            throw new AfGFIA("output buffer too small");
        }
        long j10 = i12;
        int digestSize = this.eszJ2B0a.getDigestSize();
        if (j10 > 8589934591L) {
            throw new IllegalArgumentException("Output length too large");
        }
        long j11 = digestSize;
        int i14 = (int) (((j10 + j11) - 1) / j11);
        byte[] bArr2 = new byte[this.eszJ2B0a.getDigestSize()];
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i16 < i14) {
            LksRT6 lksRT6 = this.eszJ2B0a;
            byte[] bArr3 = this.zDWsfFRp;
            lksRT6.update(bArr3, i15, bArr3.length);
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            W7Cnq5 w7Cnq6 = new W7Cnq5();
            w7Cnq6.eszJ2B0a(this.aXYSYCVY);
            w7Cnq6.eszJ2B0a(new BcXKTU(SFMiYa.rjljd6i(i17)));
            w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
            if (this.ivfTYNl != null) {
                z10 = true;
                w7Cnq5.eszJ2B0a(new MCUSO(true, i15, new BcXKTU(this.ivfTYNl)));
            } else {
                z10 = true;
            }
            w7Cnq5.eszJ2B0a(new MCUSO(z10, 2, new BcXKTU(SFMiYa.rjljd6i(this.eLbhX59K))));
            try {
                byte[] bArrELbhX59K = new FjjWA4N(w7Cnq5).eLbhX59K(ASN1Encoding.DER);
                this.eszJ2B0a.update(bArrELbhX59K, 0, bArrELbhX59K.length);
                this.eszJ2B0a.doFinal(bArr2, 0);
                if (i12 > digestSize) {
                    System.arraycopy(bArr2, 0, bArr, i13, digestSize);
                    i13 += digestSize;
                    i12 -= digestSize;
                } else {
                    System.arraycopy(bArr2, 0, bArr, i13, i12);
                }
                i17++;
                i16++;
                i15 = 0;
            } catch (IOException e10) {
                throw new IllegalArgumentException("unable to encode parameter info: " + e10.getMessage());
            }
        }
        this.eszJ2B0a.reset();
        return (int) j10;
    }

    @Override // org.bouncycastle.crypto.XR9Xco
    public void init(H8UuVVi h8UuVVi) {
        AAnYcst aAnYcst = (AAnYcst) h8UuVVi;
        this.aXYSYCVY = aAnYcst.eszJ2B0a();
        this.eLbhX59K = aAnYcst.eLbhX59K();
        this.zDWsfFRp = aAnYcst.zDWsfFRp();
        this.ivfTYNl = aAnYcst.aXYSYCVY();
    }
}
