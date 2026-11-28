package p754yr;

import java.io.IOException;
import java.math.BigInteger;
import wt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class ZKBAd extends N1vNRFSd implements LNd998w {
    public BigInteger fdmP9GD;
    public XR9Xco gmzPK;
    public XR9Xco njNibPNp;
    public XR9Xco vo5p9AUA;
    public BigInteger vskcqLTQ;
    public BigInteger xINpNt2d;
    public XR9Xco zYD7SXW6;

    public ZKBAd(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = new XR9Xco(rfq3aa8);
        this.vo5p9AUA = new XR9Xco(rfq3aa8);
        this.gmzPK = new XR9Xco(rfq3aa8);
        this.zYD7SXW6 = new XR9Xco(rfq3aa8);
        this.xINpNt2d = this.njNibPNp.aXYSYCVY().remainder(this.vo5p9AUA.aXYSYCVY().subtract(BigInteger.valueOf(1L)));
        this.fdmP9GD = this.njNibPNp.aXYSYCVY().remainder(this.gmzPK.aXYSYCVY().subtract(BigInteger.valueOf(1L)));
        this.vskcqLTQ = AAnYcst.uTIfLNK0(this.vo5p9AUA.aXYSYCVY(), this.gmzPK.aXYSYCVY());
    }

    public BigInteger aXYSYCVY() {
        return this.vskcqLTQ;
    }

    public BigInteger dUI84() {
        return this.gmzPK.aXYSYCVY();
    }

    public BigInteger eLbhX59K() {
        return this.vo5p9AUA.aXYSYCVY().multiply(this.gmzPK.aXYSYCVY());
    }

    @Override // p754yr.N1vNRFSd
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.oZ7qYn(this.njNibPNp);
        xbU7b.oZ7qYn(this.vo5p9AUA);
        xbU7b.oZ7qYn(this.gmzPK);
        xbU7b.oZ7qYn(this.zYD7SXW6);
    }

    @Override // p754yr.N1vNRFSd, wt.N1vNRFSd
    public byte[] getEncoded() {
        try {
            return super.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    public BigInteger ivfTYNl() {
        return this.fdmP9GD;
    }

    public BigInteger oZ7qYn() {
        return this.njNibPNp.aXYSYCVY();
    }

    public BigInteger osx7Pl0E() {
        return this.vo5p9AUA.aXYSYCVY();
    }

    public BigInteger zDWsfFRp() {
        return this.xINpNt2d;
    }
}
