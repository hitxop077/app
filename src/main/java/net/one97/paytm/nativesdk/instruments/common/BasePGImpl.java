package net.one97.paytm.nativesdk.instruments.common;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.android.volley.Request;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.ActivityInteractor;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.common.listeners.WalletStateChangeListener;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener;
import net.one97.paytm.nativesdk.paymethods.listeners.UpiEncouragementListener;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007B\u0011\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\"\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0006\u0010\u001e\u001a\u00020\u001fJ\t\u0010 \u001a\u00020\u0015H\u0096\u0001J\u001e\u0010!\u001a\u00020\u00152\u000e\u0010\"\u001a\n #*\u0004\u0018\u00010\u00170\u0017H\u0096\u0001¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\u00152\u000e\u0010&\u001a\n #*\u0004\u0018\u00010'0'H\u0096\u0001¢\u0006\u0002\u0010(J6\u0010)\u001a\u00020\u00152\u000e\u0010*\u001a\n #*\u0004\u0018\u00010+0+2\u000e\u0010,\u001a\n #*\u0004\u0018\u00010'0'2\u0006\u0010-\u001a\u00020\u001fH\u0096\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010'H\u0096\u0001J\t\u00101\u001a\u00020\u0015H\u0096\u0001J\t\u00102\u001a\u00020\u0015H\u0096\u0001J\t\u00103\u001a\u00020\u0015H\u0096\u0001J\t\u00104\u001a\u00020\u0015H\u0096\u0001J\t\u00105\u001a\u00020\u001fH\u0096\u0001J\t\u00106\u001a\u00020\u0015H\u0096\u0001J6\u00107\u001a\u00020\u00152&\u00108\u001a\"\u0012\f\u0012\n #*\u0004\u0018\u00010:0: #*\u000b\u0012\u0002\b\u0003\u0018\u000109¨\u0006\u000109¨\u0006\u0001H\u0096\u0001¢\u0006\u0002\u0010;J'\u0010<\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010'2\b\u00100\u001a\u0004\u0018\u00010'2\b\u0010=\u001a\u0004\u0018\u00010>H\u0096\u0001J\t\u0010?\u001a\u00020\u0015H\u0096\u0001J\t\u0010@\u001a\u00020\u0015H\u0096\u0001J5\u0010A\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\u001f2\b\u0010B\u001a\u0004\u0018\u00010'2\u0006\u0010C\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u00010FH\u0096\u0001J\u0013\u0010G\u001a\u00020\u00152\b\u0010H\u001a\u0004\u0018\u00010IH\u0096\u0001R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006J"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/BasePGImpl;", "Lnet/one97/paytm/nativesdk/common/view/activity/BaseActivity;", "Lnet/one97/paytm/nativesdk/instruments/common/PGActivityListener;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnBottomSheetChangeListener;", "Lnet/one97/paytm/nativesdk/common/listeners/ActivityInteractor;", "Lnet/one97/paytm/nativesdk/common/listeners/PayFragmentInteractor;", "Lnet/one97/paytm/nativesdk/common/listeners/WalletStateChangeListener;", "Lnet/one97/paytm/nativesdk/paymethods/listeners/UpiEncouragementListener;", "listener", "Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;)V", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/common/BaseActivityListener;", "sdkListener", "Lnet/one97/paytm/nativesdk/instruments/common/OnusSDKListener;", "getSdkListener", "()Lnet/one97/paytm/nativesdk/instruments/common/OnusSDKListener;", "setSdkListener", "(Lnet/one97/paytm/nativesdk/instruments/common/OnusSDKListener;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", CJRWalletConstants.REQUEST_CODE, "", SDKConstants.GA_KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "isBackPressedHandled", "", "addPageVisibleGAEvent", "addPayFragment", ScanNPayPaymentsConstants.KEY_BUNDLE, "kotlin.jvm.PlatformType", "(Landroid/os/Bundle;)V", "autoSelectUpiPushView", "pgBankCode", "", "(Ljava/lang/String;)V", "backToCashierPage", "fragment", "Landroidx/fragment/app/Fragment;", "errorMsg", "showErrorDialog", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Z)V", "disableSelectedUpiPayOption", "errorCode", SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, "disableUpiWalletPayOption", "enableUiAndHidePaymentsLoader", SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, "isUIEnable", "onChangeBottomSheet", "onNetworkUnavailable", "request", "Lcom/android/volley/Request;", "", "(Lcom/android/volley/Request;)V", "onPaymentFailed", "transcationProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "onWalletStateChange", "onWebPageFinish", "showUpiEncouragementStrip", "issuingBankRegional", "isOfferAvailable", "offertext", "upiEncouragementStripListener", "Lnet/one97/paytm/nativesdk/instruments/upipush/callbacks/UpiEncouragementStripListener;", "wrongPinEnteredListener", "checkStatusResponse", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BasePGImpl extends BaseActivity implements PGActivityListener, OnBottomSheetChangeListener, ActivityInteractor, PayFragmentInteractor, WalletStateChangeListener, UpiEncouragementListener {
    public static final int $stable = 8;
    private final /* synthetic */ OnBottomSheetChangeListenerImpl $$delegate_0;
    private final /* synthetic */ ActivityInteractorImpl $$delegate_1;
    private final /* synthetic */ PayFragmentInteractorImpl $$delegate_2;
    private final /* synthetic */ WalletStateChangeListenerImpl $$delegate_3;
    private final /* synthetic */ UpiEncouragementListenerImpl $$delegate_4;
    private final BaseActivityListener listener;
    public OnusSDKListener sdkListener;

    public BasePGImpl() {
        this(null, 1, 0 == true ? 1 : 0);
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

    public BaseActivityListener getListener() {
        return this.listener;
    }

    public final OnusSDKListener getSdkListener() {
        OnusSDKListener onusSDKListener = this.sdkListener;
        if (onusSDKListener != null) {
            return onusSDKListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sdkListener");
        return null;
    }

    public final boolean isBackPressedHandled() {
        return getSdkListener().handleBackPress();
    }

    public boolean isUIEnable() {
        return this.$$delegate_1.isUIEnable();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        getSdkListener().handleActivityResult(requestCode, resultCode, data);
    }

    @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnBottomSheetChangeListener
    public void onChangeBottomSheet() {
        this.$$delegate_0.onChangeBottomSheet();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getListener().updateHelper(this);
        setSdkListener(new OnusSDKListener(this, getListener()));
        getLifecycle().eszJ2B0a(getSdkListener());
    }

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

    public final void setSdkListener(OnusSDKListener onusSDKListener) {
        Intrinsics.checkNotNullParameter(onusSDKListener, "<set-?>");
        this.sdkListener = onusSDKListener;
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

    public /* synthetic */ BasePGImpl(BaseActivityListener baseActivityListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new BaseActivityHelper() : baseActivityListener);
    }

    public BasePGImpl(BaseActivityListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_0 = new OnBottomSheetChangeListenerImpl(listener);
        this.$$delegate_1 = new ActivityInteractorImpl(listener);
        this.$$delegate_2 = new PayFragmentInteractorImpl(listener);
        this.$$delegate_3 = new WalletStateChangeListenerImpl(listener);
        this.$$delegate_4 = new UpiEncouragementListenerImpl(listener);
        this.listener = listener;
    }
}
