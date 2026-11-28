package net.one97.paytm.nativesdk.orflow.transaction.fragment;

import Z1.RXa.UMYqOM;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.databinding.FragmentTransactionErrorBinding;
import net.one97.paytm.nativesdk.orflow.Utility;
import net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001?B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u001d\u001a\u00020\u000eJ\u0012\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0016J4\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u000eH\u0016J\b\u0010(\u001a\u00020\u000eH\u0016J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020\u000eH\u0016J\b\u0010.\u001a\u00020\u000eH\u0016J\b\u0010/\u001a\u00020\u000eH\u0016J\b\u00100\u001a\u00020\nH\u0016J\b\u00101\u001a\u00020\nH\u0016J\b\u00102\u001a\u00020\u000eH\u0002J\b\u00103\u001a\u00020\u000eH\u0002J\u0006\u00104\u001a\u00020\u000eJ\"\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u00010\b2\u0006\u00108\u001a\u000209H\u0016J\u0010\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\bH\u0016J\n\u0010:\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010;\u001a\u00020\u000eH\u0016J\b\u0010<\u001a\u00020\u000eH\u0016J\u0010\u0010=\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020\nH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/TransactionErrorFragment;", "Lnet/one97/paytm/nativesdk/orflow/promo/view/BaseBankOfferFragment;", "Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/BankOfferTransactionViewModel;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "<init>", "()V", "errorMessage", "", "isRetryDisable", "", "binding", "Lnet/one97/paytm/nativesdk/databinding/FragmentTransactionErrorBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getViewModel", "getLayoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "initView", "updateErrorMessage", "disableRetryButton", "onClick", "v", "makeUpiPushPayment", "bioAuthCred", "mPin", SDKConstants.SEQUENCE_NUMBER, "deviceId", "context", "Landroid/content/Context;", "showOtherPayModeLoading", "hideOtherPayModeLoading", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onDismiss", SDKConstants.INTENT_ACTION_DISABLE_UI_INTERATION, SDKConstants.INTENT_ACTION_ENABLE_UI_INTERATION, "onWebViewFinish", "isHideable", "isBottomSheetCancelable", "showAnotherOfferLoading", "hideOAnotherOfferLoading", "applyAnotherOffer", "updatePaySecurelyText", "amount", "emiEffectivePrice", "emiCashback", "", "getTransactionDialogView", "showPaymentLoading", "hidePaymentLoading", "enableDisableProceedButton", "enable", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionErrorFragment extends BaseBankOfferFragment<BankOfferTransactionViewModel> implements View.OnClickListener, TransactionDialogListener {
    private FragmentTransactionErrorBinding binding;
    private String errorMessage;
    private boolean isRetryDisable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/TransactionErrorFragment$Companion;", "", "<init>", "()V", "getInstance", "Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/TransactionErrorFragment;", "isRetryDisable", "", "errorMessage", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransactionErrorFragment getInstance(boolean isRetryDisable, String errorMessage) {
            TransactionErrorFragment transactionErrorFragment = new TransactionErrorFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isRetryDisable", isRetryDisable);
            bundle.putString("errorMessage", errorMessage);
            transactionErrorFragment.setArguments(bundle);
            return transactionErrorFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideOAnotherOfferLoading() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading_another_offer);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        fragmentTransactionErrorBinding.rlAnotherOffer.setBackgroundResource(R.drawable.bg_button_yes);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.cancelAnimation();
        }
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.ltvLoadingAnotherOffer.setVisibility(8);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding4;
        }
        fragmentTransactionErrorBinding2.tvApplyOtherOffer.setVisibility(0);
    }

    private final void showAnotherOfferLoading() {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        LottieAnimationView lottieAnimationView = fragmentTransactionErrorBinding.ltvLoadingAnotherOffer;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.rlAnotherOffer.setBackgroundResource(R.drawable.native_button_onloading);
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding4 = null;
        }
        fragmentTransactionErrorBinding4.ltvLoadingAnotherOffer.setVisibility(0);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding5 = this.binding;
        if (fragmentTransactionErrorBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding5;
        }
        fragmentTransactionErrorBinding2.tvApplyOtherOffer.setVisibility(4);
    }

    public final void applyAnotherOffer() {
        showAnotherOfferLoading();
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        fragmentTransactionErrorBinding.tvPromoError.setVisibility(8);
        DirectPaymentBL.getInstance().getRequestClient().applyAnotherOffer(new PaytmSDKRequestClient.ApplyAnotherOfferListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.fragment.TransactionErrorFragment.applyAnotherOffer.1
            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
            public void onError(PaytmSDKRequestClient.ApiResponseError error) {
                FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = TransactionErrorFragment.this.binding;
                if (fragmentTransactionErrorBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentTransactionErrorBinding2 = null;
                }
                fragmentTransactionErrorBinding2.tvPromoError.setVisibility(0);
                TransactionErrorFragment.this.hideOAnotherOfferLoading();
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.ApplyAnotherOfferListener
            public void onSuccess() {
                TransactionErrorFragment.this.cancelOrder();
                try {
                    TransactionErrorFragment.this.dismiss();
                } catch (IllegalStateException unused) {
                }
                OrFlowCallbackListener orFlowCallbackListener = DirectPaymentBL.getInstance().getOrFlowCallbackListener();
                if (orFlowCallbackListener != null) {
                    orFlowCallbackListener.finishActivity();
                }
            }
        });
    }

    public final void disableRetryButton() {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        fragmentTransactionErrorBinding.rlRetryPayment.setAlpha(0.4f);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.rlRetryPayment.setOnClickListener(null);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding4;
        }
        fragmentTransactionErrorBinding2.rlRetryPayment.setEnabled(false);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void disableUiInteraction() {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        fragmentTransactionErrorBinding.disableClickView.setVisibility(0);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.disableClickView.setClickable(true);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding4;
        }
        fragmentTransactionErrorBinding2.ivClose.setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void enableUiInteraction() {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        fragmentTransactionErrorBinding.disableClickView.setVisibility(8);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.disableClickView.setClickable(false);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding4;
        }
        fragmentTransactionErrorBinding2.ivClose.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_transaction_error;
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public View getTransactionDialogView() {
        return getMView().getRootView();
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment
    public void hideOtherPayModeLoading() {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        LottieAnimationView lottieAnimationView = fragmentTransactionErrorBinding.ltvLoading1;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.cancelAnimation();
        }
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.ltvLoading1.setVisibility(8);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding4;
        }
        fragmentTransactionErrorBinding2.ltvLoading1.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        fragmentTransactionErrorBinding.otherPayModes.setOnClickListener(this);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.tvApplyOtherOffer.setOnClickListener(this);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding4 = null;
        }
        fragmentTransactionErrorBinding4.rlRetryPayment.setOnClickListener(this);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding5 = this.binding;
        if (fragmentTransactionErrorBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding5 = null;
        }
        fragmentTransactionErrorBinding5.ivClose.setOnClickListener(this);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding6 = this.binding;
        if (fragmentTransactionErrorBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding6;
        }
        fragmentTransactionErrorBinding2.tvErrorMsg.setText(this.errorMessage);
        if (this.isRetryDisable) {
            disableRetryButton();
        }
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

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = R.id.ivClose;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            cancelOrder();
            dismiss();
            OrFlowCallbackListener orFlowCallbackListener = DirectPaymentBL.getInstance().getOrFlowCallbackListener();
            if (orFlowCallbackListener != null) {
                orFlowCallbackListener.finishActivity();
                return;
            }
            return;
        }
        int i11 = R.id.tvApplyOtherOffer;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            applyAnotherOffer();
            Utility utility = Utility.INSTANCE;
            utility.sendBankOffersEvent(getContext(), utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_APPLY_ANOTHER_OFFER, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
            return;
        }
        int i12 = R.id.otherPayModes;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            payUsingOtherPayModes();
            Utility utility2 = Utility.INSTANCE;
            utility2.sendBankOffersEvent(getContext(), utility2.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_OTHER_PAY_OPTION_CLICK, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
            return;
        }
        int i13 = R.id.rlRetryPayment;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
            if (fragmentTransactionErrorBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentTransactionErrorBinding = null;
            }
            fragmentTransactionErrorBinding.tvPromoError.setVisibility(8);
            if (!NetworkUrlUtils.isNetworkAvailable(getContext())) {
                Toast.makeText(getContext(), getString(R.string.pg_no_internet), 0).show();
                return;
            }
            PromoHelper.Companion companion = PromoHelper.INSTANCE;
            PromoPayOptionAdapterParam selectedPaymentInstrument = companion.getInstance().getSelectedPaymentInstrument();
            if ((selectedPaymentInstrument != null ? selectedPaymentInstrument.getTransactionType() : null) == PromoPayOptionAdapterParam.TransactionType.UserInput) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.nativesdk.orflow.transaction.activity.BankOfferTransactionActivity");
                ((BankOfferTransactionActivity) activity).addDebitCardTransactionFragment();
                dismiss(true);
            } else {
                getMViewModel().makeProcessTransactionRequest(getContext(), v10);
            }
            Utility utility3 = Utility.INSTANCE;
            utility3.sendBankOffersEvent(getContext(), utility3.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_RETRY_PAYMENT_CLICK, companion.getInstance().getVerticalName(), ""));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0023  */
    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment, net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            savedInstanceState = getArguments();
        }
        if (savedInstanceState == null || (string = savedInstanceState.getString("errorMessage")) == null) {
            string = getString(R.string.pg_default_bank_transaction_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            if (string.length() == 0) {
                string = null;
            }
            if (string == null) {
                string = getString(R.string.pg_default_bank_transaction_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        this.errorMessage = string;
        this.isRetryDisable = savedInstanceState != null ? savedInstanceState.getBoolean("isRetryDisable") : false;
        Utility utility = Utility.INSTANCE;
        utility.sendBankOffersEvent(getContext(), utility.getBankOfferEventParams(Utility.EVENT_CATEGORY_BANKOFFER, Utility.ACTION_PAYMENT_REJECTED_POPUP, PromoHelper.INSTANCE.getInstance().getVerticalName(), ""));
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

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment
    public void onWebViewFinish() {
        enableUiInteraction();
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        LottieAnimationView lottieAnimationView = fragmentTransactionErrorBinding.ltvLoading1;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.cancelAnimation();
        }
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.ltvLoading.setVisibility(8);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding4;
        }
        fragmentTransactionErrorBinding2.paysecurely.setVisibility(0);
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment
    public void showOtherPayModeLoading() {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding2 = null;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        LottieAnimationView lottieAnimationView = fragmentTransactionErrorBinding.ltvLoading1;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding3 = this.binding;
        if (fragmentTransactionErrorBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding3 = null;
        }
        fragmentTransactionErrorBinding3.ltvLoading1.setVisibility(0);
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding4 = this.binding;
        if (fragmentTransactionErrorBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionErrorBinding2 = fragmentTransactionErrorBinding4;
        }
        fragmentTransactionErrorBinding2.ivRightArrow.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f  */
    public final void updateErrorMessage(String errorMessage) {
        FragmentTransactionErrorBinding fragmentTransactionErrorBinding = this.binding;
        if (fragmentTransactionErrorBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionErrorBinding = null;
        }
        TextView textView = fragmentTransactionErrorBinding.tvErrorMsg;
        if (errorMessage == null) {
            errorMessage = getString(R.string.pg_default_bank_transaction_error);
            Intrinsics.checkNotNullExpressionValue(errorMessage, "getString(...)");
        } else {
            if (errorMessage.length() == 0) {
                errorMessage = null;
            }
            if (errorMessage == null) {
                errorMessage = getString(R.string.pg_default_bank_transaction_error);
                Intrinsics.checkNotNullExpressionValue(errorMessage, "getString(...)");
            }
        }
        textView.setText(errorMessage);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener
    public void updatePaySecurelyText(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.view.BaseBankOfferFragment
    public BankOfferTransactionViewModel getViewModel() {
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application);
        return new BankOfferTransactionViewModel(application);
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PromoHelper.INSTANCE.getInstance().setTransactionDialogListener(this);
        FragmentTransactionErrorBinding fragmentTransactionErrorBindingInflate = FragmentTransactionErrorBinding.inflate(inflater);
        this.binding = fragmentTransactionErrorBindingInflate;
        if (fragmentTransactionErrorBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException(UMYqOM.ZcsAEBLmwG);
            fragmentTransactionErrorBindingInflate = null;
        }
        setMView(fragmentTransactionErrorBindingInflate.getRoot());
        return getMView();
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
