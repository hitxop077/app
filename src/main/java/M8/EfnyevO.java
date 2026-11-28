package M8;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.helper.BankPPSIPPSListener;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.helper.BankPpsAppCommunicator;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class EfnyevO {
    public static void eszJ2B0a(Context context, String customMessage) {
        BankPPSIPPSListener ppsListener;
        Intrinsics.checkNotNullParameter(BankMTPpsConstants.BANK_PPS_HAWK_PPS_SCREEN, "screenName");
        Intrinsics.checkNotNullParameter(BankMTPpsConstants.BANK_PPS_HAWK_PPS_FLOW_FRAGMENT, "flow");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        if (!BankPPSMtPPSGTMHelper.INSTANCE.shouldSendHawkEyeEvent() || context == null || BankPpsAppCommunicator.INSTANCE == null || (ppsListener = BankPpsAppCommunicator.getPpsListener()) == null) {
            return;
        }
        ppsListener.sendHawkeyeCustomMessage(context, BankMTPpsConstants.BANK_PPS_HAWK_PPS_FLOW_FRAGMENT, BankMTPpsConstants.BANK_PPS_HAWK_PPS_SCREEN, customMessage, "", "", PBCommonNetworkCall.VerticalId.PB_POST_PAYMENT, null);
    }
}
