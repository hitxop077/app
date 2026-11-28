package androidx.compose.ui.node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RNKsLmd {
    public static final androidx.compose.ui.JQAVH.RFQ3AA8 aXYSYCVY(JQAVH jqavh) {
        int iEszJ2B0a = Db8eU7XV.eszJ2B0a(4);
        int iEszJ2B0a2 = Db8eU7XV.eszJ2B0a(2);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8Fxjjp3L = jqavh.wtGiK9b().fxjjp3L();
        if (rfq3aa8Fxjjp3L == null || (rfq3aa8Fxjjp3L.zY0gbzI() & iEszJ2B0a) == 0) {
            return null;
        }
        while (rfq3aa8Fxjjp3L != null && (rfq3aa8Fxjjp3L.lRish() & iEszJ2B0a2) == 0) {
            if ((rfq3aa8Fxjjp3L.lRish() & iEszJ2B0a) != 0) {
                return rfq3aa8Fxjjp3L;
            }
            rfq3aa8Fxjjp3L = rfq3aa8Fxjjp3L.fxjjp3L();
        }
        return null;
    }
}
