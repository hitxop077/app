package net.one97.paytm.nativesdk.transcation;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import com.airbnb.lottie.LottieAnimationView;
import com.pairip.VMRunner;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor;
import net.one97.paytm.nativesdk.common.theme.PgWebProgressTheme;
import net.one97.paytm.nativesdk.common.view.activity.BaseActivity;
import net.one97.paytm.nativesdk.databinding.ActivityPayLayoutNewBinding;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.BankFormItem;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u001e\u001a\u00020\fH\u0016J$\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u000eH\u0016J\u0012\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010&\u001a\u00020\u0018H\u0016J\b\u0010'\u001a\u00020\u0018H\u0002J\b\u0010(\u001a\u00020\u0018H\u0002J\b\u0010)\u001a\u00020\u0018H\u0016J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u001aH\u0014J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010-\u001a\u00020\u0018H\u0016J\b\u0010.\u001a\u00020\u000eH\u0016J\b\u0010/\u001a\u00020\u0018H\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/PayActivityNew;", "Lnet/one97/paytm/nativesdk/common/view/activity/BaseActivity;", "Lnet/one97/paytm/nativesdk/common/listeners/PayFragmentInteractor;", "<init>", "()V", "paymentInstrument", "Lnet/one97/paytm/nativesdk/transcation/PaymentInstrument;", "assistParams", "Lnet/one97/paytm/nativesdk/paymethods/model/PaytmAssistParams;", SDKConstants.EXTRA_BANK_FORM_ITEM, "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/BankFormItem;", PayUtility.COFT_CONSENT, "", SDKConstants.EXTRA_NEW_FLOW, "", SDKConstants.KEY_PAYMODE, "binding", "Lnet/one97/paytm/nativesdk/databinding/ActivityPayLayoutNewBinding;", SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, "advancePaytmEmiStatusUrl", "isRedirectionNativeFlow", "txnInfo", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "saveActivityFromFinish", "activityName", "getChildClassName", "backToCashierPage", "fragment", "Landroidx/fragment/app/Fragment;", "errorMsg", "showErrorDialog", "addPayFragment", ScanNPayPaymentsConstants.KEY_BUNDLE, "onWebPageFinish", "showLoaderDialog", "hideLoaderDialog", "onBackPressed", "onSaveInstanceState", "outState", "onRestoreInstanceState", "addPageVisibleGAEvent", "shouldKillActivity", "onDestroy", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PayActivityNew extends BaseActivity implements PayFragmentInteractor {
    public static final int $stable = 8;
    private String advancePaytmEmiStatusUrl;
    private PaytmAssistParams assistParams;
    private BankFormItem bankFormItem;
    private ActivityPayLayoutNewBinding binding;
    private String coftConsent;
    private boolean isNewFlow;
    private boolean isPaytmEmiAdvanceFlow;
    private boolean isRedirectionNativeFlow;
    private PaymentInstrument paymentInstrument;
    private String paymode = "";
    private Object txnInfo;

    private final void hideLoaderDialog() {
        ActivityPayLayoutNewBinding activityPayLayoutNewBinding = this.binding;
        if (activityPayLayoutNewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPayLayoutNewBinding = null;
        }
        activityPayLayoutNewBinding.dialogWebProgressActivityPay.getRoot().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void init() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(SDKConstants.EXTRA_NEW_FLOW, this.isNewFlow);
        PaymentInstrument paymentInstrument = this.paymentInstrument;
        if (paymentInstrument != null) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        }
        bundle.putSerializable("Recharge_Payment_info", this.paymentInstrument);
        PaytmAssistParams paytmAssistParams = this.assistParams;
        if (paytmAssistParams != null) {
            bundle.putString("BANK_CODE", paytmAssistParams != null ? paytmAssistParams.getBankCode() : null);
            PaytmAssistParams paytmAssistParams2 = this.assistParams;
            bundle.putString(SDKConstants.PAY_TYPE, paytmAssistParams2 != null ? paytmAssistParams2.getPayType() : null);
            PaytmAssistParams paytmAssistParams3 = this.assistParams;
            bundle.putString("cardType", paytmAssistParams3 != null ? paytmAssistParams3.getCardType() : null);
        }
        bundle.putSerializable(SDKConstants.EXTRA_BANK_FORM_ITEM, this.bankFormItem);
        bundle.putString(SDKConstants.KEY_PAYMODE, this.paymode);
        bundle.putString(PayUtility.COFT_CONSENT, this.coftConsent);
        if (this.isPaytmEmiAdvanceFlow) {
            bundle.putBoolean(SDKConstants.EXTRA_NEW_FLOW, true);
            bundle.putBoolean(SDKConstants.KEY_ISPAYTMEMIADVANCEFLOW, true);
            bundle.putString(SDKConstants.KEY_PAYTM_EMI_SHOW_ADVANCE_EMI_STATUS_URL, this.advancePaytmEmiStatusUrl);
            Object obj = this.txnInfo;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable(SDKConstants.KEY_ADVANCE_PAYTM_EMI_TRANSACTION_INFO, (Serializable) obj);
            bundle.putBoolean(SDKConstants.KEY_IS_REDIRECTION_FROM_NATIVE, true);
        }
        addPayFragment(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoaderDialog() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.ltv_loading);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
        ActivityPayLayoutNewBinding activityPayLayoutNewBinding = this.binding;
        ActivityPayLayoutNewBinding activityPayLayoutNewBinding2 = null;
        if (activityPayLayoutNewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPayLayoutNewBinding = null;
        }
        PgWebProgressTheme.apply(activityPayLayoutNewBinding.dialogWebProgressActivityPay.getRoot());
        ActivityPayLayoutNewBinding activityPayLayoutNewBinding3 = this.binding;
        if (activityPayLayoutNewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPayLayoutNewBinding2 = activityPayLayoutNewBinding3;
        }
        activityPayLayoutNewBinding2.dialogWebProgressActivityPay.getRoot().setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPayFragment(Bundle bundle) {
        PayFragment payFragment = new PayFragment();
        payFragment.setArguments(bundle);
        UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.eLbhX59K(R.id.fragment_container, payFragment, PayFragment.class.getSimpleName());
        uvR31TdRtsRj.qLLw0g();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void backToCashierPage(Fragment fragment, String errorMsg, boolean showErrorDialog) {
        Intent intent = new Intent();
        intent.putExtra("data", errorMsg);
        setResult(SDKConstants.SHOW_ALERT, intent);
        finish();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public String getChildClassName() {
        String localClassName = getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return localClassName;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti(PayFragment.class.getSimpleName());
        if (fragmentIQPti instanceof PayFragment) {
            ((PayFragment) fragmentIQPti).onBackPressed();
            return;
        }
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
        }
        finish();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("3OXdjO21Ximw8pCZ", new Object[]{this, savedInstanceState});
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, "0", 200, PayActivityNew.class.getSimpleName() + SDKConstants.HE_DESTROYED, SDKConstants.EventType.LocalLog);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        Serializable serializable = savedInstanceState.getSerializable(SDKConstants.EXTRA_BANK_FORM_ITEM);
        this.bankFormItem = serializable instanceof BankFormItem ? (BankFormItem) serializable : null;
        Serializable serializable2 = savedInstanceState.getSerializable("Recharge_Payment_info");
        this.paymentInstrument = serializable2 instanceof PaymentInstrument ? (PaymentInstrument) serializable2 : null;
        Serializable serializable3 = savedInstanceState.getSerializable(SDKConstants.EXTRA_ASSIST_PARAMS);
        this.assistParams = serializable3 instanceof PaytmAssistParams ? (PaytmAssistParams) serializable3 : null;
        this.isNewFlow = savedInstanceState.getBoolean(SDKConstants.EXTRA_NEW_FLOW);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putSerializable(SDKConstants.EXTRA_BANK_FORM_ITEM, this.bankFormItem);
        outState.putSerializable("Recharge_Payment_info", this.paymentInstrument);
        outState.putSerializable(SDKConstants.EXTRA_ASSIST_PARAMS, this.assistParams);
        outState.putBoolean(SDKConstants.EXTRA_NEW_FLOW, this.isNewFlow);
        super.onSaveInstanceState(outState);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void onWebPageFinish() {
        hideLoaderDialog();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    public void saveActivityFromFinish(String activityName) {
        if (StringsKt.equals(getChildClassName(), activityName, true)) {
            finish();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.BaseActivity
    /* JADX INFO: renamed from: shouldKillActivity */
    public boolean getShouldKillActivity() {
        return true;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.PayFragmentInteractor
    public void addPageVisibleGAEvent() {
    }
}
