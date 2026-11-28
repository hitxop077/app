package p754yr;

import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends N1vNRFSd implements LNd998w {
    public XR9Xco njNibPNp;

    public Lx1jI(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = new XR9Xco(rfq3aa8);
    }

    public BigInteger aXYSYCVY() {
        return this.njNibPNp.aXYSYCVY();
    }

    @Override // p754yr.N1vNRFSd
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.oZ7qYn(this.njNibPNp);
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
