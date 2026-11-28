package net.one97.paytm.nativesdk.orflow.promo.interfaces;

import android.content.Intent;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiOnboardingResultListener;", "", "onUpiOnboardingResult", "", CJRWalletConstants.REQUEST_CODE, "", SDKConstants.GA_KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UpiOnboardingResultListener {
    void onUpiOnboardingResult(int requestCode, int resultCode, Intent data);
}
