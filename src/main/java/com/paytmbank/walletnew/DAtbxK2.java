package com.paytmbank.walletnew;

import android.content.Context;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsForExtCallResponse;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;
import java.lang.reflect.Method;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DAtbxK2 {
    public static final DAtbxK2 eszJ2B0a = new DAtbxK2();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ KDQvsU njNibPNp;

        public MY3jR(KDQvsU kDQvsU) {
            this.njNibPNp = kDQvsU;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(Foexg.eszJ2B0a(pBNetworkCustomError));
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof CJRUserDetailsResponse) {
                this.njNibPNp.onSuccess((CJRUserDetailsResponse) pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ KDQvsU njNibPNp;
        public final /* synthetic */ CJRUserDetailsForExtCallResponse vo5p9AUA;

        public RFQ3AA8(KDQvsU kDQvsU, CJRUserDetailsForExtCallResponse cJRUserDetailsForExtCallResponse) {
            this.njNibPNp = kDQvsU;
            this.vo5p9AUA = cJRUserDetailsForExtCallResponse;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkResponse networkResponse;
            KDQvsU kDQvsU = this.njNibPNp;
            Integer numValueOf = null;
            String message = networkCustomError != null ? networkCustomError.getMessage() : null;
            String url = networkCustomError != null ? networkCustomError.getUrl() : null;
            if (networkCustomError != null && (networkResponse = networkCustomError.networkResponse) != null) {
                numValueOf = Integer.valueOf(networkResponse.statusCode);
            }
            kDQvsU.onError(new WalletCommonErrorRes(message, numValueOf, url));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRUserDetailsForExtCallResponse) {
                this.njNibPNp.onSuccess(this.vo5p9AUA.mapToCJRUserDetailsResponse((CJRUserDetailsForExtCallResponse) iJRPaytmDataModel));
            }
        }
    }

    public final void aXYSYCVY(KDQvsU kDQvsU, HashMap map, String str, JSONObject jSONObject, String str2) {
        CJRUserDetailsForExtCallResponse cJRUserDetailsForExtCallResponse = new CJRUserDetailsForExtCallResponse();
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = XpQK7.eszJ2B0a.eLbhX59K().setPaytmCommonApiListener(new RFQ3AA8(kDQvsU, cJRUserDetailsForExtCallResponse)).setRequestHeaders(map).setUrl(str).setModel(cJRUserDetailsForExtCallResponse).setRequestBody(jSONObject.toString()).setScreenName(AddMoneyConstants.BANK_WALLET + DAtbxK2.class.getSimpleName()).build();
        cJRCommonNetworkCallBuild.setTag(str2);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    public void eszJ2B0a(KDQvsU callBack, String requestTag, boolean z10) {
        String name;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        Context applicationContext = companion.getAddMoneyListener().getApplicationContext();
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_KYC_USER_DETAILS_URL, AddMoneyGTMConstants.BANK_FETCHUSER_DETAIL_DEFAULT_URL);
        if (stringfromGTM != null) {
            try {
                if (URLUtil.isValidUrl(stringfromGTM)) {
                    String str = p497q7.Lx1jI.aXYSYCVY(applicationContext, stringfromGTM) + "&channel=paytmbank";
                    try {
                        HashMap map = new HashMap();
                        map.put("ssotoken", p497q7.VVpVRy.zDWsfFRp(applicationContext));
                        map.put("Content-Type", "application/json");
                        map.put("channel", "paytmbank");
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("isKycDetailRequired", true);
                        jSONObject2.put("isShowWalletOfflineRequired", true);
                        jSONObject.put("request", jSONObject2);
                        if (!p497q7.Lx1jI.eGN7m5(applicationContext)) {
                            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                            pBNetworkCustomError.setUrl(str);
                            callBack.onError(Foexg.eszJ2B0a(pBNetworkCustomError));
                            return;
                        } else {
                            if (z10) {
                                aXYSYCVY(callBack, map, str, jSONObject, requestTag);
                                return;
                            }
                            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new MY3jR(callBack)).setRequestHeaders(map).setUrl(str).setModel(new CJRUserDetailsResponse()).setRequestBody(jSONObject.toString()).setScreenName(AddMoneyConstants.BANK_WALLET + DAtbxK2.class.getSimpleName()).build();
                            pBCommonNetworkCallBuild.setTag(requestTag);
                            pBCommonNetworkCallBuild.performNetworkRequest();
                            return;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        stringfromGTM = str;
                        e.printStackTrace();
                        PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
                        pBNetworkCustomError2.setUrl(stringfromGTM);
                        callBack.onError(Foexg.eszJ2B0a(pBNetworkCustomError2));
                        return;
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
        new AAnYcst();
        Method enclosingMethod = AAnYcst.class.getEnclosingMethod();
        if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
            name = "";
        }
        HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(requestTag, name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOG_DATA", "WALLET_LANDING", "CONFIGURATION_ISSUE"), "Invalid URL of GTM key: am_kyc_user_details_url", stringfromGTM);
    }
}
