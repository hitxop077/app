package p171fi;

import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.passbook.MY3jR;
import net.one97.paytm.passbook.utility.CuakH3s9;
import p477pi.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void aXYSYCVY(String requestId, String str, JsonObject params, String customType, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_ledger", "api_call_started", CollectionsKt.arrayListOf(customType), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n            " + params + "\n        }\n        ");
        oZ7qYn("uth_ledger", requestId, String.valueOf(str), "UTH_DEBUG-api_call_started-\n" + strTrimIndent);
    }

    public final void dUI84(String requestId, String str, String customType, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_ledger", AddMoneyConstants.THIRD_PARTY_ERROR, CollectionsKt.arrayListOf(customType, "exception"), source, vertical);
        oZ7qYn("uth_ledger", requestId, String.valueOf(str), "UTH_DEBUG-error");
    }

    public final void eLbhX59K(String requestId, String str, String customType, Integer num, boolean z10, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_ledger", "api_call_success", CollectionsKt.arrayListOf(customType, String.valueOf(num), String.valueOf(z10)), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"noOfTxnInserted\": \"" + num + "\",\n          \"endOfPagination\": \"" + z10 + "\"\n        }\n        ");
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-api_call_success-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_ledger", requestId, strValueOf, sb2.toString());
    }

    public final void eszJ2B0a(String requestId, String str, String customType, Integer num, String str2, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_ledger", "api_call_failed", CollectionsKt.arrayListOf(customType, String.valueOf(num), str2), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"httpCode\": \"" + num + "\",\n          \"responseCode\": \"" + str2 + "\"\n        }\n        ");
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-api_call_failed-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_ledger", requestId, strValueOf, sb2.toString());
    }

    public final void oZ7qYn(String str, String str2, String str3, String str4) {
        MY3jR.C1718MY3jR.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY(), str, str2, str3, null, null, null, null, str4, 120, null);
    }

    public final void osx7Pl0E(String requestId, String str, String customType, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_cache_check", "cache_existence_check_started", CollectionsKt.arrayListOf(customType), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"identifier\": \"" + str + "\",\n          \"customType\": \"" + customType + "\",\n          \"source\": \"" + source + "\",\n          \"vertical\": \"" + vertical.value + "\"\n        }\n        ");
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-cache_existence_check_started-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_cache_check", requestId, strValueOf, sb2.toString());
    }

    public final void q1ORKN(String requestId, String reason, String str, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_lite_sync", "lite_sync_failed", CollectionsKt.arrayListOf(reason, str), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"errorType\": \"" + reason + "\",\n          \"errorCode\": " + str + "\n        }\n        ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-lite_sync_failed-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_lite_sync", requestId, "", sb2.toString());
    }

    public final void qLLw0g(String requestId, String str, String customType, int i10, long j10, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        String strValueOf = i10 == 1 ? String.valueOf(j10) : "";
        rjljd6i("uth_ledger", "response_emitted", CollectionsKt.arrayListOf(customType, String.valueOf(HicDZW.eszJ2B0a.eImdmIyv()), String.valueOf(i10), strValueOf), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"emitNo\": \"" + i10 + "\",\n          \"responseTime\": " + strValueOf + "\n        }\n        ");
        String strValueOf2 = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-response_emitted-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_ledger", requestId, strValueOf2, sb2.toString());
    }

    public final void rjljd6i(String str, String str2, ArrayList arrayList, String str3, CJRCommonNetworkCall.VerticalId verticalId) {
        CuakH3s9.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), str, str2, arrayList, null, str3, verticalId.value);
    }

    public final void uYRSwDm(String requestId, int i10, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_lite_sync", "lite_sync_success", CollectionsKt.arrayListOf(String.valueOf(i10)), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"noOfTxnInserted\": \"" + i10 + "\"\n        }\n        ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-lite_sync_success-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_lite_sync", requestId, "", sb2.toString());
    }

    public final void zDWsfFRp(String requestId, String str, String customType, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_cache_check", "cache_existence_check_error", CollectionsKt.arrayListOf(customType, "exception"), source, vertical);
        oZ7qYn("uth_cache_check", requestId, String.valueOf(str), "UTH_DEBUG-cache_existence_check_error");
    }

    public final void zPJpxWz(String requestId, String str, String customType, boolean z10, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i("uth_ledger", "request_started", CollectionsKt.arrayListOf(customType, String.valueOf(HicDZW.eszJ2B0a.eImdmIyv())), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"identifier\": \"" + str + "\",\n          \"customType\": " + customType + ",\n          \"enablePlaceholders\": \"" + z10 + "\",\n          \"source\": \"" + source + "\",\n          \"vertical\": \"" + vertical.value + "\"\n        }\n        ");
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-request_started-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_ledger", requestId, strValueOf, sb2.toString());
    }

    public final void ivfTYNl(String requestId, String str, boolean z10, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        rjljd6i(aOrlEQzSQza.DfoPpatPSTVpT, "cache_existence_check_result", CollectionsKt.arrayListOf(String.valueOf(z10)), source, vertical);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"result\": \"" + z10 + "\"\n        }\n        ");
        oZ7qYn(aOrlEQzSQza.DfoPpatPSTVpT, requestId, String.valueOf(str), "UTH_DEBUG-cache_existence_check_result-\n" + strTrimIndent);
    }

    public final void uTIfLNK0(String requestId, String source, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(verticalId, pdEt.hCt);
        rjljd6i("uth_lite_sync", "lite_sync_started", null, source, verticalId);
        String strTrimIndent = StringsKt.trimIndent("\n        {\n          \"source\": \"" + source + "\",\n          \"vertical\": \"" + verticalId.value + "\"\n        }\n        ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UTH_DEBUG-lite_sync_started-\n");
        sb2.append(strTrimIndent);
        oZ7qYn("uth_lite_sync", requestId, "", sb2.toString());
    }
}
