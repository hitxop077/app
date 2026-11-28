package G8;

import android.app.Activity;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.payments.h5.bridge.BankTokenRefreshListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface ANdw3bYe {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(ANdw3bYe aNdw3bYe, Activity activity, PBCommonNetworkCall.VerticalId verticalId, String str, String str2, String str3, BankTokenRefreshListener bankTokenRefreshListener, boolean z10, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initiateBankPasscode");
            }
            aNdw3bYe.initiateBankPasscode(activity, verticalId, str, str2, str3, (i10 & 32) != 0 ? null : bankTokenRefreshListener, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? false : z11);
        }
    }

    void initiateBankPasscode(Activity activity, PBCommonNetworkCall.VerticalId verticalId, String str, String str2, String str3, BankTokenRefreshListener bankTokenRefreshListener, boolean z10, boolean z11);
}
