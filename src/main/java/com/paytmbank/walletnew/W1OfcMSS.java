package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W1OfcMSS extends AIlej6f {
    public static final W1OfcMSS aXYSYCVY = new W1OfcMSS();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SKLHgO6 {
        public final /* synthetic */ androidx.lifecycle.AfGFIA njNibPNp;

        public MY3jR(androidx.lifecycle.AfGFIA afGFIA) {
            this.njNibPNp = afGFIA;
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (pBNetworkDataModel instanceof LastFinancialYearStatementDownloadResponse) {
                androidx.lifecycle.AfGFIA afGFIA = this.njNibPNp;
                ZKBAd.MY3jR mY3jR = ZKBAd.zDWsfFRp;
                Intrinsics.checkNotNull(pBNetworkCustomError);
                afGFIA.postValue(mY3jR.eszJ2B0a(i10, pBNetworkDataModel, pBNetworkCustomError));
            }
        }
    }

    public static final void osx7Pl0E(androidx.lifecycle.AfGFIA afGFIA, PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel instanceof LastFinancialYearStatementDownloadResponse) {
            afGFIA.postValue(ZKBAd.zDWsfFRp.aXYSYCVY(pBNetworkDataModel));
        }
    }

    public final androidx.lifecycle.ZKBAd ivfTYNl(String from, String to2, String yearlyName, String str, String emailId, String str2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        Intrinsics.checkNotNullParameter(yearlyName, "yearlyName");
        Intrinsics.checkNotNullParameter(emailId, "emailId");
        final androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA();
        String strOsx7Pl0E = NaInibRC.rjljd6i().osx7Pl0E();
        HashMap map = new HashMap();
        if (str2 != null) {
            map.put("ssotoken", str2);
        }
        map.put("Content-Type", "application/json");
        map.put("client", CJRConstants.APP);
        map.put("Accept-Encoding", "gzip,deflate");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("from", from);
            jSONObject2.put("to", to2);
            jSONObject2.put("yearlyName", yearlyName);
            if (str != null) {
                jSONObject2.put("custId", str);
            }
            jSONObject2.put("emailId", emailId);
            jSONObject.put("request", jSONObject2);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", p497q7.SFMiYa.RTB_FILTERED_USER_TXN_HISTORY);
        } catch (JSONException unused) {
        }
        HQRREN hqrren = new HQRREN() { // from class: com.paytmbank.walletnew.M23kyA
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                W1OfcMSS.osx7Pl0E(afGFIA, (PBNetworkDataModel) obj);
            }
        };
        MY3jR mY3jR = new MY3jR(afGFIA);
        Intrinsics.checkNotNull(strOsx7Pl0E);
        eLbhX59K(strOsx7Pl0E, new LastFinancialYearStatementDownloadResponse(null, null, null, null, null, null, null, null, null, null, 1023, null), null, map, jSONObject.toString(), hqrren, mY3jR);
        return afGFIA;
    }
}
