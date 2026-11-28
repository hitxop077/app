package net.one97.paytm.nativesdk.orflow.transaction.savedvpa;

import B7.AAnYcst;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentManager;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.databinding.LayoutOrSavedVpaBinding;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.PayWithOtherInstrumentListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceView;
import net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.ViewType;
import net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView;
import net.one97.paytm.nativesdk.orflow.transaction.TransactionDialogListener;
import net.one97.paytm.nativesdk.orflow.transaction.fragment.DebitCardTransactionDialogViewModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.paytm.nativesdk.util.ImageLoaderHelper;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.storefront.utils.SFConstants;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B+\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u00109\u001a\u00020\u00012\b\u0010:\u001a\u0004\u0018\u00010;2\b\b\u0001\u0010\u001b\u001a\u00020\u001cJ\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020=H\u0016J\b\u0010?\u001a\u00020=H\u0016J\u0010\u0010@\u001a\u00020=2\u0006\u0010A\u001a\u00020\u000bH\u0016J\u001a\u0010B\u001a\u00020=2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010E\u001a\u00020\"H\u0016J\u0017\u0010F\u001a\u00020\u000b2\b\u0010G\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0002\u0010HJ\u0018\u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020\u000b2\b\u0010K\u001a\u0004\u0018\u000101J\u0012\u0010L\u001a\u00020=2\b\u0010M\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010N\u001a\u00020=2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016J\b\u0010Q\u001a\u00020=H\u0016J\b\u0010R\u001a\u00020=H\u0016J\b\u0010S\u001a\u00020=H\u0016J\b\u0010T\u001a\u00020=H\u0016J\u0019\u0010U\u001a\u0004\u0018\u0001012\b\u0010G\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0002\u0010VJ\u001a\u0010W\u001a\u00020=2\b\u0010G\u001a\u0004\u0018\u0001012\u0006\u0010K\u001a\u000201H\u0016J\u001a\u0010X\u001a\u00020=2\b\u0010Y\u001a\u0004\u0018\u0001012\u0006\u0010K\u001a\u000201H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0012\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020%X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010 ¨\u0006Z"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/transaction/savedvpa/BankOfferCommonPaymodeView;", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "Lnet/one97/paytm/nativesdk/orflow/transaction/BankOfferCardView;", "Lnet/one97/paytm/nativesdk/common/listeners/TransactionListener;", "Lnet/one97/paytm/nativesdk/orflow/transaction/savedvpa/CommonBottomsheetViewListener;", "Lnet/one97/paytm/nativesdk/orflow/customviews/upibalanceview/UpiBalanceViewInteractor;", "mContext", "Landroid/content/Context;", "instruments", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "isValid", "", "transactionDialogListener", "Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;ZLnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;)V", "getMContext", "()Landroid/content/Context;", "()Z", "getTransactionDialogListener", "()Lnet/one97/paytm/nativesdk/orflow/transaction/TransactionDialogListener;", "savedVpa", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "viewModel", "Lnet/one97/paytm/nativesdk/orflow/transaction/savedvpa/BankOfferCommonPaymodeViewModel;", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/LayoutOrSavedVpaBinding;", "viewType", "", "getViewType", "()I", "setViewType", "(I)V", "availableUpiBalance", "", "Ljava/lang/Double;", "transactionProcessingBottomSheet", "Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "debitCardViewModel", "Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/DebitCardTransactionDialogViewModel;", "getDebitCardViewModel", "()Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/DebitCardTransactionDialogViewModel;", "setDebitCardViewModel", "(Lnet/one97/paytm/nativesdk/orflow/transaction/fragment/DebitCardTransactionDialogViewModel;)V", "proceedClicked", "getProceedClicked", "setProceedClicked", "(Z)V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "iconVisibility", "getIconVisibility", "setIconVisibility", "getView", "paymentModes", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "onProgressStart", "", "onProgressStop", "closeView", "openAutoInstrument", "isDefaultSelection", "onProceedClick", SFConstants.VIEW, "Landroid/view/View;", "txnAmount", "checkForSufficientBalance", PayUtility.AVAILABLE_BALANCE, "(Ljava/lang/Double;)Z", "updateUpiPinState", "pinSet", HicDZW.KEY_ACC_REF_ID, "setTransactionDialogListener", "listener", "setPayWithOtherPayModeListener", "payWithOtherPayModeListener", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/listeners/PayWithOtherInstrumentListener;", "clearAllSelection", "selectedView", "updateCheckBalanceLayout", "hasSufficientBalance", "checkSufficientBalance", "(Ljava/lang/Double;)Ljava/lang/String;", "onBalanceFetched", "onBalanceFetchError", "errorMessage", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferCommonPaymodeView extends PaytmBaseView implements BankOfferCardView, TransactionListener, CommonBottomsheetViewListener, UpiBalanceViewInteractor {
    public static final int $stable = 8;
    private Double availableUpiBalance;
    private DebitCardTransactionDialogViewModel debitCardViewModel;
    private int iconVisibility;
    private final boolean isValid;
    private final Context mContext;
    private boolean proceedClicked;
    private VpaBankAccountDetail savedVpa;
    private String title;
    private final TransactionDialogListener transactionDialogListener;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet;
    private final LayoutOrSavedVpaBinding viewBinding;
    private BankOfferCommonPaymodeViewModel viewModel;
    private int viewType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankOfferCommonPaymodeView(Context mContext, Instruments instruments, boolean z10, TransactionDialogListener transactionDialogListener) {
        super(instruments);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.isValid = z10;
        this.transactionDialogListener = transactionDialogListener;
        this.viewType = -1;
        this.title = "";
        this.iconVisibility = 8;
        this.context = mContext;
        this.viewBinding = (LayoutOrSavedVpaBinding) W7Cnq5.oZ7qYn(LayoutInflater.from(mContext), R.layout.layout_or_saved_vpa, null, false);
    }

    private final boolean checkForSufficientBalance(Double availableBalance) {
        if (availableBalance == null) {
            return true;
        }
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        return availableBalance.doubleValue() >= (verticalFeeUtility.isPlatformFeeApplicable() ? AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()) + verticalFeeUtility.getPlatformFee() : AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()));
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor
    public String checkSufficientBalance(Double availableBalance) {
        if (checkForSufficientBalance(availableBalance)) {
            return null;
        }
        return this.context.getString(R.string.pg_native_insufficent_balance);
    }

    public final DebitCardTransactionDialogViewModel getDebitCardViewModel() {
        return this.debitCardViewModel;
    }

    public final int getIconVisibility() {
        return this.iconVisibility;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final boolean getProceedClicked() {
        return this.proceedClicked;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TransactionDialogListener getTransactionDialogListener() {
        return this.transactionDialogListener;
    }

    public final int getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: isValid, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor
    public void onBalanceFetchError(String errorMessage, String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        this.availableUpiBalance = null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.customviews.upibalanceview.UpiBalanceViewInteractor
    public void onBalanceFetched(String availableBalance, String accRefId) {
        TransactionDialogListener transactionDialogListener;
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        this.availableUpiBalance = Double.valueOf(AmountFormatUtils.parseDouble(availableBalance));
        this.viewBinding.upiBalanceInfoView.updateCheckBalanceLayout$nativesdk_release(Double.valueOf(AmountFormatUtils.parseDouble(availableBalance)));
        if (checkForSufficientBalance(this.availableUpiBalance) || (transactionDialogListener = this.transactionDialogListener) == null) {
            return;
        }
        transactionDialogListener.enableDisableProceedButton(false);
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public /* bridge */ /* synthetic */ void onProceedClick(View view, Double d10) {
        onProceedClick(view, d10.doubleValue());
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStart() {
        if (!(this.context instanceof AppCompatActivity)) {
            TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
            if (transactionDialogListener != null) {
                transactionDialogListener.showPaymentLoading();
            }
            showPaymentProgressbar(null);
            return;
        }
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = new TransactionProcessingBottomSheet();
        this.transactionProcessingBottomSheet = transactionProcessingBottomSheet;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        transactionProcessingBottomSheet.show(supportFragmentManager, TransactionProcessingBottomSheet.class.getSimpleName());
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStop() {
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheet;
        if (transactionProcessingBottomSheet != null) {
            if (transactionProcessingBottomSheet == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transactionProcessingBottomSheet");
                transactionProcessingBottomSheet = null;
            }
            transactionProcessingBottomSheet.dismissAllowingStateLoss();
            return;
        }
        TransactionDialogListener transactionDialogListener = this.transactionDialogListener;
        if (transactionDialogListener != null) {
            transactionDialogListener.hidePaymentLoading();
        }
        hidePaymentProgressbar(null);
    }

    public final void setDebitCardViewModel(DebitCardTransactionDialogViewModel debitCardTransactionDialogViewModel) {
        this.debitCardViewModel = debitCardTransactionDialogViewModel;
    }

    public final void setIconVisibility(int i10) {
        this.iconVisibility = i10;
    }

    public final void setProceedClicked(boolean z10) {
        this.proceedClicked = z10;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setViewType(int i10) {
        this.viewType = i10;
    }

    public final void updateUpiPinState(boolean pinSet, String accRefId) {
        DebitCardTransactionDialogViewModel debitCardTransactionDialogViewModel;
        if (this.viewType != 3 || this.savedVpa == null) {
            return;
        }
        if (!pinSet || !ExtensionsKt.isNotNullNotBlank(accRefId)) {
            this.viewBinding.upiBalanceInfoView.setInitialView(this.mContext, this.savedVpa, this);
            return;
        }
        VpaBankAccountDetail vpaBankAccountDetail = this.savedVpa;
        if (vpaBankAccountDetail != null) {
            vpaBankAccountDetail.setMpinSet("Y");
        }
        this.viewBinding.upiBalanceInfoView.setInitialView(this.mContext, this.savedVpa, this);
        if (!this.proceedClicked || (debitCardTransactionDialogViewModel = this.debitCardViewModel) == null) {
            return;
        }
        Context context = this.context;
        debitCardTransactionDialogViewModel.startUpiPush(context, this.savedVpa, null, null, false, new TransactionProcessor(context, this));
    }

    public final PaytmBaseView getView(BaseDataModel paymentModes, @ViewType int viewType) {
        String bankCode;
        Body body;
        this.viewType = viewType;
        String str = "";
        String iconBaseUrl = null;
        if (viewType != 1) {
            if (viewType == 3) {
                Intrinsics.checkNotNull(paymentModes, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                VpaBankAccountDetail vpaBankAccountDetail = (VpaBankAccountDetail) paymentModes;
                this.savedVpa = vpaBankAccountDetail;
                if (vpaBankAccountDetail != null) {
                    Context context = this.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    String titleForSavedVpa = UpiUtils.getTitleForSavedVpa(context, vpaBankAccountDetail);
                    this.title = titleForSavedVpa;
                    TextView textView = this.viewBinding.tvSavedCardTitle;
                    String maskedAccountNumber = vpaBankAccountDetail.getMaskedAccountNumber();
                    if (maskedAccountNumber != null) {
                        String maskedAccountNumber2 = vpaBankAccountDetail.getMaskedAccountNumber();
                        String strSubstring = maskedAccountNumber.substring((maskedAccountNumber2 != null ? maskedAccountNumber2.length() : 0) - 4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (strSubstring != null) {
                            str = strSubstring;
                        }
                    }
                    textView.setContentDescription(SDKUtility.wordInAString(titleForSavedVpa, str));
                    if (UpiUtils.isCCUpi(vpaBankAccountDetail)) {
                        boolean z10 = GTMLoader.getBoolean(lkIInf.GZy, true);
                        String str2 = Intrinsics.areEqual(MerchantBL.getMerchantInstance().getMerchantType().name(), "P") ? NativeSdkGtmLoader.CC_UPI_CARD_LOGO_PPSL : NativeSdkGtmLoader.CC_UPI_CARD_LOGO;
                        if (z10) {
                            ImageView icUpiCCLogo = this.viewBinding.icUpiCCLogo;
                            Intrinsics.checkNotNullExpressionValue(icUpiCCLogo, "icUpiCCLogo");
                            ExtensionsKt.visible(icUpiCCLogo);
                            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                            Context context2 = this.context;
                            Intrinsics.checkNotNullExpressionValue(context2, "context");
                            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2), str2, null, 2, null).pwNLHN6(true).ivfTYNl(AAnYcst.AUTOMATIC), this.viewBinding.icUpiCCLogo, null, 2, null);
                        } else {
                            ImageView icUpiCCLogo2 = this.viewBinding.icUpiCCLogo;
                            Intrinsics.checkNotNullExpressionValue(icUpiCCLogo2, "icUpiCCLogo");
                            ExtensionsKt.visible(icUpiCCLogo2);
                        }
                        this.viewBinding.tvBankNameUpi.setText(ExtensionsKt.getSafeString(vpaBankAccountDetail.getBankRegional(), vpaBankAccountDetail.getBank()));
                    } else {
                        this.iconVisibility = 0;
                        ImageView icUpiCCLogo3 = this.viewBinding.icUpiCCLogo;
                        Intrinsics.checkNotNullExpressionValue(icUpiCCLogo3, "icUpiCCLogo");
                        ExtensionsKt.gone(icUpiCCLogo3);
                    }
                    ImageLoaderHelper.Companion companion = ImageLoaderHelper.INSTANCE;
                    Context context3 = this.context;
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    companion.with(context3).load(vpaBankAccountDetail.getBankLogoUrl()).error(NetworkUrlUtils.generateUrlForSavedInstruments(vpaBankAccountDetail.getPgBankCode())).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).cacheType(AAnYcst.AUTOMATIC).into(this.viewBinding.ivBankLogo);
                }
                this.viewBinding.upiBalanceInfoView.setVisibility(0);
                this.viewBinding.upiBalanceInfoView.setInitialView(this.mContext, this.savedVpa, this);
            } else if (viewType != 4) {
                LogUtility.d("OR FLOW", "This view type is not supported in " + Reflection.getOrCreateKotlinClass(BankOfferCommonPaymodeView.class) + ". Only Netbanking, Saved VPA and NewVPA is supported.");
            } else {
                PromoPayOptionAdapterParam selectedPaymentInstrument = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
                if (selectedPaymentInstrument != null && ExtensionsKt.isNotNullNotBlank(selectedPaymentInstrument.getUpiAddress())) {
                    this.title = selectedPaymentInstrument.getUpiAddress();
                    this.iconVisibility = 0;
                }
            }
        } else if (paymentModes instanceof PayChannelOptions) {
            PayChannelOptions payChannelOptions = (PayChannelOptions) paymentModes;
            this.title = payChannelOptions.getChannelNameRegional() + " Net Banking";
            String iconUrl = payChannelOptions.getIconUrl();
            if (iconUrl != null) {
                CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
                if (cjPayMethodResponse != null && (body = cjPayMethodResponse.getBody()) != null) {
                    iconBaseUrl = body.getIconBaseUrl();
                }
                String str3 = iconBaseUrl + iconUrl;
                ImageLoaderHelper.Companion companion2 = ImageLoaderHelper.INSTANCE;
                Context context4 = this.context;
                Intrinsics.checkNotNullExpressionValue(context4, "context");
                ImageLoaderHelper imageLoaderHelperLoad = companion2.with(context4).load(str3);
                BankData bankData = payChannelOptions.getBankData();
                if (bankData != null && (bankCode = bankData.getBankCode()) != null) {
                    str = bankCode;
                }
                imageLoaderHelperLoad.error(NetworkUrlUtils.generateUrlForSavedInstruments(str)).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).cacheType(AAnYcst.AUTOMATIC).into(this.viewBinding.ivBankLogo);
            }
            this.iconVisibility = 8;
        }
        this.view = this.viewBinding.getRoot();
        Context context5 = this.context;
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel = new BankOfferCommonPaymodeViewModel(context5, viewType, this.title, this.iconVisibility, this);
        this.viewModel = bankOfferCommonPaymodeViewModel;
        this.viewBinding.setViewModel(bankOfferCommonPaymodeViewModel);
        BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel2 = this.viewModel;
        if (bankOfferCommonPaymodeViewModel2 != null) {
            bankOfferCommonPaymodeViewModel2.initViewModel();
        }
        return this;
    }

    public void onProceedClick(View view, double txnAmount) {
        int i10 = this.viewType;
        if (i10 == 1) {
            BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel = this.viewModel;
            if (bankOfferCommonPaymodeViewModel != null) {
                bankOfferCommonPaymodeViewModel.goForNetBankingTransaction(this.context, view, this);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel2 = this.viewModel;
                if (bankOfferCommonPaymodeViewModel2 != null) {
                    bankOfferCommonPaymodeViewModel2.goForTransactionNewVpa(view, this);
                    return;
                }
                return;
            }
            LogUtility.d("OR FLOW", "This view type is not supported in " + Reflection.getOrCreateKotlinClass(BankOfferCommonPaymodeView.class) + ". Only Netbanking, Saved VPA and NewVPA is supported.");
            return;
        }
        if (!checkForSufficientBalance(this.availableUpiBalance)) {
            UpiBalanceView upiBalanceView = this.viewBinding.upiBalanceInfoView;
            String string = this.context.getString(R.string.pg_native_insufficent_balance);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            upiBalanceView.forceShowError(string);
            return;
        }
        VpaBankAccountDetail vpaBankAccountDetail = this.savedVpa;
        if (vpaBankAccountDetail != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            if (!DeviceInfoUtils.isPaytmApp(context)) {
                BankOfferCommonPaymodeViewModel bankOfferCommonPaymodeViewModel3 = this.viewModel;
                if (bankOfferCommonPaymodeViewModel3 != null) {
                    bankOfferCommonPaymodeViewModel3.makeUpiCollectRequest(this.context, vpaBankAccountDetail.getName(), view, this);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(vpaBankAccountDetail.getMpinSet(), "Y")) {
                this.proceedClicked = true;
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                UpiUtils.setUpiMPin(context2, vpaBankAccountDetail);
                return;
            }
            DebitCardTransactionDialogViewModel debitCardTransactionDialogViewModel = this.debitCardViewModel;
            if (debitCardTransactionDialogViewModel != null) {
                Context context3 = this.context;
                debitCardTransactionDialogViewModel.startUpiPush(context3, vpaBankAccountDetail, null, null, false, new TransactionProcessor(context3, this));
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void clearAllSelection() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void hasSufficientBalance() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void selectedView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.SetOnUpiPushListener
    public void updateCheckBalanceLayout() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setPayWithOtherPayModeListener(PayWithOtherInstrumentListener payWithOtherPayModeListener) {
    }

    @Override // net.one97.paytm.nativesdk.orflow.transaction.BankOfferCardView
    public void setTransactionDialogListener(TransactionDialogListener listener) {
    }
}
