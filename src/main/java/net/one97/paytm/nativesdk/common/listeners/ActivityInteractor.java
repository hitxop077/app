package net.one97.paytm.nativesdk.common.listeners;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J&\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u000eH&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&J8\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/listeners/ActivityInteractor;", "", SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, "onPaymentFailed", "errorMsg", "", "errorCode", "transcationProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "disableSelectedUpiPayOption", "disableUpiWalletPayOption", "isUIEnable", "", "wrongPinEnteredListener", "checkStatusResponse", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "enableUiAndHidePaymentsLoader", "showUpiEncouragementStrip", "issuingBankRegional", "isOfferAvailable", "offertext", "upiEncouragementStripListener", "Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ActivityInteractor {
    static /* synthetic */ void showUpiEncouragementStrip$default(ActivityInteractor activityInteractor, boolean z10, String str, boolean z11, String str2, UpiEncouragementStripListener upiEncouragementStripListener, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showUpiEncouragementStrip");
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 16) != 0) {
            upiEncouragementStripListener = null;
        }
        activityInteractor.showUpiEncouragementStrip(z10, str, z11, str2, upiEncouragementStripListener);
    }

    void disableSelectedUpiPayOption(String errorCode);

    void disableUiInteraction();

    void disableUpiWalletPayOption();

    void enableUiAndHidePaymentsLoader();

    void enableUiInteraction();

    boolean isUIEnable();

    void onPaymentFailed(String errorMsg, String errorCode, TransactionProcessor transcationProcessor);

    void showUpiEncouragementStrip(boolean showUpiEncouragementStrip, String issuingBankRegional, boolean isOfferAvailable, String offertext, UpiEncouragementStripListener upiEncouragementStripListener);

    void wrongPinEnteredListener(UpiCheckStatusResponse checkStatusResponse);
}
