package net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.databinding.NativesdkPaymentsBankInfoBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PostpaidLocationListner;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel.PaytmPaymentsBankViewModel;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.walletOtp.IOTPEventDispatcher;
import net.one97.paytm.nativesdk.walletOtp.view.SubscriptionOtpBottomSheet;
import net.one97.paytm.nativesdk.widget.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaytmPaymentsBankView extends PGBaseView implements PaytmPaymentsBankListener, IOTPEventDispatcher, PostpaidLocationListner {
    private BroadcastReceiver broadcastReceiver;
    private boolean isLayoutManuallyClicked;
    private boolean isPostPaid;
    private boolean isValid;
    private ProceedButtonInfo mProceedButtonInfo;
    private PaymentModes paymentMode;
    private PaytmPaymentsBankViewModel paymentsBankViewModel;
    private NativesdkPaymentsBankInfoBinding paytmPaymentsBankInfoLytBinding;

    public PaytmPaymentsBankView(Context context, Instruments instruments, boolean z10) {
        super(instruments, context);
        this.isLayoutManuallyClicked = true;
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PaytmPaymentsBankView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent != null) {
                    if (SDKConstants.UNREGISTER_BROADCAST_PBP.equalsIgnoreCase(intent.getAction())) {
                        PaytmPaymentsBankView.this.unRegisterBroadcast();
                        return;
                    }
                    if (PaytmPaymentsBankView.this.paymentsBankViewModel != null && SDKConstants.REFRESH_PPB_POSTPAID_FILTER.equalsIgnoreCase(intent.getAction())) {
                        PaytmPaymentsBankView.this.paymentsBankViewModel.nextInstrumentOpenRequired = false;
                        PaytmPaymentsBankView.this.paymentsBankViewModel.updateBalanceAndErrorView();
                    } else {
                        if (PaytmPaymentsBankView.this.paymentsBankViewModel == null || !SDKConstants.EMI_REFRESH_FILTER.equalsIgnoreCase(intent.getAction())) {
                            return;
                        }
                        PaytmPaymentsBankView.this.paymentsBankViewModel.updateBalanceAndErrorView();
                    }
                }
            }
        };
        this.isValid = z10;
        registerBroadcast();
    }

    private void checkProceedButtonTextForPostpaid(String str) {
        if (!this.isPostPaid || TextUtils.isEmpty(str)) {
            return;
        }
        this.instrumentProceedButton.setProceedButtonTopText(str);
    }

    private void enableDisableView(boolean z10) {
        PaymentModes paymentModes;
        if (z10) {
            setDisabled(PaymentModeUtils.isPayModeDisabled(this.paymentMode));
            this.paytmPaymentsBankInfoLytBinding.txtPrimaryInfo.setAlpha(1.0f);
            this.paytmPaymentsBankInfoLytBinding.txtSecondaryInfo.setAlpha(1.0f);
            this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setAlpha(1.0f);
            this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon.setAlpha(1.0f);
            this.paymentsBankViewModel.setDisable(false);
        } else {
            setDisabled(true);
            this.paymentsBankViewModel.setDisable(true);
            this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setAlpha(0.4f);
            this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon.setAlpha(0.4f);
            if (this.paymentsBankViewModel != null && (paymentModes = this.paymentMode) != null && paymentModes.getOnboarding()) {
                this.paymentsBankViewModel.mictLinesVisibility.set(8);
                this.paymentsBankViewModel.paybackVisibility.set(8);
                this.paymentsBankViewModel.termVisibility.set(8);
            }
        }
        this.paymentsBankViewModel.updateProceedButtonState(!z10);
    }

    private SpannableString getTermsSpannableString(String str, String str2, final String str3) {
        this.paytmPaymentsBankInfoLytBinding.tvTerms.setMovementMethod(LinkMovementMethod.getInstance());
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return new SpannableString(str);
        }
        if (TextUtils.isEmpty(str)) {
            return new SpannableString(str2);
        }
        if (TextUtils.isEmpty(str2)) {
            return new SpannableString(str);
        }
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(str2);
        spannableString.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PaytmPaymentsBankView.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                PaytmPaymentsBankView.this.openTermsAndConditionBottomSheet(str3);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                textPaint.setColor(textPaint.linkColor);
                textPaint.setUnderlineText(false);
            }
        }, iIndexOf, str2.length() + iIndexOf, 33);
        spannableString.setSpan(new ForegroundColorSpan(SafeColors.color(this.context, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium)), iIndexOf, str2.length() + iIndexOf, 33);
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProceedButtonClicked$0(ProceedButtonInfo proceedButtonInfo, boolean z10) {
        if (z10) {
            this.paymentsBankViewModel.proceedClicked(proceedButtonInfo.getTransactionProcessor());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openTermsAndConditionBottomSheet(String str) {
        PostPaidTCBottomSheet postPaidTCBottomSheet = PostPaidTCBottomSheet.getInstance(str, false);
        UvR31Td uvR31TdRtsRj = ((AppCompatActivity) this.context).getSupportFragmentManager().rtsRj();
        uvR31TdRtsRj.oZ7qYn("tAndCSheet");
        postPaidTCBottomSheet.show(uvR31TdRtsRj, (String) null);
    }

    private String replaceTextMsg(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return "";
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str;
        }
        return TextUtils.isEmpty(str) ? str3 : str.replace(str2, str3);
    }

    private void setSelectedViewBold(Boolean bool) {
        if (this.isValid && DirectPaymentBL.getInstance().getSelectedInstrument() != null && DirectPaymentBL.getInstance().getSelectedInstrument().getPrimaryName().equalsIgnoreCase(PaymentModeUtils.getConfigurableDisplayName(this.context, this.paymentMode))) {
            this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setChecked(true);
            this.paymentsBankViewModel.setSelectedInstrument(false);
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
        } else {
            this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setChecked(false);
        }
        this.paymentsBankViewModel.setSelected(true);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(new Intent(SDKConstants.HIDE_LOADING_PG));
    }

    private Drawable setVectorForPreLollipop(int i10, Context context) {
        return context.getResources().getDrawable(i10, context.getTheme());
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void addOnBoardingData(CJRFetchBalanceResponse cJRFetchBalanceResponse) {
        if (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || cJRFetchBalanceResponse.getBody().getMictLinesRegional() == null) {
            this.paymentsBankViewModel.mictLinesVisibility.set(8);
            return;
        }
        this.paytmPaymentsBankInfoLytBinding.llMictLines.removeAllViews();
        for (int i10 = 0; i10 < cJRFetchBalanceResponse.getBody().getMictLinesRegional().size(); i10++) {
            TextView textView = (TextView) LayoutInflater.from(this.context).inflate(R.layout.item_mict_lines, (ViewGroup) this.paytmPaymentsBankInfoLytBinding.llMictLines, false);
            textView.setText(cJRFetchBalanceResponse.getBody().getMictLinesRegional().get(i10));
            this.paytmPaymentsBankInfoLytBinding.llMictLines.addView(textView);
        }
        this.paymentsBankViewModel.mictLinesVisibility.set(0);
        if (TextUtils.isEmpty(cJRFetchBalanceResponse.getBody().getDisplayMessageRegional())) {
            this.paymentsBankViewModel.paybackVisibility.set(8);
        } else {
            this.paymentsBankViewModel.paybackVisibility.set(0);
            this.paymentsBankViewModel.displayTextPostPaid.set(cJRFetchBalanceResponse.getBody().getDisplayMessageRegional());
        }
        this.paymentsBankViewModel.termVisibility.set(0);
        String string = this.context.getString(R.string.pg_native_terms_postpaid);
        if (cJRFetchBalanceResponse.getBody().getFullTnCDetails() == null || TextUtils.isEmpty(cJRFetchBalanceResponse.getBody().getFullTnCDetails().getLink())) {
            this.paymentsBankViewModel.termsNConditionPostPaid.set(new SpannableString(string));
        } else {
            this.paymentsBankViewModel.termsNConditionPostPaid.set(getTermsSpannableString(string, this.context.getString(R.string.pg_native_terms_n_condition), cJRFetchBalanceResponse.getBody().getFullTnCDetails().getLink()));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void closeCachierSheet() {
        this.instruments.closeCashierSheet();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        setSelected(false);
        deselectView();
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void deselectView() {
        this.paymentsBankViewModel.setSelected(false);
        this.paymentsBankViewModel.alreadyOpened = false;
        this.isDefaultSelect = false;
        this.paytmPaymentsBankInfoLytBinding.rbCardNumber.setChecked(false);
        this.paymentsBankViewModel.mictLinesVisibility.set(8);
        this.paymentsBankViewModel.paybackVisibility.set(8);
        this.paymentsBankViewModel.termVisibility.set(8);
        OfferPromoUtils.handlePromotionVisibility(this.paytmPaymentsBankInfoLytBinding.tvPromotion, 0, null);
        this.paymentsBankViewModel.fdVisibility.set(8);
        this.paymentsBankViewModel.consentErrorVisibility.set(8);
        this.paymentsBankViewModel.hidePostpaidLendingText();
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void disablePostPaid() {
        disableView(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.paymentsBankViewModel.updateProceedButtonState(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void disableView(boolean z10) {
        enableDisableView(!z10);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.paymentsBankViewModel.updateProceedButtonState(false);
    }

    public boolean geoLocationRequiredInFetchBalance() {
        return this.paymentsBankViewModel.geoLocationRequiredInFetchBalance(PaymentCalcUtils.getNetPayableAmountInDouble(this.paymentsBankViewModel.getTotalInstantDiscount(), this.paymentsBankViewModel.getInstrumentConvenienceFee()));
    }

    public PaytmBaseView getBankView(PaymentModes paymentModes, boolean z10) {
        NativesdkPaymentsBankInfoBinding nativesdkPaymentsBankInfoBinding = (NativesdkPaymentsBankInfoBinding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.nativesdk_payments_bank_info, null, false);
        this.paytmPaymentsBankInfoLytBinding = nativesdkPaymentsBankInfoBinding;
        nativesdkPaymentsBankInfoBinding.tvTnc.setMovementMethod(LinkMovementMethod.getInstance());
        this.paymentMode = paymentModes;
        this.isPostPaid = z10;
        PaytmPaymentsBankViewModel paytmPaymentsBankViewModel = new PaytmPaymentsBankViewModel(this.context, paymentModes, this, this.isValid, z10);
        this.paymentsBankViewModel = paytmPaymentsBankViewModel;
        this.paytmPaymentsBankInfoLytBinding.setBankViewModel(paytmPaymentsBankViewModel);
        this.paymentsBankViewModel.init();
        initializeChargesAndOfferDetailView(this.paytmPaymentsBankInfoLytBinding.llChangesAndOfferDetail, this.paymentsBankViewModel.getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView());
        if (PaymentModeUtils.isPayModeDisabled(paymentModes)) {
            enableDisableView(false);
        } else {
            enableDisableView(this.isValid);
        }
        setTSecondaryTextColor();
        this.view = this.paytmPaymentsBankInfoLytBinding.getRoot();
        if (!paymentModes.getOnboarding()) {
            this.paymentsBankViewModel.setPaySecurelyText();
        }
        if (paymentModes.getPayChannelOptions() != null && paymentModes.getPayChannelOptions().size() > 0) {
            if (!z10) {
                VVpVRy.zPJpxWz(this.context).pIeOLUO0(paymentModes.getPayChannelOptions().get(0).getBankLogoUrl()).zPJpxWz(Integer.valueOf(R.drawable.ic_paytm_payments_bank)).aB0u11(Integer.valueOf(R.drawable.ic_ppbl_logo)).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon);
            } else if (!TextUtils.isEmpty(paymentModes.getPayChannelOptions().get(0).getBankLogoUrl())) {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = VVpVRy.zPJpxWz(this.context).pIeOLUO0(paymentModes.getPayChannelOptions().get(0).getBankLogoUrl());
                int i10 = R.drawable.ic_paytm_postpaid_fgm;
                c1237MY3jRPIeOLUO0.zPJpxWz(Integer.valueOf(i10)).aB0u11(Integer.valueOf(i10)).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon);
            } else if (TextUtils.isEmpty(paymentModes.getPayChannelOptions().get(0).getIconUrl())) {
                this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon.setImageResource(R.drawable.ic_paytm_postpaid_fgm);
            } else {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO1 = VVpVRy.zPJpxWz(this.context).pIeOLUO0(paymentModes.getPayChannelOptions().get(0).getIconUrl());
                int i11 = R.drawable.ic_paytm_postpaid_fgm;
                c1237MY3jRPIeOLUO1.zPJpxWz(Integer.valueOf(i11)).aB0u11(Integer.valueOf(i11)).ivfTYNl(B7.AAnYcst.AUTOMATIC).oFBLnx7(this.paytmPaymentsBankInfoLytBinding.ivPaytmInstrumentIcon);
            }
        }
        if (this.paymentsBankViewModel.isLimitExhaust()) {
            disableView(true);
            this.paymentsBankViewModel.callBalanceAPI(paymentModes.getPaymentMode());
            this.paytmPaymentsBankInfoLytBinding.tvLimitExhaust.setVisibility(0);
        } else {
            this.paytmPaymentsBankInfoLytBinding.tvLimitExhaust.setVisibility(8);
        }
        if (z10) {
            checkProceedButtonTextForPostpaid(paymentModes.getPaymentText());
        }
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public Boolean getIsLayoutClickedManually() {
        return Boolean.valueOf(this.isLayoutManuallyClicked);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.paymentsBankViewModel.getVerifyResponseModel();
    }

    public void goForTransaction(String str) {
        if (this.paymentsBankViewModel.getTransactionProcessor() == null) {
            this.paymentsBankViewModel.setTransactionProcessor(new TransactionProcessor(this.context, this));
        }
        this.paymentsBankViewModel.goForTransaction(str);
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PostpaidLocationListner
    public void goforPostPaidTransaction() {
        if (this.paymentsBankViewModel.getTransactionProcessor() == null) {
            this.paymentsBankViewModel.setTransactionProcessor(new TransactionProcessor(this.context, this));
        }
        this.paymentsBankViewModel.goForPostPaidTransaction();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void hidePaymentProgressbar(View view) {
        super.hidePaymentProgressbar(view);
    }

    public boolean isBaseViewPostPaid() {
        return this.isPostPaid;
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void markViewSelected() {
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        super.onDestroy();
        if (this.context != null) {
            unRegisterBroadcast();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void onFetchBalance(Boolean bool) {
        setTSecondaryTextColor();
        setSelectedViewBold(bool);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onPause() {
        super.onPause();
        unRegisterBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(final ProceedButtonInfo proceedButtonInfo) {
        this.mProceedButtonInfo = proceedButtonInfo;
        if (this.paymentsBankViewModel.isPostpaid && DirectPaymentBL.getInstance().isSubsCriptionFlow() && !DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
            SubscriptionOtpBottomSheet subscriptionOtpBottomSheetNewInstance = SubscriptionOtpBottomSheet.newInstance(this);
            subscriptionOtpBottomSheetNewInstance.show(((AppCompatActivity) this.context).getSupportFragmentManager(), subscriptionOtpBottomSheetNewInstance.getTag());
        } else if (!isWalletReactivateFlowForAddNPay()) {
            this.paymentsBankViewModel.proceedClicked(proceedButtonInfo.getTransactionProcessor());
        } else {
            registerWalletEventFlux(new OnWalletReactivationInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.AAnYcst
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener
                public final void onStatusReceived(boolean z10) {
                    this.eszJ2B0a.lambda$onProceedButtonClicked$0(proceedButtonInfo, z10);
                }
            });
            openWallReactivationFlow();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onResume() {
        super.onResume();
        registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        PaymentModeUtils.updatePaymentOptionChangedHashmap(this, SDKConstants.GA_KEY_SAVED_CARDS);
        this.isLayoutManuallyClicked = false;
        this.isDefaultSelect = z10;
        this.paymentsBankViewModel.payMethodSelected(null);
        PaytmBaseView.isOnceClicked = true;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.paymentsBankViewModel.refreshLayout();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void registerBroadcast() {
        if (this.context == null || this.isRegistered) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.UNREGISTER_BROADCAST);
        intentFilter.addAction(SDKConstants.REFRESH_PPB_POSTPAID_FILTER);
        intentFilter.addAction(SDKConstants.EMI_REFRESH_FILTER);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(this.broadcastReceiver, intentFilter);
        super.registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setIsLayoutClickedManually(boolean z10) {
        this.isLayoutManuallyClicked = z10;
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setTSecondaryTextColor() {
        if (((String) this.paymentsBankViewModel.mSecondaryInformation.get()).equalsIgnoreCase(this.context.getString(R.string.pg_check_balance))) {
            this.paytmPaymentsBankInfoLytBinding.txtSecondaryInfo.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
            return;
        }
        this.paytmPaymentsBankInfoLytBinding.txtSecondaryInfo.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium));
        RoboTextView roboTextView = this.paytmPaymentsBankInfoLytBinding.txtSecondaryInfo;
        roboTextView.announceForAccessibility(roboTextView.getText());
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setViewDeselected() {
        OfferPromoUtils.handlePromotionVisibility(this.paytmPaymentsBankInfoLytBinding.tvPromotion, 0, null);
        setSelected(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void setViewSelected() {
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, this.isPostPaid ? SDKConstants.AI_KEY_POSTPAID : "PPBL", "YES"));
            if ("ADDANDPAY".equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_ADDANDPAY_CLICKED, this.isPostPaid ? SDKConstants.AI_KEY_POSTPAID : "PPBL"));
            }
        }
        OfferPromoUtils.handlePromotionVisibility(this.paytmPaymentsBankInfoLytBinding.tvPromotion, 0, null);
        setSelected(true);
    }

    public void setdata(Intent intent) {
        if (this.paymentsBankViewModel.getTransactionProcessor() == null) {
            this.paymentsBankViewModel.setTransactionProcessor(new TransactionProcessor(this.context, this));
        }
        String stringExtra = intent.getStringExtra(SDKConstants.LATITUDE);
        String stringExtra2 = intent.getStringExtra("long");
        if (Objects.equals(stringExtra, "") || Objects.equals(stringExtra2, "") || Objects.equals(stringExtra2, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || Objects.equals(stringExtra, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || stringExtra == null || stringExtra2 == null) {
            Context context = this.context;
            DialogUtility.showDialog(context, context.getString(R.string.pg_geolocation_capture_failure_msg), null);
            return;
        }
        DirectPaymentBL.getInstance().setLatitude(stringExtra);
        DirectPaymentBL.getInstance().setLongitude(stringExtra2);
        this.paymentsBankViewModel.goForTransaction("");
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_CAPTURE));
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_SUCCESS));
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void showAnimation() {
        checkForScrollTo(this.paytmPaymentsBankInfoLytBinding.getRoot());
        this.paytmPaymentsBankInfoLytBinding.cbTermsAndCondition.setChecked(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void showPaymentProgressbar(View view) {
        super.showPaymentProgressbar(view);
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void showPostpaidPaymentTextOnPayButton(String str) {
        checkProceedButtonTextForPostpaid(str);
    }

    @Override // net.one97.paytm.nativesdk.walletOtp.IOTPEventDispatcher
    public void subscriptionOtpValidated() {
        InstrumentProceedButton instrumentProceedButton = this.instrumentProceedButton;
        if (instrumentProceedButton != null) {
            instrumentProceedButton.getProceedButtonView().performClick();
        } else {
            this.paymentsBankViewModel.proceedClicked(this.mProceedButtonInfo.getTransactionProcessor());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void unRegisterBroadcast() {
        try {
            super.unRegisterBroadcast();
            Context context = this.context;
            if (context != null) {
                aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(this.broadcastReceiver);
            }
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public PostpaidLocationListner getPostpaidLocationListner() {
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener
    public void toggleProceed(boolean z10) {
    }
}
