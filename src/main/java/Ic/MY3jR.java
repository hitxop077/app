package Ic;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final Boolean aXYSYCVY(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt.equals(value, "true", true)) {
            return Boolean.TRUE;
        }
        if (StringsKt.equals(value, SDKConstants.FALSE, true)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final C6.AAnYcst eszJ2B0a(Context context, PaytmDebugDeeplinkHandler.DebuggingRequest debugRequest, CJRCommonNetworkCall.VerticalId verticalID) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(debugRequest, "debugRequest");
        Intrinsics.checkNotNullParameter(verticalID, "verticalID");
        String preferenceName = debugRequest.getPreferenceName();
        if (preferenceName == null || preferenceName.length() == 0) {
            return C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, verticalID);
        }
        U080F u080fEszJ2B0a = U080F.Companion.eszJ2B0a(debugRequest.getPreferenceName());
        if (u080fEszJ2B0a != null) {
            return C6.AAnYcst.aXYSYCVY.dUI84(context, verticalID, u080fEszJ2B0a);
        }
        debugRequest.getPreferenceName();
        return null;
    }
}
