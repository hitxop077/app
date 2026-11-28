package net.one97.paytm.postpaymentsdk.mandate;

import android.app.Activity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&J0\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007H&¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/mandate/IMandatePostPaymentHost;", "", "fetchAccountBalance", "", "activity", "Landroid/app/Activity;", HicDZW.KEY_ACC_REF_ID, "", "viewModel", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "notifyLiteAutoPayResult", "isSuccess", "", "status", "data", AddMoneyConstants.THIRD_PARTY_ERROR, "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IMandatePostPaymentHost {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(IMandatePostPaymentHost iMandatePostPaymentHost, boolean z10, String str, String str2, String str3, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyLiteAutoPayResult");
            }
            if ((i10 & 4) != 0) {
                str2 = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            iMandatePostPaymentHost.notifyLiteAutoPayResult(z10, str, str2, str3);
        }
    }

    void fetchAccountBalance(Activity activity, String accRefId, PostPaymentEventSharedViewModel viewModel);

    void notifyLiteAutoPayResult(boolean isSuccess, String status, String data, String error);
}
