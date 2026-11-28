package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.paytmbank.walletnew.n8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class C2546n8 extends androidx.lifecycle.Q5YIo {
    public MwFCYRl gmzPK;
    public androidx.lifecycle.AfGFIA njNibPNp = new androidx.lifecycle.AfGFIA();
    public ArrayList vo5p9AUA = new ArrayList();

    /* JADX INFO: renamed from: com.paytmbank.walletnew.n8$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SKLHgO6 {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;

        public MY3jR(Ref.ObjectRef objectRef) {
            this.njNibPNp = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (pBNetworkCustomError == null) {
                pBNetworkCustomError = new PBNetworkCustomError();
            }
            ((androidx.lifecycle.AfGFIA) this.njNibPNp.element).postValue(pBNetworkCustomError);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void pRC4y(String str, Ref.ObjectRef objectRef, PBNetworkDataModel pBNetworkDataModel) {
        Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.spendanalytics.model.SpendAnalyticsResponse");
        SpendAnalyticsResponse spendAnalyticsResponse = (SpendAnalyticsResponse) pBNetworkDataModel;
        spendAnalyticsResponse.a(str);
        ((androidx.lifecycle.AfGFIA) objectRef.element).postValue(spendAnalyticsResponse);
    }

    public final void a() {
        int size = this.vo5p9AUA.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((MwFCYRl) this.vo5p9AUA.get(i10)).aXYSYCVY();
        }
        this.vo5p9AUA.clear();
    }

    public final String hdY4U1I(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String lowerCase = "From".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        C1os3 c1os3 = C1os3.eszJ2B0a;
        jSONObject2.put(lowerCase, c1os3.osx7Pl0E(str2));
        jSONObject2.put("to", c1os3.ivfTYNl(str2));
        jSONObject2.put("metrics", new JSONArray((Collection) CollectionsKt.arrayListOf("SUM")));
        if (str.contentEquals("spends_by_category_request")) {
            jSONObject2.put("dimensions", new JSONArray((Collection) CollectionsKt.arrayListOf("CATEGORY", "PAYEE")));
            jSONObject2.put("visualization", "GROUPED_DISTRIBUTION");
        } else if (str.contentEquals("fav_stores_request")) {
            jSONObject2.put("dimensions", new JSONArray((Collection) CollectionsKt.arrayListOf("PAYEE")));
            jSONObject2.put("visualization", "DISTRIBUTION");
            jSONObject2.put("filters", new JSONArray((Collection) CollectionsKt.arrayListOf("PAID")));
        } else if (str.contentEquals("money_received_request")) {
            jSONObject2.put("dimensions", new JSONArray((Collection) CollectionsKt.arrayListOf("TXN_TYPE")));
            jSONObject2.put("filters", new JSONArray((Collection) CollectionsKt.arrayListOf(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_RECEIVED_UPPER)));
            jSONObject2.put("visualization", "DISTRIBUTION");
        }
        jSONObject.put("request", jSONObject2);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void mdZSo(MwFCYRl mwFCYRl) {
        Intrinsics.checkNotNullParameter(mwFCYRl, "<set-?>");
        this.gmzPK = mwFCYRl;
    }

    public final androidx.lifecycle.AfGFIA n40GqHTQ() {
        return this.njNibPNp;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, androidx.lifecycle.AfGFIA] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, androidx.lifecycle.AfGFIA, java.lang.Object] */
    public final Pair q621agW(Context context, String requestType, final String selectedMonth) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(selectedMonth, "selectedMonth");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new androidx.lifecycle.AfGFIA();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? afGFIA = new androidx.lifecycle.AfGFIA();
        objectRef2.element = afGFIA;
        Pair pair = new Pair(objectRef.element, afGFIA);
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("getSpendAnalyticsURL", AddMoneyGTMConstants.BANK_FETCH_USER_TRANSACTION_URL);
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            strRjljd6i = "";
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        mdZSo(new MwFCYRl(stringFromGTM, new HQRREN() { // from class: com.paytmbank.walletnew.ZtSh1
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                C2546n8.pRC4y(selectedMonth, objectRef, (PBNetworkDataModel) obj);
            }
        }, new MY3jR(objectRef2), new SpendAnalyticsResponse(null, null, null, null, null, null, null, 127, null), SSyfW.eszJ2B0a.aXYSYCVY(), map, hdY4U1I(requestType, selectedMonth), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, C2546n8.class.getSimpleName()));
        wsnPLH(ueK9oLv(), context, C1os3.eszJ2B0a.dUI84(selectedMonth));
        this.vo5p9AUA.add(ueK9oLv());
        return pair;
    }

    public final MwFCYRl ueK9oLv() {
        MwFCYRl mwFCYRl = this.gmzPK;
        if (mwFCYRl != null) {
            return mwFCYRl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("request");
        return null;
    }

    public final void wsnPLH(GMtmhHQ gMtmhHQ, Context context, boolean z10) {
        ROakya rOakya = new ROakya(context, 0L, 0, 0, false, false, 14, null);
        if (gMtmhHQ != null) {
            HTkVBZ3.eszJ2B0a(context).eLbhX59K(gMtmhHQ, rOakya);
        }
    }
}
