package net.one97.paytm.phoenix.bridgeHandlers.smsSDK;

import An.N1vNRFSd;
import An.UpiSmsLaunchData;
import An.XbU7b;
import Fi.RFQ3AA8;
import com.google.gson.Gson;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.bridgeHandlers.smsSDK.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1824MY3jR implements N1vNRFSd {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ H5Event eszJ2B0a;

        public C1824MY3jR(H5Event h5Event, RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = h5Event;
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // An.N1vNRFSd
        public void eszJ2B0a(XbU7b result) throws JSONException {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof XbU7b.AAnYcst) {
                PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.eszJ2B0a, new JSONObject(((XbU7b.AAnYcst) result).eszJ2B0a().toString()), this.aXYSYCVY);
            } else {
                if (!(result instanceof XbU7b.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                PaytmPhoenixCommonUtil.Companion.eImdmIyv(PaytmPhoenixCommonUtil.eszJ2B0a, this.eszJ2B0a, Integer.valueOf(Fi.AAnYcst.UNKNOWN_ERROR.ordinal()), ((XbU7b.MY3jR) result).eszJ2B0a(), this.aXYSYCVY, null, null, 48, null);
            }
        }
    }

    public final void eszJ2B0a(H5Event event, RFQ3AA8 mBridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mBridgeContext, "mBridgeContext");
        JSONObject params = event.getParams();
        String strOptString = params != null ? params.optString("funcName") : null;
        JSONObject params2 = event.getParams();
        String strOptString2 = params2 != null ? params2.optString("data") : null;
        try {
            if (!Intrinsics.areEqual(strOptString, SFMiYa.READ)) {
                PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(event, Fi.AAnYcst.INVALID_PARAM, "invalid function name", mBridgeContext);
                return;
            }
            UpiSmsLaunchData upiSmsLaunchData = (UpiSmsLaunchData) new Gson().fromJson(strOptString2, UpiSmsLaunchData.class);
            net.one97.paytm.smssdk.common.arch.task.upi.RFQ3AA8.MY3jR mY3jR = net.one97.paytm.smssdk.common.arch.task.upi.RFQ3AA8.qLLw0g;
            Intrinsics.checkNotNull(upiSmsLaunchData);
            mY3jR.eszJ2B0a(upiSmsLaunchData, new C1824MY3jR(event, mBridgeContext));
        } catch (Exception e10) {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(event, Fi.AAnYcst.UNKNOWN_ERROR, String.valueOf(e10.getMessage()), mBridgeContext);
        }
    }
}
