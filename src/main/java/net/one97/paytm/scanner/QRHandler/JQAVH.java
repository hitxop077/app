package net.one97.paytm.scanner.QRHandler;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public static final void eszJ2B0a(boolean z10, String qrString, boolean z11) {
        Intrinsics.checkNotNullParameter(qrString, "qrString");
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add("payment_QR");
            arrayList.add("paytm_QR");
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            mY3jR.dUI84("offline_payments_1", "scan_flow_detected", arrayList, 0L, mY3jR.eszJ2B0a(), "scanning_QR");
            return;
        }
        MY3jR mY3jR2 = MY3jR.eszJ2B0a;
        String strQLLw0g = p454op.MY3jR.qLLw0g(qrString, Boolean.valueOf(z11));
        Intrinsics.checkNotNullExpressionValue(strQLLw0g, "getPulseLabelForPaytmQR(...)");
        mY3jR2.osx7Pl0E("offline_payments_1", "scan_flow_detected", strQLLw0g, 0L, mY3jR2.eszJ2B0a(), "scanning_QR");
    }
}
