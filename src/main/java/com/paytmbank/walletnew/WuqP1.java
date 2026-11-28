package com.paytmbank.walletnew;

import android.content.Context;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBNetworkVolley;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class WuqP1 implements LY3N1znH {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static WuqP1 eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public AAnYcst(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof PxxW8Q1) {
                this.njNibPNp.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized WuqP1 eszJ2B0a(Context context) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (WuqP1.eLbhX59K == null) {
                    WuqP1.eLbhX59K = new WuqP1(context, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return WuqP1.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ WuqP1(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        PBNetworkVolley.getRequestQueue(this.eszJ2B0a).cancelAll(tag);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.LY3N1znH
    public void oyaOvpOs(String ifsc, String accNo, String amount, String tag, DuP75 callback) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(accNo, "accNo");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.eszJ2B0a == null) {
            return;
        }
        String stringfromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.P2b_STATUS_V2);
        if (URLUtil.isValidUrl(stringfromGTM)) {
            String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, stringfromGTM);
            HashMap map = new HashMap();
            String bankSSOToken = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getBankSSOToken();
            if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
                return;
            }
            map.put("ssotoken", strRjljd6i);
            map.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("txnType", "PAYER_TO_BANK_TRANSFER");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ifscCode", ifsc);
                jSONObject3.put("accountNumber", accNo);
                jSONObject3.put("txnAmount", amount);
                jSONObject2.put("additionalParams", jSONObject3);
                jSONObject.put("request", jSONObject2);
                jSONObject.put("ipAddress", p497q7.Lx1jI.r5PETn(this.eszJ2B0a));
                jSONObject.put("platformName", "PayTM");
                jSONObject.put("operationType", "P2B_TRANSFER");
                jSONObject.put("channel", "MP-ANDROID");
                Object objANB31q = p497q7.Lx1jI.aNB31q(this.eszJ2B0a);
                Intrinsics.checkNotNullExpressionValue(objANB31q, "getAppVersionName(...)");
                jSONObject.put("version", objANB31q);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                callback.onError(new PBNetworkCustomError());
                return;
            }
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new AAnYcst(callback)).setUrl(strAXYSYCVY).setModel(new PxxW8Q1()).setContext(this.eszJ2B0a.getApplicationContext()).setRequestHeaders(map).setRequestBody(jSONObject.toString()).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.setTag(tag);
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    public WuqP1(Context context) {
        this.eszJ2B0a = context;
    }
}
