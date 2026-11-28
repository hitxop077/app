package p257ib;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static final EY5bX eszJ2B0a = new EY5bX("CLOSED");

    public static final RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8) {
        while (true) {
            Object objDUI84 = rfq3aa8.dUI84();
            if (objDUI84 == eszJ2B0a) {
                return rfq3aa8;
            }
            RFQ3AA8 rfq3aa9 = (RFQ3AA8) objDUI84;
            if (rfq3aa9 != null) {
                rfq3aa8 = rfq3aa9;
            } else if (rfq3aa8.uTIfLNK0()) {
                return rfq3aa8;
            }
        }
    }

    public static final Object eLbhX59K(ItX6BnZf itX6BnZf, long j10, Function2 function2) {
        while (true) {
            if (itX6BnZf.gmzPK >= j10 && !itX6BnZf.qLLw0g()) {
                return GMtmhHQ.eszJ2B0a(itX6BnZf);
            }
            Object objDUI84 = itX6BnZf.dUI84();
            if (objDUI84 == eszJ2B0a) {
                return GMtmhHQ.eszJ2B0a(eszJ2B0a);
            }
            ItX6BnZf itX6BnZf2 = (ItX6BnZf) ((RFQ3AA8) objDUI84);
            if (itX6BnZf2 == null) {
                itX6BnZf2 = (ItX6BnZf) function2.invoke(Long.valueOf(itX6BnZf.gmzPK + 1), itX6BnZf);
                if (itX6BnZf.yxejkub(itX6BnZf2)) {
                    if (itX6BnZf.qLLw0g()) {
                        itX6BnZf.uYRSwDm();
                    }
                }
            }
            itX6BnZf = itX6BnZf2;
        }
    }
}
