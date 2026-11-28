package net.one97.paytm.nativesdk.wrongMpin;

import B7.AAnYcst;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.UPIErrorBottomSheetUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.databinding.WrongMpinBottomSheetBinding;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.wrongMpin.UPIErrorBottomSheet;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0002Z[B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010B\u001a\u00020CH\u0016J\u0012\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J&\u0010H\u001a\u0004\u0018\u00010$2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010L2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J\b\u0010M\u001a\u00020NH\u0002J\b\u0010O\u001a\u00020EH\u0002J\b\u0010P\u001a\u00020EH\u0017J\b\u0010Q\u001a\u00020RH\u0016J\b\u0010S\u001a\u00020EH\u0016J\b\u0010T\u001a\u00020EH\u0016J\u0012\u0010U\u001a\u00020E2\b\u0010<\u001a\u0004\u0018\u00010NH\u0016J\"\u0010V\u001a\u00020E2\u0006\u0010W\u001a\u00020C2\b\u0010X\u001a\u0004\u0018\u00010N2\u0006\u0010Y\u001a\u00020RH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\u001a\u0010 \u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010#\u001a\u00020$X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u000201X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u000207X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020=X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006\\"}, d2 = {"Lnet/one97/paytm/nativesdk/wrongMpin/UPIErrorBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "Lnet/one97/paytm/nativesdk/app/UpiPushCallbackListener$CheckBalanceListener;", "<init>", "()V", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "checkStatusResponse", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "wrongPinListener", "Lnet/one97/paytm/nativesdk/wrongMpin/UPIErrorBottomSheet$WrongPinListener;", "closeBtn", "Landroidx/appcompat/widget/AppCompatImageView;", "getCloseBtn", "()Landroidx/appcompat/widget/AppCompatImageView;", "setCloseBtn", "(Landroidx/appcompat/widget/AppCompatImageView;)V", "upiErrorAction", "Landroid/widget/TextView;", "getUpiErrorAction", "()Landroid/widget/TextView;", "setUpiErrorAction", "(Landroid/widget/TextView;)V", "upiErrorTitle", "getUpiErrorTitle", "setUpiErrorTitle", "upiErrorSubtext", "getUpiErrorSubtext", "setUpiErrorSubtext", "upiErrorNote", "getUpiErrorNote", "setUpiErrorNote", "tvPaySecurely", "getTvPaySecurely", "setTvPaySecurely", "bankInfoLayout", "Landroid/view/View;", "getBankInfoLayout", "()Landroid/view/View;", "setBankInfoLayout", "(Landroid/view/View;)V", "retryBtn", "Landroid/widget/RelativeLayout;", "getRetryBtn", "()Landroid/widget/RelativeLayout;", "setRetryBtn", "(Landroid/widget/RelativeLayout;)V", "tvBankName", "ivBankLogo", "Landroid/widget/ImageView;", "getIvBankLogo", "()Landroid/widget/ImageView;", "setIvBankLogo", "(Landroid/widget/ImageView;)V", "binding", "Lnet/one97/paytm/nativesdk/databinding/WrongMpinBottomSheetBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/WrongMpinBottomSheetBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/WrongMpinBottomSheetBinding;)V", PayUtility.AVAILABLE_BALANCE, "", "getAvailableBalance", "()D", "setAvailableBalance", "(D)V", "getLayoutId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "getTransactionSlab", "", "applyGenericErrorTitleAndMessage", "initView", "isBottomSheetCancelable", "", "onRequestStart", "onRequestEnd", "onFetchBalanceSuccess", "onError", "errorCode", "errorMsg", "showError", "Companion", "WrongPinListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPIErrorBottomSheet extends BaseBottomSheetDialogFragment implements UpiPushCallbackListener.CheckBalanceListener {
    private static final String ARG_CHECK_STATUS_RESPONSE = "arg_check_status_response";
    private static final String ARG_VPA_DETAIL = "arg_vpa_detail";
    private double availableBalance = -1.0d;
    public View bankInfoLayout;
    public WrongMpinBottomSheetBinding binding;
    private UpiCheckStatusResponse checkStatusResponse;
    public AppCompatImageView closeBtn;
    public ImageView ivBankLogo;
    public RelativeLayout retryBtn;
    private TextView tvBankName;
    public TextView tvPaySecurely;
    public TextView upiErrorAction;
    public TextView upiErrorNote;
    public TextView upiErrorSubtext;
    public TextView upiErrorTitle;
    private VpaBankAccountDetail vpaDetail;
    private WrongPinListener wrongPinListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/wrongMpin/UPIErrorBottomSheet$Companion;", "", "<init>", "()V", "ARG_VPA_DETAIL", "", "ARG_CHECK_STATUS_RESPONSE", "newInstance", "Lnet/one97/paytm/nativesdk/wrongMpin/UPIErrorBottomSheet;", SDKConstants.UPI_LITE_VPA_DETAIL, "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "checkStatusResponse", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "wrongPinListener", "Lnet/one97/paytm/nativesdk/wrongMpin/UPIErrorBottomSheet$WrongPinListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final UPIErrorBottomSheet newInstance(VpaBankAccountDetail vpaDetail, UpiCheckStatusResponse checkStatusResponse, WrongPinListener wrongPinListener) {
            UPIErrorBottomSheet uPIErrorBottomSheet = new UPIErrorBottomSheet();
            Bundle bundle = new Bundle();
            bundle.putSerializable(UPIErrorBottomSheet.ARG_VPA_DETAIL, vpaDetail);
            bundle.putSerializable(UPIErrorBottomSheet.ARG_CHECK_STATUS_RESPONSE, checkStatusResponse);
            uPIErrorBottomSheet.setArguments(bundle);
            uPIErrorBottomSheet.wrongPinListener = wrongPinListener;
            return uPIErrorBottomSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/wrongMpin/UPIErrorBottomSheet$WrongPinListener;", "", "retryTransaction", "", "resetMPin", "upiBalanceFetched", SFConstants.UPI_LITE_BALANCE, "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface WrongPinListener {
        void resetMPin();

        void retryTransaction();

        void upiBalanceFetched(String balance);
    }

    private final void applyGenericErrorTitleAndMessage() {
        String defaultMessage;
        getUpiErrorTitle().setTextSize(2, 16.0f);
        getUpiErrorSubtext().setTextSize(2, 14.0f);
        UpiCheckStatusResponse upiCheckStatusResponse = this.checkStatusResponse;
        TextView upiErrorTitle = getUpiErrorTitle();
        UPIErrorBottomSheetUtils.Companion companion = UPIErrorBottomSheetUtils.INSTANCE;
        String apiBottomSheetTitle = companion.getApiBottomSheetTitle(upiCheckStatusResponse);
        if (apiBottomSheetTitle == null) {
            if (upiCheckStatusResponse == null || (apiBottomSheetTitle = upiCheckStatusResponse.getCustomErrorTitle()) == null || StringsKt.isBlank(apiBottomSheetTitle)) {
                apiBottomSheetTitle = null;
            }
            if (apiBottomSheetTitle == null) {
                Context context = getContext();
                apiBottomSheetTitle = context != null ? context.getString(R.string.pg_upi_error_default_title) : null;
            }
        }
        upiErrorTitle.setText(apiBottomSheetTitle);
        TextView upiErrorSubtext = getUpiErrorSubtext();
        String apiBottomSheetFirstSubtitle = companion.getApiBottomSheetFirstSubtitle(upiCheckStatusResponse);
        if (apiBottomSheetFirstSubtitle == null) {
            if (upiCheckStatusResponse == null || (defaultMessage = upiCheckStatusResponse.getDefaultMessage()) == null) {
                apiBottomSheetFirstSubtitle = null;
            } else {
                if (StringsKt.isBlank(defaultMessage)) {
                    defaultMessage = null;
                }
                apiBottomSheetFirstSubtitle = defaultMessage;
            }
            if (apiBottomSheetFirstSubtitle == null) {
                Context context2 = getContext();
                apiBottomSheetFirstSubtitle = context2 != null ? context2.getString(R.string.pg_upi_error_default_subtext) : null;
            }
        }
        upiErrorSubtext.setText(apiBottomSheetFirstSubtitle);
        getRetryBtn().setOnClickListener(new View.OnClickListener() { // from class: fg.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
    }

    private final String getTransactionSlab() {
        return UPIErrorBottomSheetUtils.INSTANCE.getCheckStatusAmountSlabForGa(this.checkStatusResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10$lambda$9$lambda$5(UPIErrorBottomSheet uPIErrorBottomSheet, View view) {
        WrongPinListener wrongPinListener = uPIErrorBottomSheet.wrongPinListener;
        if (wrongPinListener != null) {
            wrongPinListener.resetMPin();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10$lambda$9$lambda$6(UPIErrorBottomSheet uPIErrorBottomSheet, View view) {
        uPIErrorBottomSheet.dismiss();
        WrongPinListener wrongPinListener = uPIErrorBottomSheet.wrongPinListener;
        if (wrongPinListener != null) {
            wrongPinListener.retryTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10$lambda$9$lambda$7(UPIErrorBottomSheet uPIErrorBottomSheet, View view) {
        UPIErrorBottomSheet uPIErrorBottomSheet2;
        if (PaytmSDK.getUpiCallBackListener() != null) {
            UpiPushCallbackListener upiCallBackListener = PaytmSDK.getUpiCallBackListener();
            FragmentActivity activity = uPIErrorBottomSheet.getActivity();
            VpaBankAccountDetail vpaBankAccountDetail = uPIErrorBottomSheet.vpaDetail;
            Intrinsics.checkNotNull(vpaBankAccountDetail);
            uPIErrorBottomSheet2 = uPIErrorBottomSheet;
            upiCallBackListener.checkBalance(activity, vpaBankAccountDetail.getAccRefId(), 233, uPIErrorBottomSheet2, "PG", false);
        } else {
            uPIErrorBottomSheet2 = uPIErrorBottomSheet;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_INSUFFICIENT_CHECK_BALANCE_CLICKED, UpiUtils.getUpiGaPaymethodType(uPIErrorBottomSheet2.vpaDetail), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSetForEvent()), String.valueOf(CardEmiUtils.getTotalSavedCardCountForEvent()), "", "", MerchantBL.getMerchantInstance().getMid()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10$lambda$9$lambda$8(UPIErrorBottomSheet uPIErrorBottomSheet, View view) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_INSUFFICIENT_BALANCE_RETRY_CLICKED, UpiUtils.getUpiGaPaymethodType(uPIErrorBottomSheet.vpaDetail), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSetForEvent()), String.valueOf(CardEmiUtils.getTotalSavedCardCountForEvent()), uPIErrorBottomSheet.getTransactionSlab(), "", MerchantBL.getMerchantInstance().getMid()));
        uPIErrorBottomSheet.dismiss();
    }

    @JvmStatic
    public static final UPIErrorBottomSheet newInstance(VpaBankAccountDetail vpaBankAccountDetail, UpiCheckStatusResponse upiCheckStatusResponse, WrongPinListener wrongPinListener) {
        return INSTANCE.newInstance(vpaBankAccountDetail, upiCheckStatusResponse, wrongPinListener);
    }

    public final double getAvailableBalance() {
        return this.availableBalance;
    }

    public final View getBankInfoLayout() {
        View view = this.bankInfoLayout;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bankInfoLayout");
        return null;
    }

    public final WrongMpinBottomSheetBinding getBinding() {
        WrongMpinBottomSheetBinding wrongMpinBottomSheetBinding = this.binding;
        if (wrongMpinBottomSheetBinding != null) {
            return wrongMpinBottomSheetBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final AppCompatImageView getCloseBtn() {
        AppCompatImageView appCompatImageView = this.closeBtn;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
        return null;
    }

    public final ImageView getIvBankLogo() {
        ImageView imageView = this.ivBankLogo;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ivBankLogo");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.wrong_mpin_bottom_sheet;
    }

    public final RelativeLayout getRetryBtn() {
        RelativeLayout relativeLayout = this.retryBtn;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        return null;
    }

    public final TextView getTvPaySecurely() {
        TextView textView = this.tvPaySecurely;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvPaySecurely");
        return null;
    }

    public final TextView getUpiErrorAction() {
        TextView textView = this.upiErrorAction;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiErrorAction");
        return null;
    }

    public final TextView getUpiErrorNote() {
        TextView textView = this.upiErrorNote;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiErrorNote");
        return null;
    }

    public final TextView getUpiErrorSubtext() {
        TextView textView = this.upiErrorSubtext;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiErrorSubtext");
        return null;
    }

    public final TextView getUpiErrorTitle() {
        TextView textView = this.upiErrorTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiErrorTitle");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        String string;
        String txnStatus;
        String rc2;
        String bank;
        String maskedAccountNumber;
        String strTakeLast;
        setCloseBtn((AppCompatImageView) getMView().findViewById(R.id.iv_close));
        setUpiErrorAction((TextView) getMView().findViewById(R.id.tv_upi_error_action));
        setUpiErrorTitle((TextView) getMView().findViewById(R.id.tv_upi_error_title));
        setUpiErrorSubtext((TextView) getMView().findViewById(R.id.tv_upi_error_subtext));
        setUpiErrorNote((TextView) getMView().findViewById(R.id.txv_upi_pin_incorrect_note));
        setTvPaySecurely((TextView) getMView().findViewById(R.id.tvPaySecurely));
        setBankInfoLayout(getMView().findViewById(R.id.cl_bank_detail));
        setRetryBtn((RelativeLayout) getMView().findViewById(R.id.payButton));
        this.tvBankName = (TextView) getMView().findViewById(R.id.txv_bank_name);
        setIvBankLogo((ImageView) getMView().findViewById(R.id.imv_bank_logo));
        TextView textView = this.tvBankName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBankName");
            textView = null;
        }
        Context context = getContext();
        if (context != null) {
            int i10 = R.string.pg_wrong_m_pin_bank_detail;
            VpaBankAccountDetail vpaBankAccountDetail = this.vpaDetail;
            String str = "";
            if (vpaBankAccountDetail == null || (bank = vpaBankAccountDetail.getBank()) == null) {
                bank = "";
            }
            VpaBankAccountDetail vpaBankAccountDetail2 = this.vpaDetail;
            if (vpaBankAccountDetail2 != null && (maskedAccountNumber = vpaBankAccountDetail2.getMaskedAccountNumber()) != null && (strTakeLast = StringsKt.takeLast(maskedAccountNumber, 4)) != null) {
                str = strTakeLast;
            }
            string = context.getString(i10, bank, str);
        } else {
            string = null;
        }
        textView.setText(string);
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context contextRequireContext = getContext() != null ? requireContext() : getIvBankLogo().getContext();
        Intrinsics.checkNotNull(contextRequireContext);
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(contextRequireContext);
        VpaBankAccountDetail vpaBankAccountDetail3 = this.vpaDetail;
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, vpaBankAccountDetail3 != null ? vpaBankAccountDetail3.getBankLogoUrl() : null, null, 2, null).pwNLHN6(true).ivfTYNl(AAnYcst.AUTOMATIC).aB0u11(Integer.valueOf(R.drawable.ic_bank_default_icon)), getIvBankLogo(), null, 2, null);
        getCloseBtn().setOnClickListener(new View.OnClickListener() { // from class: fg.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
        UpiCheckStatusResponse upiCheckStatusResponse = this.checkStatusResponse;
        if (upiCheckStatusResponse == null || (txnStatus = upiCheckStatusResponse.getTxnStatus()) == null || !StringsKt.equals(txnStatus, "FAILURE", true)) {
            applyGenericErrorTitleAndMessage();
            return;
        }
        UpiCheckStatusResponse upiCheckStatusResponse2 = this.checkStatusResponse;
        if (upiCheckStatusResponse2 == null || (rc2 = upiCheckStatusResponse2.getRc()) == null) {
            return;
        }
        UPIErrorBottomSheetUtils.Companion companion = UPIErrorBottomSheetUtils.INSTANCE;
        if (companion.isWrongMpinResultCode(rc2)) {
            getUpiErrorAction().setOnClickListener(new View.OnClickListener() { // from class: fg.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UPIErrorBottomSheet.initView$lambda$10$lambda$9$lambda$5(this.njNibPNp, view);
                }
            });
            getBankInfoLayout().setVisibility(0);
            TextView upiErrorTitle = getUpiErrorTitle();
            Context context2 = getContext();
            upiErrorTitle.setText(context2 != null ? context2.getString(R.string.pg_wrong_upi_pin_entered) : null);
            TextView upiErrorSubtext = getUpiErrorSubtext();
            Context context3 = getContext();
            upiErrorSubtext.setText(context3 != null ? context3.getString(R.string.pg_please_use_the_correct_pin_and_try_again) : null);
            TextView upiErrorAction = getUpiErrorAction();
            Context context4 = getContext();
            upiErrorAction.setText(context4 != null ? context4.getString(R.string.pg_reset_upi_pin) : null);
            getUpiErrorNote().setVisibility(0);
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_WRONG_MPIN_BOTTOM_DISPLAYED, UpiUtils.getUpiGaPaymethodType(this.vpaDetail), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSetForEvent()), String.valueOf(CardEmiUtils.getTotalSavedCardCountForEvent()), "", "", MerchantBL.getMerchantInstance().getMid()));
            getRetryBtn().setOnClickListener(new View.OnClickListener() { // from class: fg.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UPIErrorBottomSheet.initView$lambda$10$lambda$9$lambda$6(this.njNibPNp, view);
                }
            });
            return;
        }
        if (!companion.isInsufficientBalanceResultCode(rc2)) {
            applyGenericErrorTitleAndMessage();
            return;
        }
        VpaBankAccountDetail vpaBankAccountDetail4 = this.vpaDetail;
        boolean zIsUpiCirclePaymentMode = companion.isUpiCirclePaymentMode(vpaBankAccountDetail4 != null ? vpaBankAccountDetail4.getPaymentMode() : null);
        if (zIsUpiCirclePaymentMode) {
            getUpiErrorAction().setOnClickListener(null);
        } else {
            getUpiErrorAction().setOnClickListener(new View.OnClickListener() { // from class: fg.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UPIErrorBottomSheet.initView$lambda$10$lambda$9$lambda$7(this.njNibPNp, view);
                }
            });
        }
        TextView upiErrorTitle2 = getUpiErrorTitle();
        Context context5 = getContext();
        upiErrorTitle2.setText(context5 != null ? context5.getString(R.string.pg_upi_insufficient_balance_title) : null);
        TextView upiErrorSubtext2 = getUpiErrorSubtext();
        Context context6 = getContext();
        upiErrorSubtext2.setText(context6 != null ? context6.getString(R.string.pg_upi_insufficient_balance_message) : null);
        if (zIsUpiCirclePaymentMode) {
            getBankInfoLayout().setVisibility(8);
            getUpiErrorAction().setVisibility(8);
        } else {
            getBankInfoLayout().setVisibility(0);
            getUpiErrorAction().setVisibility(0);
            TextView upiErrorAction2 = getUpiErrorAction();
            Context context7 = getContext();
            upiErrorAction2.setText(context7 != null ? context7.getString(R.string.pg_check_balance) : null);
        }
        TextView tvPaySecurely = getTvPaySecurely();
        Context context8 = getContext();
        tvPaySecurely.setText(context8 != null ? context8.getString(R.string.retry_using_other_option) : null);
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_INSUFFICIENT_BALANCE_BOTTOMSHEET_DISPLAYED, UpiUtils.getUpiGaPaymethodType(this.vpaDetail), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSetForEvent()), String.valueOf(CardEmiUtils.getTotalSavedCardCountForEvent()), getTransactionSlab(), "", MerchantBL.getMerchantInstance().getMid()));
        getRetryBtn().setOnClickListener(new View.OnClickListener() { // from class: fg.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UPIErrorBottomSheet.initView$lambda$10$lambda$9$lambda$8(this.njNibPNp, view);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public boolean isBottomSheetCancelable() {
        return false;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                this.vpaDetail = (VpaBankAccountDetail) arguments.getSerializable(ARG_VPA_DETAIL, VpaBankAccountDetail.class);
                this.checkStatusResponse = (UpiCheckStatusResponse) arguments.getSerializable(ARG_CHECK_STATUS_RESPONSE, UpiCheckStatusResponse.class);
            } else {
                this.vpaDetail = (VpaBankAccountDetail) arguments.getSerializable(ARG_VPA_DETAIL);
                this.checkStatusResponse = (UpiCheckStatusResponse) arguments.getSerializable(ARG_CHECK_STATUS_RESPONSE);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setBinding(WrongMpinBottomSheetBinding.inflate(inflater, container, false));
        setMView(getBinding().getRoot());
        return getMView();
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onError(int errorCode, String errorMsg, boolean showError) {
        TextView upiErrorAction = getUpiErrorAction();
        Context context = getContext();
        upiErrorAction.setText(context != null ? context.getString(R.string.pg_upi_fetch_balance_fail_msg) : null);
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onFetchBalanceSuccess(String availableBalance) {
        if (availableBalance == null) {
            TextView upiErrorAction = getUpiErrorAction();
            Context context = getContext();
            upiErrorAction.setText(context != null ? context.getString(R.string.pg_upi_fetch_balance_fail_msg) : null);
        } else {
            getUpiErrorAction().setText(UpiUtils.getUpiBalanceText(getContext(), UpiUtils.isCCUpi(this.vpaDetail), availableBalance));
            WrongPinListener wrongPinListener = this.wrongPinListener;
            if (wrongPinListener != null) {
                wrongPinListener.upiBalanceFetched(availableBalance);
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.KEY_INSUFFICIENT_CHECK_BALANCE_DISPLAYED, UpiUtils.getUpiGaPaymethodType(this.vpaDetail), String.valueOf(CardEmiUtils.countSavedUpiWithMpinSetForEvent()), String.valueOf(CardEmiUtils.getTotalSavedCardCountForEvent()), getTransactionSlab(), AnalyticsEventUtils.getTransactionAmountSlab(Double.parseDouble(availableBalance)), MerchantBL.getMerchantInstance().getMid()));
        }
    }

    public final void setAvailableBalance(double d10) {
        this.availableBalance = d10;
    }

    public final void setBankInfoLayout(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.bankInfoLayout = view;
    }

    public final void setBinding(WrongMpinBottomSheetBinding wrongMpinBottomSheetBinding) {
        Intrinsics.checkNotNullParameter(wrongMpinBottomSheetBinding, "<set-?>");
        this.binding = wrongMpinBottomSheetBinding;
    }

    public final void setCloseBtn(AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.closeBtn = appCompatImageView;
    }

    public final void setIvBankLogo(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.ivBankLogo = imageView;
    }

    public final void setRetryBtn(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.retryBtn = relativeLayout;
    }

    public final void setTvPaySecurely(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvPaySecurely = textView;
    }

    public final void setUpiErrorAction(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.upiErrorAction = textView;
    }

    public final void setUpiErrorNote(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.upiErrorNote = textView;
    }

    public final void setUpiErrorSubtext(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.upiErrorSubtext = textView;
    }

    public final void setUpiErrorTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.upiErrorTitle = textView;
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onRequestEnd() {
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onRequestStart() {
    }
}
