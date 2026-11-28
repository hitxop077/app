package net.one97.paytm.phoenix.bridgeHandlers;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.VaiTyLF;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public final Fi.RFQ3AA8 aXYSYCVY;
    public final H5Event eszJ2B0a;

    public RFQ3AA8(H5Event event, Fi.RFQ3AA8 mBridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mBridgeContext, "mBridgeContext");
        this.eszJ2B0a = event;
        this.aXYSYCVY = mBridgeContext;
    }

    public final void eszJ2B0a(Context context, MY3jR callBack) throws JSONException {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BridgeHandlerUtils bridgeHandlerUtils = BridgeHandlerUtils.eszJ2B0a;
        String strZDWsfFRp = bridgeHandlerUtils.zDWsfFRp(this.eszJ2B0a);
        String strAXYSYCVY = bridgeHandlerUtils.aXYSYCVY(this.eszJ2B0a);
        if (strAXYSYCVY != null && strAXYSYCVY.length() == 0) {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(this.eszJ2B0a, Fi.AAnYcst.INVALID_PARAM, "data must not be empty", this.aXYSYCVY);
            return;
        }
        if (Intrinsics.areEqual(strZDWsfFRp, "registerConsent")) {
            VaiTyLF.eszJ2B0a.osx7Pl0E(strAXYSYCVY, context, callBack);
        } else if (Intrinsics.areEqual(strZDWsfFRp, "analyzeData")) {
            VaiTyLF.eszJ2B0a.eszJ2B0a(strAXYSYCVY, context);
        } else {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(this.eszJ2B0a, Fi.AAnYcst.INVALID_PARAM, "invalid function name", this.aXYSYCVY);
        }
    }
}
