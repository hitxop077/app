package hkpzcs0s;

import android.graphics.PointF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PGzD6265 implements UvR31Td {
    public static final PGzD6265 eszJ2B0a = new PGzD6265();

    @Override // hkpzcs0s.UvR31Td
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public PointF eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        vl88n6.RFQ3AA8.AAnYcst aAnYcstRJCQt16 = rfq3aa8.rJCQt16();
        if (aAnYcstRJCQt16 == vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY) {
            return O5Z56VT6.ivfTYNl(rfq3aa8, f10);
        }
        if (aAnYcstRJCQt16 == vl88n6.RFQ3AA8.AAnYcst.BEGIN_OBJECT) {
            return O5Z56VT6.ivfTYNl(rfq3aa8, f10);
        }
        if (aAnYcstRJCQt16 == vl88n6.RFQ3AA8.AAnYcst.NUMBER) {
            PointF pointF = new PointF(((float) rfq3aa8.qLLw0g()) * f10, ((float) rfq3aa8.qLLw0g()) * f10);
            while (rfq3aa8.rjljd6i()) {
                rfq3aa8.n84TFkA9();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + aAnYcstRJCQt16);
    }
}
