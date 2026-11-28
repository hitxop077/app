package p754yr;

import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco extends N1vNRFSd {
    public BigInteger njNibPNp;

    public XR9Xco(BigInteger bigInteger) {
        this.njNibPNp = null;
        if (bigInteger == null || bigInteger.signum() < 0) {
            throw new IllegalArgumentException("value must not be null, or negative");
        }
        this.njNibPNp = bigInteger;
    }

    public BigInteger aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // p754yr.N1vNRFSd
    public void eszJ2B0a(XbU7b xbU7b) throws IOException {
        int iBitLength = this.njNibPNp.bitLength();
        xbU7b.write(iBitLength >> 8);
        xbU7b.write(iBitLength);
        byte[] byteArray = this.njNibPNp.toByteArray();
        if (byteArray[0] == 0) {
            xbU7b.write(byteArray, 1, byteArray.length - 1);
        } else {
            xbU7b.write(byteArray, 0, byteArray.length);
        }
    }

    public XR9Xco(RFQ3AA8 rfq3aa8) throws EOFException {
        this.njNibPNp = null;
        byte[] bArr = new byte[(((rfq3aa8.read() << 8) | rfq3aa8.read()) + 7) / 8];
        rfq3aa8.readFully(bArr);
        this.njNibPNp = new BigInteger(1, bArr);
    }
}
