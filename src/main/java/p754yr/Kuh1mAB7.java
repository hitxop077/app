package p754yr;

import wt.AXWzg4r;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class Kuh1mAB7 extends HicDZW {
    public byte[] njNibPNp;

    public Kuh1mAB7(RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8.ivfTYNl();
    }

    public String aXYSYCVY() {
        return AXWzg4r.eLbhX59K(this.njNibPNp);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Kuh1mAB7) {
            return MY3jR.eLbhX59K(this.njNibPNp, ((Kuh1mAB7) obj).njNibPNp);
        }
        return false;
    }

    @Override // p754yr.HicDZW
    public void eszJ2B0a(XbU7b xbU7b) {
        xbU7b.rjljd6i(13, this.njNibPNp, true);
    }

    public int hashCode() {
        return MY3jR.z3luKc(this.njNibPNp);
    }
}
