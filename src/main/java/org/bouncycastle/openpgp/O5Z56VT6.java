package org.bouncycastle.openpgp;

import java.io.EOFException;
import java.io.InputStream;
import kotlin.UByte;
import p754yr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 extends RFQ3AA8 {
    public p754yr.PGzD6265 ivfTYNl;

    public O5Z56VT6(p754yr.PGzD6265 pGzD6265, p754yr.JmXmcSi jmXmcSi) {
        super(jmXmcSi);
        this.ivfTYNl = pGzD6265;
    }

    public final boolean eLbhX59K(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 1; i11 != bArr.length - 2; i11++) {
            i10 += bArr[i11] & UByte.MAX_VALUE;
        }
        return bArr[bArr.length + (-2)] == ((byte) (i10 >> 8)) && bArr[bArr.length - 1] == ((byte) i10);
    }

    public long ivfTYNl() {
        return this.ivfTYNl.zDWsfFRp();
    }

    public InputStream zDWsfFRp(Es.Gyx10a gyx10a) throws XbU7b {
        byte[] bArrAXYSYCVY = gyx10a.aXYSYCVY(this.ivfTYNl.aXYSYCVY(), this.ivfTYNl.eLbhX59K());
        if (!eLbhX59K(bArrAXYSYCVY)) {
            throw new HicDZW("key checksum failed");
        }
        if (bArrAXYSYCVY[0] == 0) {
            return this.eszJ2B0a.eszJ2B0a();
        }
        try {
            boolean z10 = this.eszJ2B0a instanceof O0DWnU;
            int length = bArrAXYSYCVY.length - 3;
            byte[] bArr = new byte[length];
            System.arraycopy(bArrAXYSYCVY, 1, bArr, 0, length);
            Es.GU39Hcg gU39HcgEszJ2B0a = gyx10a.eszJ2B0a(z10, bArrAXYSYCVY[0] & UByte.MAX_VALUE, bArr);
            this.aXYSYCVY = new p754yr.RFQ3AA8(gU39HcgEszJ2B0a.eLbhX59K(this.eszJ2B0a.eszJ2B0a()));
            if (z10) {
                this.eLbhX59K = new RFQ3AA8.MY3jR(this.aXYSYCVY);
                this.zDWsfFRp = gU39HcgEszJ2B0a.aXYSYCVY();
                this.aXYSYCVY = new yt.RFQ3AA8(this.eLbhX59K, this.zDWsfFRp.eszJ2B0a());
            }
            int iEszJ2B0a = gU39HcgEszJ2B0a.eszJ2B0a();
            byte[] bArr2 = new byte[iEszJ2B0a];
            for (int i10 = 0; i10 != iEszJ2B0a; i10++) {
                int i11 = this.aXYSYCVY.read();
                if (i11 < 0) {
                    throw new EOFException("unexpected end of stream.");
                }
                bArr2[i10] = (byte) i11;
            }
            int i12 = this.aXYSYCVY.read();
            int i13 = this.aXYSYCVY.read();
            if (i12 < 0 || i13 < 0) {
                throw new EOFException("unexpected end of stream.");
            }
            return this.aXYSYCVY;
        } catch (XbU7b e10) {
            throw e10;
        } catch (Exception e11) {
            throw new XbU7b("Exception starting decryption", e11);
        }
    }
}
