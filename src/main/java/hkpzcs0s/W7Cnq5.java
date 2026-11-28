package hkpzcs0s;

import android.graphics.Color;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements UvR31Td {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    @Override // hkpzcs0s.UvR31Td
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Integer eszJ2B0a(vl88n6.RFQ3AA8 rfq3aa8, float f10) {
        boolean z10 = rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.BEGIN_ARRAY;
        if (z10) {
            rfq3aa8.ivfTYNl();
        }
        double dQLLw0g = rfq3aa8.qLLw0g();
        double dQLLw0g2 = rfq3aa8.qLLw0g();
        double dQLLw0g3 = rfq3aa8.qLLw0g();
        double dQLLw0g4 = rfq3aa8.rJCQt16() == vl88n6.RFQ3AA8.AAnYcst.NUMBER ? rfq3aa8.qLLw0g() : 1.0d;
        if (z10) {
            rfq3aa8.dUI84();
        }
        if (dQLLw0g <= 1.0d && dQLLw0g2 <= 1.0d && dQLLw0g3 <= 1.0d) {
            dQLLw0g *= 255.0d;
            dQLLw0g2 *= 255.0d;
            dQLLw0g3 *= 255.0d;
            if (dQLLw0g4 <= 1.0d) {
                dQLLw0g4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dQLLw0g4, (int) dQLLw0g, (int) dQLLw0g2, (int) dQLLw0g3));
    }
}
