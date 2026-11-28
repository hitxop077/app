package androidx.compose.ui.node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class B7egvu {
    public static final androidx.compose.ui.JQAVH.RFQ3AA8 aXYSYCVY(JQAVH jqavh, int i10, int i11) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = jqavh.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null || (rfq3aa8Fxjjp3L.zY0gbzI() & i10) == 0) {
            return null;
        }
        while (rfq3aa8Fxjjp3L != null) {
            int iLRish = rfq3aa8Fxjjp3L.lRish();
            if ((iLRish & i11) != 0) {
                return null;
            }
            if ((iLRish & i10) != 0) {
                return rfq3aa8Fxjjp3L;
            }
            rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.fxjjp3L();
        }
        return null;
    }
}
