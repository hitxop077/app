package net.one97.paytm.nativesdk.instruments.common;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.android.volley.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.common.listeners.WalletStateChangeListener;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.listeners.UpiEncouragementListener;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\r\u001a\u00020\u000eH\u0096\u0001J\u001e\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00160\u0016H\u0096\u0001¢\u0006\u0002\u0010\u0017J6\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0019\u001a\n \u0012*\u0004\u0018\u00010\u001a0\u001a2\u000e\u0010\u001b\u001a\n \u0012*\u0004\u0018\u00010\u00160\u00162\u0006\u0010\u001c\u001a\u00020\u001dH\u0096\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0096\u0001J\t\u0010!\u001a\u00020\u000eH\u0096\u0001J\t\u0010\"\u001a\u00020\u000eH\u0096\u0001J\t\u0010#\u001a\u00020\u000eH\u0096\u0001J\t\u0010$\u001a\u00020\u000eH\u0096\u0001J\t\u0010%\u001a\u00020\u001dH\u0096\u0001J\t\u0010&\u001a\u00020\u000eH\u0096\u0001J6\u0010'\u001a\u00020\u000e2&\u0010(\u001a\"\u0012\f\u0012\n \u0012*\u0004\u0018\u00010*0* \u0012*\u000b\u0012\u0002\b\u0003\u0018\u00010)¨\u0006\u00010)¨\u0006\u0001H\u0096\u0001¢\u0006\u0002\u0010+J'\u0010,\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010 \u001a\u0004\u0018\u00010\u00162\b\u0010-\u001a\u0004\u0018\u00010.H\u0096\u0001J\t\u0010/\u001a\u00020\u000eH\u0096\u0001J\t\u00100\u001a\u00020\u000eH\u0096\u0001J5\u00101\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u00010\u00162\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u00162\b\u00105\u001a\u0004\u0018\u000106H\u0096\u0001J\u0013\u00107\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u000109H\u0096\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006:"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/BasePGHelper;", "Lnet/one97/paytm/nativesdk/instruments/common/PGActivityListener;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "Lnet/one97/paytm/nativesdk/common/listeners/ActivityInteractor;", "Lnet/one97/paytm/nativesdk/common/listeners/PayFragmentInteractor;", "Lnet/one97/paytm/nativesdk/common/listeners/WalletStateChangeListener;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/UpiEncouragementListener;", "listener", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;)V", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "addPageVisibleGAEvent", "", "addPayFragment", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "kotlin.jvm.PlatformType", "(Landroid/os/Bundle;)V", "autoSelectUpiPushView", "pgBankCode", "", "(Ljava/lang/String;)V", "backToCashierPage", "fragment", "Landroidx/fragment/app/Fragment;", "errorMsg", "showErrorDialog", "", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Z)V", "disableSelectedUpiPayOption", "errorCode", SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "disableUpiWalletPayOption", "enableUiAndHidePaymentsLoader", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, "isUIEnable", "onChangeBottomSheet", "onNetworkUnavailable", "request", "Lcom/android/volley/Request;", "", "(Lcom/android/volley/Request;)V", "onPaymentFailed", "transcationProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "onWalletStateChange", "onWebPageFinish", "showUpiEncouragementStrip", "issuingBankRegional", "isOfferAvailable", "offertext", "upiEncouragementStripListener", "Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;", "wrongPinEnteredListener", "checkStatusResponse", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BasePGHelper implements PGActivityListener, OnBottomSheetChangeListener, ActivityInteractor, PayFragmentInteractor, WalletStateChangeListener, UpiEncouragementListener {
    public static final int $stable = 8;
    private final /* synthetic */ OnBottomSheetChangeListenerImpl $$delegate_0;
    private final /* synthetic */ ActivityInteractorImpl $$delegate_1;
    private final /* synthetic */ PayFragmentInteractorImpl $$delegate_2;
    private final /* synthetic */ WalletStateChangeListenerImpl $$delegate_3;
    private final /* synthetic */ UpiEncouragementListenerImpl $$delegate_4;
    private final BaseActivityListener listener;

    public BasePGHelper(BaseActivityListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_0 = new OnBottomSheetChangeListenerImpl(listener);
        this.$$delegate_1 = new ActivityInteractorImpl(listener);
        this.$$delegate_2 = new PayFragmentInteractorImpl(listener);
        this.$$delegate_3 = new WalletStateChangeListenerImpl(listener);
        this.$$delegate_4 = new UpiEncouragementListenerImpl(listener);
        this.listener = listener;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPageVisibleGAEvent() {
        this.$$delegate_2.addPageVisibleGAEvent();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPayFragment(Bundle bundle) {
        this.$$delegate_2.addPayFragment(bundle);
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.UpiEncouragementListener
    public void autoSelectUpiPushView(String pgBankCode) {
        this.$$delegate_4.autoSelectUpiPushView(pgBankCode);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void backToCashierPage(Fragment fragment, String errorMsg, boolean showErrorDialog) {
        this.$$delegate_2.backToCashierPage(fragment, errorMsg, showErrorDialog);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableSelectedUpiPayOption(String errorCode) {
        this.$$delegate_1.disableSelectedUpiPayOption(errorCode);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUiInteraction() {
        this.$$delegate_1.disableUiInteraction();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void disableUpiWalletPayOption() {
        this.$$delegate_1.disableUpiWalletPayOption();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiAndHidePaymentsLoader() {
        this.$$delegate_1.enableUiAndHidePaymentsLoader();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void enableUiInteraction() {
        this.$$delegate_1.enableUiInteraction();
    }

    public final BaseActivityListener getListener() {
        return this.listener;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public boolean isUIEnable() {
        return this.$$delegate_1.isUIEnable();
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener
    public void onChangeBottomSheet() {
        this.$$delegate_0.onChangeBottomSheet();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NetworkUnavailable
    public void onNetworkUnavailable(Request request) {
        this.$$delegate_0.onNetworkUnavailable(request);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void onPaymentFailed(String errorMsg, String errorCode, TransactionProcessor transcationProcessor) {
        this.$$delegate_1.onPaymentFailed(errorMsg, errorCode, transcationProcessor);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.WalletStateChangeListener
    public void onWalletStateChange() {
        this.$$delegate_3.onWalletStateChange();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void onWebPageFinish() {
        this.$$delegate_2.onWebPageFinish();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void showUpiEncouragementStrip(boolean showUpiEncouragementStrip, String issuingBankRegional, boolean isOfferAvailable, String offertext, UpiEncouragementStripListener upiEncouragementStripListener) {
        Intrinsics.checkNotNullParameter(offertext, "offertext");
        this.$$delegate_1.showUpiEncouragementStrip(showUpiEncouragementStrip, issuingBankRegional, isOfferAvailable, offertext, upiEncouragementStripListener);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.ActivityInteractor
    public void wrongPinEnteredListener(UpiCheckStatusResponse checkStatusResponse) {
        this.$$delegate_1.wrongPinEnteredListener(checkStatusResponse);
    }
}
