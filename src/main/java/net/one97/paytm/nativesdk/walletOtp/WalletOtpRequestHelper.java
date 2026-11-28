package net.one97.paytm.nativesdk.walletOtp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/WalletOtpRequestHelper;", "", "<init>", "()V", "createSenOtpRequest", "", "mobileNo", "validateOtpRequest", "otp", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletOtpRequestHelper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static WalletOtpRequestHelper INSTANCE = null;
    private static final String TAG = "WalletOtpRequestHelper";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/WalletOtpRequestHelper$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "INSTANCE", "Lnet/one97/paytm/nativesdk/walletOtp/WalletOtpRequestHelper;", "getInstance", "destroy", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void destroy() {
            WalletOtpRequestHelper.INSTANCE = null;
        }

        public final WalletOtpRequestHelper getInstance() {
            if (WalletOtpRequestHelper.INSTANCE == null) {
                WalletOtpRequestHelper.INSTANCE = new WalletOtpRequestHelper();
            }
            WalletOtpRequestHelper walletOtpRequestHelper = WalletOtpRequestHelper.INSTANCE;
            Intrinsics.checkNotNull(walletOtpRequestHelper);
            return walletOtpRequestHelper;
        }

        private Companion() {
        }
    }

    public final String createSenOtpRequest(String mobileNo) {
        if (mobileNo == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("Content-Type", "application/json");
            if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.ACCESS);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getAccessToken());
            } else {
                jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            }
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject3.put(SDKConstants.MOBILE_NUMBER, mobileNo);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }

    public final String validateOtpRequest(String otp) {
        if (otp == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("Content-Type", "application/json");
            jSONObject2.put(SDKConstants.VERSION, "v1");
            jSONObject2.put(SDKConstants.REQUEST_TIMESTAMP, System.currentTimeMillis());
            jSONObject2.put("channelId", "WAP");
            if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.ACCESS);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getAccessToken());
            } else {
                jSONObject2.put("txnToken", MerchantBL.getMerchantInstance().getToken());
            }
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject3.put(SDKConstants.OTP, otp);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return jSONObject.toString();
    }
}
