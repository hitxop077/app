package p754yr;

import java.io.IOException;
import java.math.BigInteger;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SFMiYa extends N1vNRFSd implements LNd998w {
    public JmXmcSi njNibPNp;
    public BigInteger vo5p9AUA;

    public SFMiYa(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = JmXmcSi.sgXstV(RkdvoZ.sMxPLer(zDWsfFRp(rfq3aa8)));
        this.vo5p9AUA = new XR9Xco(rfq3aa8).aXYSYCVY();
    }

    public static byte[] zDWsfFRp(RFQ3AA8 rfq3aa8) throws IOException {
        int i10 = rfq3aa8.read();
        if (i10 < 0) {
            throw new IOException("unexpected end-of-stream");
        }
        if (i10 == 0 || i10 == 255) {
            throw new IOException("future extensions not yet implemented");
        }
        if (i10 > 127) {
            throw new IOException("unsupported OID");
        }
        byte[] bArr = new byte[i10 + 2];
        rfq3aa8.osx7Pl0E(bArr, 2, i10);
        bArr[0] = 6;
        bArr[1] = (byte) i10;
        return bArr;
    }

    public JmXmcSi aXYSYCVY() {
        return this.njNibPNp;
    }

    public BigInteger eLbhX59K() {
        return this.vo5p9AUA;
    }

    @Override // p754yr.N1vNRFSd
    public void eszJ2B0a(XbU7b xbU7b) {
        byte[] encoded = this.njNibPNp.getEncoded();
        xbU7b.write(encoded, 1, encoded.length - 1);
        xbU7b.oZ7qYn(new XR9Xco(this.vo5p9AUA));
    }

    @Override // p754yr.N1vNRFSd, wt.N1vNRFSd
    public byte[] getEncoded() {
        try {
            return super.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }
}
