package p657vh;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.AAnYcst;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(String txnId, boolean z10) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        eLbhX59K("DB_UPDATE_SUCCESS", txnId, String.valueOf(z10), "");
    }

    public final void dUI84(String txnId, boolean z10, String str) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        eLbhX59K("SHOULD_UPDATE_DB", txnId, String.valueOf(z10), String.valueOf(str));
    }

    public final void eLbhX59K(String str, String str2, String str3, String str4) {
        net.one97.paytm.passbook.MY3jR.C1718MY3jR.eszJ2B0a(AAnYcst.aXYSYCVY(), "UTH_PPS_CHECK_STATUS", str, str2, str3, null, null, null, str4, 112, null);
    }

    public final void eszJ2B0a(String txnId, String responseCode, String json) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        Intrinsics.checkNotNullParameter(json, "json");
        eLbhX59K("CHECK_STATUS_EVENT_RECEIVED", txnId, responseCode, json);
        osx7Pl0E("CHECK_STATUS_EVENT_RECEIVED", CollectionsKt.arrayListOf(txnId, responseCode));
    }

    public final void ivfTYNl(int i10) {
        eLbhX59K("PENDING_TXN_COUNT", String.valueOf(i10), "", "");
    }

    public final void oZ7qYn(String txnId) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        eLbhX59K("UI_UPDATE_EVENT_RECEIVED", txnId, "", "");
    }

    public final void osx7Pl0E(String str, ArrayList arrayList) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(AAnYcst.aXYSYCVY().getApplicationContext(), "UTH_PPS_CHECK_STATUS", str, arrayList, null, "PassbookLanding", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void rjljd6i(String txnId) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        eLbhX59K("UI_UPDATED", txnId, "", "");
    }

    public final void zDWsfFRp(String sourceTxnId) {
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        eLbhX59K("MT_METHOD_CALLED", sourceTxnId, "", "");
        osx7Pl0E("MT_METHOD_CALLED", CollectionsKt.arrayListOf(sourceTxnId));
    }
}
