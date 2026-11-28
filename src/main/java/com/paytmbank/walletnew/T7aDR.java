package com.paytmbank.walletnew;

import android.content.Context;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager;
import com.paytmbank.walletnew.utilitycommon.HawkEyeErrorCode;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class T7aDR {
    public static final T7aDR eszJ2B0a = new T7aDR();
    public static final String aXYSYCVY = CJRFetchUserDetailsManager.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public MY3jR(Function2 function2, Ref.ObjectRef objectRef, Context context) {
            this.njNibPNp = function2;
            this.vo5p9AUA = objectRef;
            this.gmzPK = context;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel ijrPaytmDataModel, PBNetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.njNibPNp.invoke(null, networkCustomError);
            T7aDR.eszJ2B0a.aXYSYCVY(networkCustomError, this.gmzPK);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            if (ijrPaytmDataModel instanceof ZKlYMVf) {
                this.njNibPNp.invoke((ZKlYMVf) ijrPaytmDataModel, null);
                return;
            }
            if (ijrPaytmDataModel instanceof NTSBUX) {
                this.njNibPNp.invoke((NTSBUX) ijrPaytmDataModel, null);
                return;
            }
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
            pBNetworkCustomError.setUrl((String) this.vo5p9AUA.element);
            this.njNibPNp.invoke(null, pBNetworkCustomError);
            T7aDR.eszJ2B0a.aXYSYCVY(pBNetworkCustomError, this.gmzPK);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, java.lang.String] */
    public static final void eszJ2B0a(Context context, com.paytmbank.walletnew.utilitycommon.W7Cnq5 urlType, String str, PBNetworkDataModel model, JSONObject jSONObject, Function2 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? B9 = urlType.b();
        objectRef.element = B9;
        if (B9 != 0) {
            try {
                if (URLUtil.isValidUrl(B9)) {
                    objectRef.element = p497q7.Lx1jI.aXYSYCVY(context, (String) objectRef.element);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("request", jSONObject);
                    HashMap map = new HashMap();
                    map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(context));
                    map.put("Accept-Encoding", "gzip");
                    if (!p497q7.Lx1jI.eGN7m5(context)) {
                        PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                        pBNetworkCustomError.setUrl((String) objectRef.element);
                        callback.invoke(null, pBNetworkCustomError);
                        eszJ2B0a.aXYSYCVY(pBNetworkCustomError, context);
                        return;
                    }
                    PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new MY3jR(callback, objectRef, context)).setRequestHeaders(map).setUrl((String) objectRef.element).setModel(model instanceof ZKlYMVf ? new ZKlYMVf() : new NTSBUX()).setRequestBody(jSONObject2.toString()).setVolleyCacheKey(model instanceof ZKlYMVf ? AddMoneyConstants.AMCASHWALLET_KEY : AddMoneyConstants.CJRCASHWALLET_KEY).setScreenName(AddMoneyConstants.BANK_WALLET + eszJ2B0a.getClass().getSimpleName()).build();
                    Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                    pBCommonNetworkCallBuild.setTag(str);
                    pBCommonNetworkCallBuild.performNetworkRequest();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
                pBNetworkCustomError2.setUrl((String) objectRef.element);
                callback.invoke(null, pBNetworkCustomError2);
                eszJ2B0a.aXYSYCVY(pBNetworkCustomError2, context);
            }
        }
    }

    public final void aXYSYCVY(PBNetworkCustomError pBNetworkCustomError, Context context) {
        String name;
        PBNetworkResponse pBNetworkResponse;
        HashMap map = new HashMap();
        map.put(HawkEyeUtils.FILE_NAME, aXYSYCVY);
        new AAnYcst();
        Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
        if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
            name = "";
        }
        map.put(HawkEyeUtils.FUNCTION_NAME, name);
        map.put("origin", SDKConstants.API_ERROR);
        map.put("flowType", "WALLET_LANDING");
        map.put("errorCode", HawkEyeErrorCode.API_ERROR.getErrorCode());
        map.put("statusCode", String.valueOf((pBNetworkCustomError == null || (pBNetworkResponse = pBNetworkCustomError.networkResponse) == null) ? null : Integer.valueOf(pBNetworkResponse.statusCode)));
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.WALLET_BALANCE, (HashMap<String, String>) map, pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null, pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null);
    }
}
