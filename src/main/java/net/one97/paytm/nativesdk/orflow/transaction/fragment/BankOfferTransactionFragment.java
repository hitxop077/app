package net.one97.paytm.nativesdk.orflow.transaction.fragment;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeOrController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J4\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\tH\u0002J\u001a\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\t2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020\u001fH\u0016J\b\u0010&\u001a\u00020\u001fH\u0016J\"\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\r2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\rH\u0016J\n\u0010,\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010-\u001a\u00020\tH\u0016J\b\u0010.\u001a\u00020\tH\u0016J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u001fH\u0016J\"\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u000105H\u0016¨\u00066"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/BankOfferTransactionFragment;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/BaseBankOfferFragment;", "Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/BankOfferTransactionViewModel;", "Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "<init>", "()V", "getLayoutId", "", "initView", "", "getViewModel", "makeUpiPushPayment", "bioAuthCred", "", "mPin", SDKConstants.SEQUENCE_NUMBER, "deviceId", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "showTransactionLoader", "updateUpiPinState", "pinSet", "", HicDZW.KEY_ACC_REF_ID, "onCancel", "dialog", "Landroid/content/DialogInterface;", "onDismiss", "isHideable", "isBottomSheetCancelable", "updatePaySecurelyText", "amount", "emiEffectivePrice", "emiCashback", "", "getTransactionDialogView", "showPaymentLoading", "hidePaymentLoading", "enableDisableProceedButton", "enable", "onActivityResult", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferTransactionFragment extends BaseBankOfferFragment<BankOfferTransactionViewModel> implements TransactionDialogListener {
    public static final int $stable = 0;

    private final void showTransactionLoader() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_payment_processing);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_transaction_processing_bottom_sheet;
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public View getTransactionDialogView() {
        return getMView().getRootView();
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        showTransactionLoader();
        getMViewModel().makeProcessTransactionRequest(getContext(), null);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public boolean isBottomSheetCancelable() {
        return false;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public boolean isHideable() {
        return false;
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment
    public void makeUpiPushPayment(String bioAuthCred, String mPin, String seqNo, String deviceId, Context context) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(context, "context");
        getMViewModel().callMtCommonPayApi(bioAuthCred, mPin, seqNo, deviceId, false, context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        String mode;
        super.onActivityResult(requestCode, resultCode, data);
        Integer num = SDKConstants.REQ_CODE_2FA_ENTER_PASS;
        if (num == null || requestCode != num.intValue()) {
            if (requestCode == 3456) {
                if (resultCode != -1) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_BACK_BUTTON));
                    return;
                }
                DirectPaymentBL.getInstance().setSecurityShieldVerifiedForPostpaid(true);
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_SUCCESS));
                PromoPayOptionAdapterParam selectedPaymentInstrument = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
                if (selectedPaymentInstrument != null) {
                    getMViewModel().makePostpaidRequest(getContext(), selectedPaymentInstrument.getMode(), null);
                    return;
                }
                return;
            }
            return;
        }
        if (resultCode != -1) {
            PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_BANK_AUTH_BACK);
            return;
        }
        if (data == null || (stringExtra = data.getStringExtra("passcode")) == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PayUtility.sendTwoFaEvent(SDKConstants.GA_TWO_FA_BANK_AUTH_SUCCESSFUL);
        PromoPayOptionAdapterParam selectedPaymentInstrument2 = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
        if (selectedPaymentInstrument2 == null || (mode = selectedPaymentInstrument2.getMode()) == null) {
            return;
        }
        getMViewModel().makeWalletPaymentRequest(getContext(), mode, null, true, str);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        if (getSaveActivityFromFinish()) {
            return;
        }
        SDKUtility.onTransactionDialogDismiss(getContext());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PromoHelper.INSTANCE.getInstance().setTransactionDialogListener(this);
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        PromoHelper.INSTANCE.getInstance().setTransactionDialogListener(null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (getSaveActivityFromFinish()) {
            return;
        }
        SDKUtility.onTransactionDialogDismiss(getContext());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public void updatePaySecurelyText(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment
    public void updateUpiPinState(boolean pinSet, String accRefId) {
        if (pinSet) {
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            PromoPayOptionAdapterParam selectedPaymentInstrument = companion.getInstance().getSelectedPaymentInstrument();
            BaseDataModel data = selectedPaymentInstrument != null ? selectedPaymentInstrument.getData() : null;
            VpaBankAccountDetail vpaBankAccountDetail = data instanceof VpaBankAccountDetail ? (VpaBankAccountDetail) data : null;
            if (vpaBankAccountDetail != null) {
                vpaBankAccountDetail.setMpinSet("Y");
            }
            BankOfferTransactionViewModel mViewModel = getMViewModel();
            Context context = getContext();
            PromoPayOptionAdapterParam selectedPaymentInstrument2 = companion.getInstance().getSelectedPaymentInstrument();
            BaseDataModel data2 = selectedPaymentInstrument2 != null ? selectedPaymentInstrument2.getData() : null;
            VpaBankAccountDetail vpaBankAccountDetail2 = data2 instanceof VpaBankAccountDetail ? (VpaBankAccountDetail) data2 : null;
            ConvenienceFeeOrController.Companion companion2 = ConvenienceFeeOrController.INSTANCE;
            mViewModel.startUpiPush(context, vpaBankAccountDetail2, "push", companion2.getInstance().isConvenienceFeeEnabled() ? companion2.getInstance().getTotalAmount() : MerchantBL.getMerchantInstance().getAmount(), false, new TransactionProcessor(getContext(), null));
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment
    public BankOfferTransactionViewModel getViewModel() {
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application);
        return new BankOfferTransactionViewModel(application);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public void updatePaySecurelyText(String amount, String emiEffectivePrice, double emiCashback) {
        Intrinsics.checkNotNullParameter(amount, "amount");
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public void hidePaymentLoading() {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public void showPaymentLoading() {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public void enableDisableProceedButton(boolean enable) {
    }
}
