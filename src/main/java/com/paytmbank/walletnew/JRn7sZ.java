package com.paytmbank.walletnew;

import android.content.Context;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBNetworkVolley;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JRn7sZ implements ITZxuzlB {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static JRn7sZ eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(DuP75 duP75, String str) {
            this.njNibPNp = duP75;
            this.vo5p9AUA = str;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
            pBNetworkCustomError2.setUrl(this.vo5p9AUA);
            this.njNibPNp.onError(pBNetworkCustomError2);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized JRn7sZ eszJ2B0a(Context context) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (JRn7sZ.eLbhX59K == null) {
                    JRn7sZ.eLbhX59K = new JRn7sZ(context, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return JRn7sZ.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ JRn7sZ(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        PBNetworkVolley.getRequestQueue(this.eszJ2B0a).cancelAll(tag);
        eLbhX59K = null;
    }

    public void nyeBEo(DuP75 callback, String requestTag) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM("check_user_balance_service");
        if (stringfromGTM != null) {
            try {
                if (!URLUtil.isValidUrl(stringfromGTM)) {
                    return;
                }
                String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, stringfromGTM);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("request", new JSONObject().put("isDetailInfo", "YES"));
                    HashMap map = new HashMap();
                    String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
                    if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                        map.put("ssotoken", strRjljd6i);
                        map.put("Accept-Encoding", "gzip");
                        new HashMap().put(B30G8P1C.eszJ2B0a.eszJ2B0a(), this.eszJ2B0a.getClass().getSimpleName());
                        if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                            pBNetworkCustomError.setUrl(strAXYSYCVY);
                            callback.onError(pBNetworkCustomError);
                            return;
                        }
                        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new AAnYcst(callback, stringfromGTM)).setContext(this.eszJ2B0a).setScreenName(AddMoneyConstants.BANK_WALLET + JRn7sZ.class.getSimpleName()).setUrl(strAXYSYCVY).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setModel(new NTSBUX()).setVolleyCacheKey(AddMoneyConstants.CJRCASHWALLET_KEY).build();
                        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                        pBCommonNetworkCallBuild.setTag(requestTag);
                        pBCommonNetworkCallBuild.performNetworkRequest();
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e = e10;
                    stringfromGTM = strAXYSYCVY;
                }
            } catch (Exception e11) {
                e = e11;
            }
            e.printStackTrace();
            PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
            pBNetworkCustomError2.setUrl(stringfromGTM);
            callback.onError(pBNetworkCustomError2);
        }
    }

    public JRn7sZ(Context context) {
        this.eszJ2B0a = context;
    }
}
