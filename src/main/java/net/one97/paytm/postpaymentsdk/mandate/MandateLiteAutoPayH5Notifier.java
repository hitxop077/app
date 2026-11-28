package net.one97.paytm.postpaymentsdk.mandate;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¨\u0006\n"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/mandate/MandateLiteAutoPayH5Notifier;", "", "notifyResult", "", "isSuccess", "", "status", "", "data", AddMoneyConstants.THIRD_PARTY_ERROR, "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MandateLiteAutoPayH5Notifier {
    void notifyResult(boolean isSuccess, String status, String data, String error);
}
