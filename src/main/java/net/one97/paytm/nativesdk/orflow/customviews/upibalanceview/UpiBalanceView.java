package net.one97.paytm.nativesdk.orflow.customviews.upibalanceview;

import Kc.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.W7Cnq5;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.LayoutUpiBalanceBinding;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceView;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ$\u0010\u0015\u001a\u00020\u00162\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u0019\u0010\u001c\u001a\u00020\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!H\u0002J\u0012\u0010\"\u001a\u00020\u00162\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\u000e\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020!J\b\u0010%\u001a\u00020\u0016H\u0016J\b\u0010&\u001a\u00020\u0016H\u0016J\u0012\u0010'\u001a\u00020\u00162\b\u0010(\u001a\u0004\u0018\u00010!H\u0016J\"\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010+\u001a\u00020,H\u0016J\"\u0010-\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/customviews/upibalanceview/UpiBalanceView;", "Landroid/widget/FrameLayout;", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$CheckBalanceListener;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/LayoutUpiBalanceBinding;", "savedVpa", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "listener", "Lnet/one97/paytm/nativesdk/orflow/customviews/upibalanceview/UpiBalanceViewInteractor;", PayUtility.AVAILABLE_BALANCE, "", "Ljava/lang/Double;", "mContext", "setInitialView", "", "_savedVpa", "getUpiBalance", "getBalanceUpi", "showCheckBalanceLoader", "hideCheckBalanceLoader", "updateCheckBalanceLayout", "updateCheckBalanceLayout$nativesdk_release", "(Ljava/lang/Double;)V", "showInsufficientBalanceError", "message", "", "setUpiPin", "forceShowError", "errorMsg", "onRequestStart", "onRequestEnd", "onFetchBalanceSuccess", SFConstants.UPI_LITE_BALANCE, "onError", "errorCode", "showError", "", "onBalanceFetchError", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiBalanceView extends FrameLayout implements UpiPushCallbackListener.CheckBalanceListener {
    private static final String TAG = "UpiBalanceView";
    private Double availableBalance;
    private UpiBalanceViewInteractor listener;
    private Context mContext;
    private VpaBankAccountDetail savedVpa;
    private LayoutUpiBalanceBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpiBalanceView(Context context, AttributeSet attr) {
        this(context, attr, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    private final void getBalanceUpi(VpaBankAccountDetail savedVpa) {
        this.viewBinding.tvSavedVpaCheckBalanceSavedVpa.setEnabled(false);
        this.viewBinding.tvSavedVpaCheckBalanceSavedVpa.setClickable(false);
        UpiPushCallbackListener orFlowUpiCallbackListener = PromoHelper.INSTANCE.getInstance().getOrFlowUpiCallbackListener();
        if (orFlowUpiCallbackListener != null) {
            Context context = this.mContext;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            orFlowUpiCallbackListener.checkBalance((Activity) context, savedVpa.getAccRefId(), 233, this, "PG", false);
        }
    }

    private final void getUpiBalance(VpaBankAccountDetail savedVpa) {
        if (savedVpa != null) {
            getBalanceUpi(savedVpa);
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, savedVpa.getBank(), "UPI", "init", "", "", ""));
        }
    }

    private final void hideCheckBalanceLoader() {
        ViewKeyboardUtils.stopAnimation(this.viewBinding.ltvLoadingCheckbalance);
        LottieAnimationView ltvLoadingCheckbalance = this.viewBinding.ltvLoadingCheckbalance;
        Intrinsics.checkNotNullExpressionValue(ltvLoadingCheckbalance, "ltvLoadingCheckbalance");
        ExtensionsKt.gone(ltvLoadingCheckbalance);
        TextView tvSavedVpaCheckBalanceSavedVpa = this.viewBinding.tvSavedVpaCheckBalanceSavedVpa;
        Intrinsics.checkNotNullExpressionValue(tvSavedVpaCheckBalanceSavedVpa, "tvSavedVpaCheckBalanceSavedVpa");
        ExtensionsKt.visible(tvSavedVpaCheckBalanceSavedVpa);
        this.viewBinding.tvSavedVpaCheckBalanceSavedVpa.setEnabled(true);
        this.viewBinding.tvSavedVpaCheckBalanceSavedVpa.setClickable(true);
    }

    private final void onBalanceFetchError(int errorCode, String errorMsg, boolean showError) {
        String bank;
        if (getContext() == null) {
            return;
        }
        hideCheckBalanceLoader();
        VpaBankAccountDetail vpaBankAccountDetail = this.savedVpa;
        if (vpaBankAccountDetail == null || (bank = vpaBankAccountDetail.getBank()) == null) {
            bank = "";
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, bank, "UPI", "failure", "", "", ""));
        if (getContext() == null || TextUtils.isEmpty(errorMsg) || !showError) {
            return;
        }
        if (errorCode == 4) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().onSessionExpire(null);
            }
        } else if (ExtensionsKt.isNotNullNotBlank(errorMsg)) {
            Toast.makeText(getContext(), errorMsg, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setInitialView$lambda$3$lambda$0(UpiBalanceView upiBalanceView, View view) {
        upiBalanceView.getUpiBalance(upiBalanceView.savedVpa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setInitialView$lambda$3$lambda$2(UpiBalanceView upiBalanceView, View view) {
        VpaBankAccountDetail vpaBankAccountDetail = upiBalanceView.savedVpa;
        if (vpaBankAccountDetail != null) {
            upiBalanceView.setUpiPin(vpaBankAccountDetail);
            DirectPaymentBL.getInstance().setAccRefId(vpaBankAccountDetail.getAccRefId());
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("payment_gateway", SDKConstants.GA_SET_UPI_PIN_CLICKED, "", vpaBankAccountDetail.getPgBankCode(), AnalyticsEventUtils.getGAFlowType(), "", "", MerchantBL.getMerchantInstance().getMid(), UpiUtils.getUpiSubPaymentType(UpiUtils.getUpiGaPaymethodType(vpaBankAccountDetail))));
        }
    }

    private final void setUpiPin(VpaBankAccountDetail savedVpa) {
        UpiPushCallbackListener orFlowUpiCallbackListener = PromoHelper.INSTANCE.getInstance().getOrFlowUpiCallbackListener();
        if (orFlowUpiCallbackListener != null) {
            Context context = this.mContext;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            orFlowUpiCallbackListener.setUpiPin((Activity) context, savedVpa != null ? savedVpa.getAccRefId() : null, SDKConstants.REQUEST_CODE_UPI_SET_PIN, "PG");
        }
    }

    private final void showCheckBalanceLoader() {
        ViewKeyboardUtils.startAnimation(this.viewBinding.ltvLoadingCheckbalance);
        LottieAnimationView ltvLoadingCheckbalance = this.viewBinding.ltvLoadingCheckbalance;
        Intrinsics.checkNotNullExpressionValue(ltvLoadingCheckbalance, "ltvLoadingCheckbalance");
        ExtensionsKt.visible(ltvLoadingCheckbalance);
        TextView tvSavedVpaCheckBalanceSavedVpa = this.viewBinding.tvSavedVpaCheckBalanceSavedVpa;
        Intrinsics.checkNotNullExpressionValue(tvSavedVpaCheckBalanceSavedVpa, "tvSavedVpaCheckBalanceSavedVpa");
        ExtensionsKt.gone(tvSavedVpaCheckBalanceSavedVpa);
        TextView tvWalletError = this.viewBinding.tvWalletError;
        Intrinsics.checkNotNullExpressionValue(tvWalletError, "tvWalletError");
        ExtensionsKt.gone(tvWalletError);
        this.viewBinding.tvSavedVpaCheckBalanceSavedVpa.setEnabled(false);
        this.viewBinding.tvSavedVpaCheckBalanceSavedVpa.setClickable(false);
    }

    private final void showInsufficientBalanceError(String message) {
        TextView tvWalletError = this.viewBinding.tvWalletError;
        Intrinsics.checkNotNullExpressionValue(tvWalletError, "tvWalletError");
        ExtensionsKt.visible(tvWalletError);
        this.viewBinding.tvWalletError.setText(message);
    }

    public final void forceShowError(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (this.viewBinding.tvWalletError.getVisibility() != 0) {
            LottieAnimationView ltvLoadingCheckbalance = this.viewBinding.ltvLoadingCheckbalance;
            Intrinsics.checkNotNullExpressionValue(ltvLoadingCheckbalance, "ltvLoadingCheckbalance");
            ExtensionsKt.gone(ltvLoadingCheckbalance);
            showInsufficientBalanceError(errorMsg);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onError(int errorCode, String errorMsg, boolean showError) {
        onBalanceFetchError(errorCode, errorMsg, showError);
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onFetchBalanceSuccess(String balance) {
        if (getContext() == null) {
            return;
        }
        hideCheckBalanceLoader();
        if (this.savedVpa != null) {
            try {
                Double dValueOf = Double.valueOf(AmountFormatUtils.parseDouble(balance));
                this.availableBalance = dValueOf;
                UpiBalanceViewInteractor upiBalanceViewInteractor = this.listener;
                if (upiBalanceViewInteractor != null) {
                    Intrinsics.checkNotNull(dValueOf);
                    String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(dValueOf.doubleValue());
                    VpaBankAccountDetail vpaBankAccountDetail = this.savedVpa;
                    Intrinsics.checkNotNull(vpaBankAccountDetail);
                    String accRefId = vpaBankAccountDetail.getAccRefId();
                    if (accRefId == null) {
                        accRefId = "";
                    }
                    upiBalanceViewInteractor.onBalanceFetched(strPriceWithDecimal, accRefId);
                }
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
                String string = getContext().getString(R.string.pg_native_insufficent_balance);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                forceShowError(string);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onRequestEnd() {
        hideCheckBalanceLoader();
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onRequestStart() {
        showCheckBalanceLoader();
    }

    public final void setInitialView(Context context, VpaBankAccountDetail _savedVpa, UpiBalanceViewInteractor listener) {
        if (_savedVpa == null || listener == null || context == null) {
            return;
        }
        this.listener = listener;
        this.savedVpa = _savedVpa;
        this.mContext = context;
        ConstraintLayout rootView = this.viewBinding.rootView;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        ExtensionsKt.visible(rootView);
        TextView textView = this.viewBinding.tvSavedVpaCheckBalanceSavedVpa;
        textView.setVisibility(0);
        Double d10 = this.availableBalance;
        if (d10 != null) {
            updateCheckBalanceLayout$nativesdk_release(d10);
            return;
        }
        textView.setTextColor(SafeColors.color(context, AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
        VpaBankAccountDetail vpaBankAccountDetail = this.savedVpa;
        if (StringsKt.equals("Y", vpaBankAccountDetail != null ? vpaBankAccountDetail.getMpinSet() : null, true)) {
            textView.setText(context.getText(R.string.pg_check_balance));
            textView.setOnClickListener(new View.OnClickListener() { // from class: dg.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpiBalanceView.setInitialView$lambda$3$lambda$0(this.njNibPNp, view);
                }
            });
        } else {
            textView.setText(context.getText(R.string.pg_set_upi_pin));
            textView.setOnClickListener(new View.OnClickListener() { // from class: dg.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpiBalanceView.setInitialView$lambda$3$lambda$2(this.njNibPNp, view);
                }
            });
        }
    }

    public final void updateCheckBalanceLayout$nativesdk_release(Double availableBalance) {
        if (availableBalance == null) {
            String string = getContext().getString(R.string.pg_native_insufficent_balance);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showInsufficientBalanceError(string);
            return;
        }
        TextView textView = this.viewBinding.tvSavedVpaCheckBalanceSavedVpa;
        textView.setText(Html.fromHtml(UpiUtils.getUpiBalanceText(textView.getContext(), UpiUtils.isCCUpi(this.savedVpa), AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount(availableBalance.doubleValue())))).toString());
        textView.announceForAccessibility(Html.fromHtml(textView.getContext().getString(R.string.pg_nativesdk_balance, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount(availableBalance.doubleValue())))).toString());
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(UpiUtils.getBalanceTextColor(context, UpiUtils.isCCUpi(this.savedVpa)));
        textView.setOnClickListener(null);
        UpiBalanceViewInteractor upiBalanceViewInteractor = this.listener;
        String strCheckSufficientBalance = upiBalanceViewInteractor != null ? upiBalanceViewInteractor.checkSufficientBalance(availableBalance) : null;
        if (!TextUtils.isEmpty(strCheckSufficientBalance)) {
            Intrinsics.checkNotNull(strCheckSufficientBalance);
            showInsufficientBalanceError(strCheckSufficientBalance);
        }
        VpaBankAccountDetail vpaBankAccountDetail = this.savedVpa;
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, vpaBankAccountDetail != null ? vpaBankAccountDetail.getBank() : null, "UPI", "success", strCheckSufficientBalance, "", ""));
    }

    public /* synthetic */ UpiBalanceView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiBalanceView(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        this.viewBinding = (LayoutUpiBalanceBinding) W7Cnq5.oZ7qYn((LayoutInflater) systemService, R.layout.layout_upi_balance, this, true);
    }
}
