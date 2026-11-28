package p754yr;

import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class GMtmhHQ extends N1vNRFSd implements LNd998w {
    public XR9Xco njNibPNp;
    public XR9Xco vo5p9AUA;

    public GMtmhHQ(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = new XR9Xco(rfq3aa8);
        this.vo5p9AUA = new XR9Xco(rfq3aa8);
    }

    public BigInteger aXYSYCVY() {
        return this.njNibPNp.aXYSYCVY();
    }

    public BigInteger eLbhX59K() {
        return this.vo5p9AUA.aXYSYCVY();
    }

    @Override // p754yr.N1vNRFSd
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.oZ7qYn(this.njNibPNp);
        xbU7b.oZ7qYn(this.vo5p9AUA);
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
