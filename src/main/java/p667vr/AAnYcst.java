package p667vr;

import p637ur.N1vNRFSd;
import p637ur.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends RFQ3AA8 {
    public static final N1vNRFSd yiLiUsMh = new AAnYcst();

    @Override // p667vr.MY3jR, p637ur.N1vNRFSd
    public boolean aXYSYCVY(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (rfq3aa8.size() != rfq3aa9.size()) {
            return false;
        }
        p637ur.AAnYcst[] aAnYcstArrQLLw0g = rfq3aa8.qLLw0g();
        p637ur.AAnYcst[] aAnYcstArrQLLw0g2 = rfq3aa9.qLLw0g();
        for (int i10 = 0; i10 != aAnYcstArrQLLw0g.length; i10++) {
            if (!qLLw0g(aAnYcstArrQLLw0g[i10], aAnYcstArrQLLw0g2[i10])) {
                return false;
            }
        }
        return true;
    }
}
