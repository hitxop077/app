package net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel;

import Kc.AAnYcst;
import Oa.zP.COsHXoE;
import aedbszp.MY3jR;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.android.volley.VolleyError;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import kotlin.text.Typography;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LocationInfoRequest;
import net.one97.paytm.nativesdk.Utils.LocationUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.SuperCashHelper;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SelectedInstrument;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.UIModel.FDUIModel;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PostpaidLocationListner;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaytmPaymentsBankViewModel extends BaseViewModel {
    private char DOT;
    public boolean alreadyOpened;
    public JQAVH amount;
    public ObservableInt amountVisibility;
    private boolean balanceApiHit;
    public ObservableInt balanceTxtVisiblity;
    private boolean checkBalanceDone;
    public ObservableInt consentErrorVisibility;
    public JQAVH disableMessage;
    public ObservableInt disableMessageVisibility;
    public JQAVH displayTextPostPaid;
    public ObservableInt errorMsgVisibility;
    public JQAVH errorPostPaid;
    private Double fdAmountRequired;
    private double fdBalance;
    public JQAVH fdConsentText;
    public ObservableInt fdVisibility;
    public ObservableInt fetchBalanceMsgVisiblity;
    private CJRFetchBalanceResponse fetchBalanceResponse;
    public JQAVH insufficuentAmountError;
    private Boolean isAmountSufficent;
    private boolean isLocationPermissionAvailable;
    private Boolean isPasscodeRequired;
    public boolean isPostpaid;
    private boolean isPostpaidInActive;
    private boolean isTermsChecked;
    private Boolean isTnCClicked;
    private boolean isValid;
    public JQAVH lenderText;
    public ObservableInt lenderTextVisibility;
    private Context mContext;
    public JQAVH mFDInformation;
    public JQAVH mPrimaryInformation;
    public JQAVH mSecondaryInformation;
    public ObservableInt mictLinesVisibility;
    public boolean nextInstrumentOpenRequired;
    public ObservableInt paybackVisibility;
    private PaymentModes paymentModes;
    private PaytmPaymentsBankListener paymentsBankListener;
    private String ppbBalance;
    public ObservableBoolean radioChecked;
    public ObservableInt termVisibility;
    public JQAVH termsNConditionPostPaid;
    private TransactionProcessor transactionProcessor;

    public PaytmPaymentsBankViewModel(Context context, PaymentModes paymentModes, PaytmPaymentsBankListener paytmPaymentsBankListener, boolean z10, boolean z11) {
        super(context, paytmPaymentsBankListener);
        this.mPrimaryInformation = new JQAVH();
        this.mSecondaryInformation = new JQAVH();
        this.mFDInformation = new JQAVH();
        this.fdVisibility = new ObservableInt(8);
        this.insufficuentAmountError = new JQAVH();
        this.amount = new JQAVH("");
        this.amountVisibility = new ObservableInt(8);
        this.mictLinesVisibility = new ObservableInt(8);
        this.paybackVisibility = new ObservableInt(8);
        this.termVisibility = new ObservableInt(8);
        this.displayTextPostPaid = new JQAVH();
        this.termsNConditionPostPaid = new JQAVH();
        this.fdConsentText = new JQAVH();
        this.errorMsgVisibility = new ObservableInt(8);
        this.errorPostPaid = new JQAVH();
        this.isTnCClicked = Boolean.FALSE;
        this.fetchBalanceMsgVisiblity = new ObservableInt();
        this.balanceTxtVisiblity = new ObservableInt();
        this.radioChecked = new ObservableBoolean(false);
        this.lenderTextVisibility = new ObservableInt(8);
        this.lenderText = new JQAVH("");
        this.checkBalanceDone = false;
        this.isTermsChecked = true;
        this.isPostpaid = true;
        this.nextInstrumentOpenRequired = true;
        this.ppbBalance = "";
        this.fdAmountRequired = Double.valueOf(0.0d);
        this.isPostpaidInActive = false;
        this.isLocationPermissionAvailable = false;
        this.disableMessageVisibility = new ObservableInt(8);
        this.consentErrorVisibility = new ObservableInt(8);
        this.disableMessage = new JQAVH();
        this.DOT = Typography.bullet;
        this.isPostpaid = z11;
        this.mContext = context;
        this.paymentModes = paymentModes;
        this.paymentsBankListener = paytmPaymentsBankListener;
        this.isValid = z10;
    }

    private boolean checkIfAmountSufficient() {
        boolean zIsPayableAmountGreaterThanOwnedMoney = false;
        BalanceInfo balanceInfo = this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo();
        if (balanceInfo != null && balanceInfo.getAccountBalance() != null) {
            zIsPayableAmountGreaterThanOwnedMoney = isPayableAmountGreaterThanOwnedMoney(balanceInfo.getAccountBalance().getValue());
            if (!zIsPayableAmountGreaterThanOwnedMoney && balanceInfo.getRedemptionAllowed().booleanValue()) {
                return getAmountSufficientWithFD().booleanValue();
            }
            this.fdVisibility.set(8);
        }
        return zIsPayableAmountGreaterThanOwnedMoney;
    }

    private void checkOverflow() {
        BalanceInfo balanceInfo;
        if (!ConvenienceFeeController.getInstance().isConvenienceFeeEnabled() || (balanceInfo = this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo()) == null || balanceInfo.getAccountBalance() == null) {
            return;
        }
        if (!ConvenienceFeeController.getInstance().checkConvenienceFeeOverFlow(getPaymentMode(), AmountFormatUtils.parseDouble(balanceInfo.getAccountBalance().getValue()) + this.fdBalance, getUpdatedPaymentIntent())) {
            checkIfAmountSufficient();
        } else {
            this.isAmountSufficent = Boolean.FALSE;
            handleConvFeeOverflowScenario();
        }
    }

    private void checkPostpaidLendingTexts() {
        if (TextUtils.isEmpty(this.paymentModes.getPpLendingText())) {
            showPostpaidLendingText();
        }
        if (TextUtils.isEmpty(this.paymentModes.getPaymentText())) {
            this.paymentsBankListener.showPostpaidPaymentTextOnPayButton((this.fetchBalanceResponse.getBody() == null || TextUtils.isEmpty(this.fetchBalanceResponse.getBody().getPaymentText())) ? null : this.fetchBalanceResponse.getBody().getPaymentText());
        }
    }

    private boolean deviceBindingStatusInFromFetchBalance(double d10) {
        CJRFetchBalanceResponse cJRFetchBalanceResponse = this.fetchBalanceResponse;
        if (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || this.fetchBalanceResponse.getBody().getDeviceBinding() == null) {
            return false;
        }
        return PaymentModeUtils.getDeviceBindingRequiredStatus(this.fetchBalanceResponse.getBody().getDeviceBinding(), d10);
    }

    private void disablePostpaidAndShowErrorMessage(String str) {
        this.errorPostPaid.set(str);
        this.errorMsgVisibility.set(0);
        this.paymentsBankListener.disablePostPaid();
        this.paymentsBankListener.setTSecondaryTextColor();
        this.isPostpaidInActive = true;
        this.nextInstrumentOpenRequired = true;
        deselectView();
        openNextInstrument();
        this.balanceApiHit = true;
        if (this.alreadyOpened) {
            setSelectedInstrument(true);
        }
        this.checkBalanceDone = true;
    }

    private void doOnAmountNotSufficient() {
        if (this.checkBalanceDone) {
            Boolean boolValueOf = Boolean.valueOf(checkIfAmountSufficient());
            this.isAmountSufficent = boolValueOf;
            if (boolValueOf.booleanValue()) {
                return;
            }
            this.paymentsBankListener.disableView(true);
            deselectView();
            openNextInstrument();
            this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
        }
    }

    private Boolean getAmountSufficientWithFD() {
        BalanceInfo balanceInfo = this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo();
        if (balanceInfo == null || balanceInfo.getAccountBalance() == null) {
            return Boolean.FALSE;
        }
        boolean zIsPayableAmountGreaterThanOwnedMoney = isPayableAmountGreaterThanOwnedMoney(Double.toString(AmountFormatUtils.parseDouble(balanceInfo.getAccountBalance().getValue()) + balanceInfo.getRedeemableInvestmentBalance()));
        if (zIsPayableAmountGreaterThanOwnedMoney) {
            if (this.isSelected) {
                this.fdVisibility.set(0);
            }
            setFDAmount();
            setConsentText();
        }
        return Boolean.valueOf(zIsPayableAmountGreaterThanOwnedMoney);
    }

    private String getAuthToken() {
        CJRFetchBalanceResponse cJRFetchBalanceResponse = this.fetchBalanceResponse;
        return (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || this.fetchBalanceResponse.getBody().getTwoFAConfig() == null || this.fetchBalanceResponse.getBody().getTwoFAConfig().getAuthToken() == null) ? "" : this.fetchBalanceResponse.getBody().getTwoFAConfig().getAuthToken();
    }

    private FDUIModel getFDUIModel() {
        if (this.fdVisibility.get() != 0) {
            return null;
        }
        FDUIModel fDUIModel = new FDUIModel();
        ArrayList arrayList = new ArrayList();
        FDUIModel.WidgetRowItem widgetRowItem = new FDUIModel.WidgetRowItem();
        widgetRowItem.setImage(Integer.valueOf(R.drawable.ic_ppbl_logo));
        StringBuilder sb2 = new StringBuilder();
        Context context = this.mContext;
        int i10 = R.string.pg_rupee_symbol;
        sb2.append(context.getString(i10));
        sb2.append(this.ppbBalance);
        widgetRowItem.setRightText(sb2.toString());
        widgetRowItem.setLeftTitle((String) this.mPrimaryInformation.get());
        Context context2 = this.mContext;
        int i11 = R.string.pg_upi_wallet_balance;
        widgetRowItem.setLeftSubTitle(context2.getString(i11, this.ppbBalance));
        arrayList.add(widgetRowItem);
        FDUIModel.WidgetRowItem widgetRowItem2 = new FDUIModel.WidgetRowItem();
        widgetRowItem2.setImage(Integer.valueOf(R.drawable.indb_bank_logo));
        widgetRowItem2.setRightText(this.mContext.getString(i10) + this.fdAmountRequired.toString());
        widgetRowItem2.setLeftTitle(this.mContext.getString(R.string.pg_amount_from_fd));
        widgetRowItem2.setLeftSubTitle(this.mContext.getString(R.string.pg_with_indusind_bank) + this.mContext.getString(i11, AmountFormatUtils.priceToString(Double.valueOf(this.fdBalance))));
        arrayList.add(widgetRowItem2);
        FDUIModel.WidgetFooterItem widgetFooterItem = new FDUIModel.WidgetFooterItem();
        widgetFooterItem.setLeftText(this.mContext.getString(R.string.pg_amount_to_be_paid));
        widgetFooterItem.setRightText(this.mContext.getString(i10) + PaymentCalcUtils.getNetPayableAmount(getTotalInstantDiscount(), getInstrumentConvenienceFee()));
        fDUIModel.setRowList(arrayList);
        fDUIModel.setFooterItem(widgetFooterItem);
        return fDUIModel;
    }

    private String getPaymentMode() {
        return (this.isPostpaid ? PayMethodType.PAYTM_DIGITAL_CREDIT : PayMethodType.PPBL).name();
    }

    private void handleConvFeeOverflowScenario() {
        this.paymentsBankListener.disableView(true);
        this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
        this.nextInstrumentOpenRequired = true;
        deselectView();
        openNextInstrument();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFetchBalanceError(VolleyError volleyError) {
        this.paymentsBankListener.enableProceedButton();
        this.fetchBalanceMsgVisiblity.set(8);
        this.balanceTxtVisiblity.set(0);
        deselectView();
        this.nextInstrumentOpenRequired = true;
        openNextInstrument();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFetchBalanceResponse(CJRFetchBalanceResponse cJRFetchBalanceResponse) {
        if (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || cJRFetchBalanceResponse.getBody().getBalanceInfo() == null) {
            this.balanceApiHit = true;
            this.fetchBalanceMsgVisiblity.set(8);
            this.balanceTxtVisiblity.set(8);
            this.fdVisibility.set(8);
            this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_balance_fetch_error));
            deselectView();
            this.nextInstrumentOpenRequired = true;
            openNextInstrument();
            return;
        }
        this.fetchBalanceMsgVisiblity.set(8);
        this.balanceTxtVisiblity.set(0);
        this.ppbBalance = cJRFetchBalanceResponse.getBody().getBalanceInfo().getValue();
        this.fdBalance = cJRFetchBalanceResponse.getBody().getRedeemableInvestmentBalance();
        String currencyRegional = cJRFetchBalanceResponse.getBody().getBalanceInfo().getCurrencyRegional();
        if (cJRFetchBalanceResponse.getBody().getPasscodeRequired() != null) {
            this.isPasscodeRequired = cJRFetchBalanceResponse.getBody().getPasscodeRequired();
        }
        BalanceInfo balanceInfo = new BalanceInfo();
        balanceInfo.setRedeemableInvestmentBalance(this.fdBalance);
        balanceInfo.setRedemptionAllowed(cJRFetchBalanceResponse.getBody().getRedemptionAllowed());
        balanceInfo.setPartnerBankBalances(cJRFetchBalanceResponse.getBody().getPartnerBankBalances());
        balanceInfo.setInvestmentTnCUrl(cJRFetchBalanceResponse.getBody().getInvestmentTnCUrl());
        AccountBalance accountBalance = new AccountBalance();
        accountBalance.setValue(this.ppbBalance);
        accountBalance.setCurrency(currencyRegional);
        balanceInfo.setAccountBalance(accountBalance);
        this.fetchBalanceResponse = cJRFetchBalanceResponse;
        this.paymentModes.getPayChannelOptions().get(0).setBalanceInfo(balanceInfo);
        if (this.isPostpaid) {
            this.mSecondaryInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_balance_postpaid, AmountFormatUtils.priceWithDecimal(this.ppbBalance))).toString());
            checkPostpaidLendingTexts();
        } else {
            this.mSecondaryInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_balance_ppbl, AmountFormatUtils.priceWithDecimal(this.ppbBalance))).toString());
        }
        this.paymentsBankListener.setTSecondaryTextColor();
        setFDAmount();
        if (!cJRFetchBalanceResponse.getBody().isEnable() && this.isPostpaid) {
            this.isAmountSufficent = Boolean.FALSE;
            disablePostpaidAndShowErrorMessage(cJRFetchBalanceResponse.getBody().getInfoButtonMessage());
            return;
        }
        if (!TextUtils.isEmpty(cJRFetchBalanceResponse.getBody().getDisplayMessage()) && this.isPostpaid) {
            disablePostpaidAndShowErrorMessage(cJRFetchBalanceResponse.getBody().getDisplayMessage());
            return;
        }
        updateBalance();
        if (!this.isPostpaid) {
            fetchChargesAndOffer();
        } else if (this.isAmountSufficent.booleanValue()) {
            fetchChargesAndOffer();
        }
    }

    private boolean isOfferApplicable() {
        if (this.isPostpaid || !DirectPaymentBL.getInstance().isBankOffersAvailable()) {
            return this.isPostpaid && SuperCashHelper.INSTANCE.isOfferApplicable(getPayMethod());
        }
        return true;
    }

    private boolean isPayableAmountGreaterThanOwnedMoney(String str) {
        return getTotalInstantDiscount() > 0.0d ? PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(str, getTotalInstantDiscount(), isHybridCase(), getInstrumentConvenienceFee(), VerticalFeeUtility.INSTANCE.getPlatformFee()) : PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(str, isHybridCase(), getInstrumentConvenienceFee(), VerticalFeeUtility.INSTANCE.getPlatformFee());
    }

    private void onInsufficientBalanceSelectNextInstrument() {
        this.paymentsBankListener.disableView(true);
        this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
        this.nextInstrumentOpenRequired = true;
        deselectView();
        openNextInstrument();
    }

    private boolean securityShieldStatusInFetchBalance(double d10) {
        CJRFetchBalanceResponse cJRFetchBalanceResponse = this.fetchBalanceResponse;
        if (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || this.fetchBalanceResponse.getBody().getTwoFAConfig() == null || this.fetchBalanceResponse.getBody().getTwoFAConfig().getSecurityShield() == null) {
            return false;
        }
        return PaymentModeUtils.getSecurityShieldRequiredStatus(this.fetchBalanceResponse.getBody().getTwoFAConfig().getSecurityShield(), d10);
    }

    private void sendSelectGAEvent() {
        if (DirectPaymentBL.getInstance().isOpeningAuto()) {
            return;
        }
        this.paymentModes.getOnboarding();
        Boolean bool = this.isAmountSufficent;
        if (bool != null) {
            bool.booleanValue();
        }
        PaymentCalcUtils.isHybridCase();
    }

    private void setAmountIfNeeded() {
        this.amountVisibility.set(8);
    }

    private void setConsentText() {
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes == null || paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() == 0) {
            return;
        }
        this.fdAmountRequired = Double.valueOf(PaymentCalcUtils.getAmountRequiredFromFD(AmountFormatUtils.parseDouble(this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue()), isHybridCase(), getInstrumentConvenienceFee(), getTotalInstantDiscount()));
        StyleSpan styleSpan = new StyleSpan(1);
        StringBuilder sb2 = new StringBuilder();
        Context context = this.mContext;
        int i10 = R.string.pg_nativesdk_fdConsentText_new_string1;
        sb2.append(context.getString(i10));
        sb2.append(" ");
        sb2.append(this.mContext.getString(R.string.pg_nativesdk_fdConsentText_new_string2, AmountFormatUtils.priceWithDecimal(this.fdAmountRequired.doubleValue())));
        sb2.append(" ");
        Context context2 = this.mContext;
        int i11 = R.string.pg_nativesdk_fdConsentText_new_string3;
        sb2.append(context2.getString(i11));
        SpannableString spannableString = new SpannableString(sb2.toString());
        if (!TextUtils.isEmpty(this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getInvestmentTnCUrl())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append((Object) spannableString);
            sb3.append(" ");
            Resources resources = this.mContext.getResources();
            int i12 = R.string.pg_nativesdk_tnc_new;
            sb3.append(resources.getString(i12));
            SpannableString spannableString2 = new SpannableString(sb3.toString());
            spannableString2.setSpan(styleSpan, spannableString2.length() - this.mContext.getResources().getString(i12).length(), spannableString2.length(), 33);
            spannableString2.setSpan(new ClickableSpan() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel.PaytmPaymentsBankViewModel.3
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    if (PaytmPaymentsBankViewModel.this.isTnCClicked.booleanValue()) {
                        return;
                    }
                    PaytmPaymentsBankViewModel.this.isTnCClicked = Boolean.TRUE;
                    H5BottomSheet h5BottomSheet = new H5BottomSheet(new H5BottomSheet.OnCloseListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel.PaytmPaymentsBankViewModel.3.1
                        @Override // net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.H5BottomSheet.OnCloseListener
                        public void onClosed() {
                            PaytmPaymentsBankViewModel.this.isTnCClicked = Boolean.FALSE;
                        }
                    });
                    Bundle bundle = new Bundle();
                    bundle.putString(SDKConstants.WEB_VIEW_URL, PaytmPaymentsBankViewModel.this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getInvestmentTnCUrl());
                    h5BottomSheet.setArguments(bundle);
                    h5BottomSheet.show(((AppCompatActivity) PaytmPaymentsBankViewModel.this.mContext).getSupportFragmentManager(), "tAndCSheet");
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                    textPaint.setColor(SafeColors.color(PaytmPaymentsBankViewModel.this.mContext, AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium));
                }
            }, spannableString2.length() - this.mContext.getResources().getString(i12).length(), spannableString2.length(), 33);
            spannableString = spannableString2;
        }
        spannableString.setSpan(styleSpan, this.mContext.getString(i10).length(), ((spannableString.length() - this.mContext.getString(R.string.pg_nativesdk_tnc_new).length()) - this.mContext.getString(i11).length()) - 1, 33);
        this.fdConsentText.set(spannableString);
    }

    private void setDisableText(PaymentModes paymentModes) {
        this.disableMessageVisibility.set(0);
        this.disableMessage.set(this.mContext.getString(R.string.pg_disable_paymode_error_message));
        this.paymentsBankListener.disableView(true);
    }

    private void setFDAmount() {
        if (this.fdVisibility.get() == 0) {
            if (this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getPartnerBankBalances() == null || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getPartnerBankBalances().size() != 1) {
                this.mFDInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_fdbalance, AmountFormatUtils.priceWithDecimal(this.fdBalance))).toString());
            } else {
                this.mFDInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_fdbalance_indusind_new, AmountFormatUtils.priceWithDecimal(this.fdBalance))).toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPostpaidLendingText() {
        String ppLendingText;
        if (this.isPostpaid) {
            PaymentModes paymentModes = this.paymentModes;
            if (paymentModes == null || TextUtils.isEmpty(paymentModes.getPpLendingText())) {
                CJRFetchBalanceResponse cJRFetchBalanceResponse = this.fetchBalanceResponse;
                ppLendingText = (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null) ? "" : this.fetchBalanceResponse.getBody().getPpLendingText();
            } else {
                ppLendingText = this.paymentModes.getPpLendingText();
            }
            if (TextUtils.isEmpty(ppLendingText)) {
                return;
            }
            this.lenderTextVisibility.set(0);
            this.lenderText.set(ppLendingText);
        }
    }

    private void updateBalance() {
        this.fetchBalanceMsgVisiblity.set(8);
        this.balanceTxtVisiblity.set(0);
        if (!TextUtils.isEmpty(this.ppbBalance)) {
            if (this.isPostpaid) {
                this.mSecondaryInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_balance_postpaid, AmountFormatUtils.priceWithDecimal(this.ppbBalance))).toString());
            } else {
                this.mSecondaryInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_balance_ppbl, AmountFormatUtils.priceWithDecimal(this.ppbBalance))).toString());
            }
        }
        this.paymentsBankListener.setTSecondaryTextColor();
        Boolean boolValueOf = Boolean.valueOf(checkIfAmountSufficient());
        this.isAmountSufficent = boolValueOf;
        if (boolValueOf.booleanValue()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.GA_FD_CONSENT_SHOWN, "", ""));
        }
        setFDAmount();
        if (this.isAmountSufficent.booleanValue()) {
            if (isLimitExhaust()) {
                this.paymentsBankListener.disableView(true);
            } else {
                CJRFetchBalanceResponse cJRFetchBalanceResponse = this.fetchBalanceResponse;
                if (cJRFetchBalanceResponse != null) {
                    this.paymentsBankListener.addOnBoardingData(cJRFetchBalanceResponse);
                }
                this.paymentsBankListener.disableView(false);
                sendSelectGAEvent();
                this.insufficuentAmountError.set("");
            }
        } else if (this.isPostpaid || (!isBankOfferApplicable() && !ConvenienceFeeController.getInstance().isConvenienceFeeEnabled())) {
            onInsufficientBalanceSelectNextInstrument();
        }
        this.balanceApiHit = true;
        if (this.alreadyOpened) {
            setSelectedInstrument(true);
        }
        this.checkBalanceDone = true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(getPaymentMode(), null, null, null, null, Double.valueOf(getTotalInstantDiscount()), null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US)).format(PaymentCalcUtils.getDiffAmount()));
        paymentOption.setPayMethod((this.isPostpaid ? PayMethodType.PAYTM_DIGITAL_CREDIT : PayMethodType.PPBL).name());
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    public void callBalanceAPI(String str) {
        if (NetworkUrlUtils.isNetworkAvailable(this.mContext)) {
            hidePostpaidLendingText();
            NativeSDKRepository.INSTANCE.getInstance().fetchBalance(str, new NativeSDKRepository.Callback<CJRFetchBalanceResponse>() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel.PaytmPaymentsBankViewModel.2
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, CJRFetchBalanceResponse cJRFetchBalanceResponse) {
                    PaytmPaymentsBankViewModel.this.showPostpaidLendingText();
                    PaytmPaymentsBankViewModel.this.handleFetchBalanceError(volleyError);
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(CJRFetchBalanceResponse cJRFetchBalanceResponse) {
                    PaytmPaymentsBankViewModel.this.showPostpaidLendingText();
                    PaytmPaymentsBankViewModel.this.handleFetchBalanceResponse(cJRFetchBalanceResponse);
                }
            });
        } else {
            DialogUtility.showNoInternetDialog(this.mContext, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel.PaytmPaymentsBankViewModel.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            handleFetchBalanceError(null);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        setSelected(false);
        this.paymentsBankListener.deselectView();
        this.mictLinesVisibility.set(8);
        this.paybackVisibility.set(8);
        this.termVisibility.set(8);
        this.fdVisibility.set(8);
        this.alreadyOpened = false;
        hidePostpaidLendingText();
    }

    public boolean geoLocationRequiredInFetchBalance(double d10) {
        CJRFetchBalanceResponse cJRFetchBalanceResponse = this.fetchBalanceResponse;
        if (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || this.fetchBalanceResponse.getBody().getGeoLocationConfig() == null) {
            return false;
        }
        return PaymentModeUtils.getGeoLocationRequiredStatus(this.fetchBalanceResponse.getBody().getGeoLocationConfig(), d10);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return (this.isPostpaid ? PayMethodType.PAYTM_DIGITAL_CREDIT : PayMethodType.PPBL).name();
    }

    public TransactionProcessor getTransactionProcessor() {
        return this.transactionProcessor;
    }

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getUpdatedPaymentIntent());
    }

    public void goForPostPaidTransaction() {
        if (geoLocationRequiredInFetchBalance(PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee()))) {
            if (this.isLocationPermissionAvailable) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_PERMISSION_AVAILABLE));
            }
            ((Activity) this.mContext).startActivityForResult(new Intent(this.mContext, (Class<?>) LocationInfoRequest.class), SDKConstants.REQUEST_LOCATION);
            return;
        }
        DirectPaymentBL.getInstance().setLatitude("");
        DirectPaymentBL.getInstance().setLongitude("");
        DirectPaymentBL.getInstance().setPostpaidgeolocationFlow(false);
        goForTransaction("");
    }

    public void goForTransaction(String str) {
        PayUtility.sendPayClickedGAEvent(this.isPostpaid ? SDKConstants.GA_KEY_POSTPAID : "Payments Bank", PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        HashMap<String, String> paymentsBankParam = PayUtility.getPaymentsBankParam(this.paymentModes.getPaymentMode(), str);
        String str2 = "PPBL".equalsIgnoreCase(this.paymentModes.getPaymentMode()) ? BaseViewModel.PaymentType.PPB : "postpaid";
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, paymentsBankParam);
        paymentInstrument.setGaPaymentMethod(this.isPostpaid ? SDKConstants.GA_KEY_POSTPAID : "Payments Bank");
        if (PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView())) {
            paymentInstrument.setGaPaymentMode("Default");
        } else {
            paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        }
        paymentInstrument.setAuthToken(getAuthToken());
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        this.transactionProcessor.setPaymentType(str2);
        this.transactionProcessor.setPaymentInstruments(paymentInstrument);
        if (!this.isPostpaid) {
            this.transactionProcessor.setOfferBody(getPaymentOffer());
        }
        this.transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
        this.transactionProcessor.startTransaction(null);
    }

    public void hidePostpaidLendingText() {
        this.lenderTextVisibility.set(8);
    }

    public void init() {
        this.fetchBalanceMsgVisiblity.set(8);
        this.mPrimaryInformation.set(PaymentModeUtils.getConfigurableDisplayName(this.mContext, this.paymentModes));
        this.mSecondaryInformation.set(this.mContext.getString(R.string.pg_check_balance));
        if (PaymentModeUtils.isPayModeDisabled(this.paymentModes)) {
            setDisableText(this.paymentModes);
            return;
        }
        this.balanceTxtVisiblity.set(0);
        this.fdVisibility.set(8);
        if (this.isPostpaid) {
            this.balanceTxtVisiblity.set(0);
            if (this.paymentModes.getOnboarding()) {
                this.mSecondaryInformation.set(this.mContext.getString(R.string.pg_native_use_now_next_month));
            }
        }
        setPaySecurelyText();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isChargesFetchAble() {
        return this.balanceApiHit;
    }

    public boolean isCheckBalanceDone() {
        return this.checkBalanceDone;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        return this.paymentModes.isEmiHybridDisabled();
    }

    public boolean isHybridCase() {
        return DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && DirectPaymentBL.getInstance().isPaytmWalletChecked();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        return this.paymentModes.isHybridDisabled();
    }

    public boolean isLimitExhaust() {
        return PaymentCalcUtils.isLimitExhaust(this.paymentModes);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isOfferFetchAble() {
        return this.balanceApiHit;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onChargesAndOfferFetched() {
        super.onChargesAndOfferFetched();
        if (!this.isPostpaid) {
            Boolean boolValueOf = Boolean.valueOf(checkIfAmountSufficient());
            this.isAmountSufficent = boolValueOf;
            if (!boolValueOf.booleanValue()) {
                onInsufficientBalanceSelectNextInstrument();
                return;
            }
            this.radioChecked.set(true);
        }
        checkOverflow();
    }

    public void onCheckChangedTerms(CompoundButton compoundButton, boolean z10) {
        this.isTermsChecked = z10;
        this.paymentsBankListener.toggleProceed(z10);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void onOfferNotApplicable() {
        Boolean boolValueOf = Boolean.valueOf(checkIfAmountSufficient());
        this.isAmountSufficent = boolValueOf;
        if (this.isPostpaid || boolValueOf.booleanValue()) {
            return;
        }
        onInsufficientBalanceSelectNextInstrument();
    }

    public void payMethodSelected(View view) {
        Boolean bool;
        Boolean bool2;
        if (this.isPostpaidInActive || this.alreadyOpened) {
            return;
        }
        if (!this.checkBalanceDone || (bool2 = this.isAmountSufficent) == null || bool2.booleanValue()) {
            if (PaymentModeUtils.isPayModeDisabled(this.paymentModes)) {
                setDisableText(this.paymentModes);
                return;
            }
            if (isLimitExhaust()) {
                return;
            }
            this.nextInstrumentOpenRequired = true;
            this.paymentsBankListener.setViewSelected();
            this.alreadyOpened = true;
            setSelected(true);
            updateBalanceAndErrorView();
            DirectPaymentBL.getInstance().closeOpnedView();
            if (this.isPostpaid) {
                showPostpaidLendingText();
            }
            setPaySecurelyText();
            this.paymentsBankListener.showAnimation();
            this.disableMessageVisibility.set(8);
            this.disableMessage.set("");
            if (this.mContext.getString(R.string.pg_check_balance).equalsIgnoreCase((String) this.mSecondaryInformation.get())) {
                this.fetchBalanceMsgVisiblity.set(0);
                this.balanceTxtVisiblity.set(8);
                callBalanceAPI(this.paymentModes.getPaymentMode());
                this.paymentsBankListener.markViewSelected();
                this.paymentsBankListener.disableProceedButton();
            } else if (!this.isPostpaid || this.checkBalanceDone) {
                doOnAmountNotSufficient();
                if (this.checkBalanceDone && (bool = this.isAmountSufficent) != null && bool.booleanValue()) {
                    setSelectedInstrument(true);
                    checkIfAmountSufficient();
                    fetchChargesAndOffer();
                }
            } else {
                this.fetchBalanceMsgVisiblity.set(0);
                this.balanceTxtVisiblity.set(8);
                callBalanceAPI(this.paymentModes.getPaymentMode());
                this.paymentsBankListener.markViewSelected();
                this.paymentsBankListener.disableProceedButton();
            }
            if (this.isSelected && this.paymentsBankListener.getIsLayoutClickedManually().booleanValue()) {
                PayUtility.sendDefaultPaymodeGAEvent();
                PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
                PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            }
            if (this.checkBalanceDone && this.isPostpaid && this.paymentModes.getOnboarding()) {
                this.mictLinesVisibility.set(0);
                this.paybackVisibility.set(0);
                this.termVisibility.set(0);
            } else {
                this.mictLinesVisibility.set(8);
                this.paybackVisibility.set(8);
                this.termVisibility.set(8);
            }
            this.paymentsBankListener.setIsLayoutClickedManually(true);
        }
    }

    public void proceedClicked(TransactionProcessor transactionProcessor) {
        if (!this.isPostpaid || this.isTermsChecked) {
            if (this.fdVisibility.get() == 0) {
                MerchantBL.getMerchantInstance().setUseFDasPaymode(true);
            } else {
                MerchantBL.getMerchantInstance().setUseFDasPaymode(false);
            }
            if (SDKUtility.isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", this.isPostpaid ? SDKConstants.AI_KEY_POSTPAID : "PPBL"));
            }
            if (checkValidatePromoText()) {
                return;
            }
            if (!DirectPaymentBL.getInstance().isSubsCriptionFlow() || (!(DirectPaymentBL.getInstance().isWalletChecked() || this.isPostpaid) || ValidationUtils.isPaytmOtpValidated(this.mContext))) {
                if (this.balanceApiHit) {
                    PayUtility.sendPayClickedGAEvent(this.isPostpaid ? SDKConstants.GA_KEY_POSTPAID : "Payments Bank", PaymentModeUtils.isInstrumentDefault(DirectPaymentBL.getInstance().getPaytmBaseView()) ? "Default" : SDKConstants.GA_KEY_SAVED_CARDS);
                    completeTransaction(transactionProcessor);
                    return;
                }
                this.fetchBalanceMsgVisiblity.set(0);
                this.balanceTxtVisiblity.set(8);
                callBalanceAPI(this.paymentModes.getPaymentMode());
                this.paymentsBankListener.markViewSelected();
                this.paymentsBankListener.disableProceedButton();
            }
        }
    }

    public void refreshLayout() {
        this.nextInstrumentOpenRequired = false;
        if (!this.balanceApiHit) {
            payMethodSelected(null);
            setPaySecurelyText();
            return;
        }
        try {
            this.isAmountSufficent = Boolean.valueOf(checkIfAmountSufficient());
            setPaySecurelyText();
            if (isOfferApplicable() && this.isAmountSufficent.booleanValue()) {
                this.paymentsBankListener.disableView(false);
                fetchChargesAndOffer();
            } else if (this.isAmountSufficent.booleanValue()) {
                this.paymentsBankListener.disableView(false);
                fetchChargesAndOffer();
            } else {
                this.paymentsBankListener.disableView(true);
                this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
            }
        } catch (Exception unused) {
        }
    }

    public void setSelectedInstrument(boolean z10) {
        Boolean bool;
        String str = (String) this.mPrimaryInformation.get();
        String str2 = (String) this.mSecondaryInformation.get();
        SelectedInstrument selectedInstrument = new SelectedInstrument();
        selectedInstrument.setPrimaryName(str);
        selectedInstrument.setSecondaryName(str2);
        selectedInstrument.setBaseViewModel(this);
        DirectPaymentBL.getInstance().setSelectedInstrument(selectedInstrument);
        if (z10 && (bool = this.isAmountSufficent) != null && bool.booleanValue()) {
            this.paymentsBankListener.onFetchBalance(this.isPasscodeRequired);
        }
    }

    public void setTransactionProcessor(TransactionProcessor transactionProcessor) {
        this.transactionProcessor = transactionProcessor;
    }

    public void updateBalanceAndErrorView() {
        if (this.balanceApiHit) {
            this.isAmountSufficent = Boolean.valueOf(checkIfAmountSufficient());
        }
        Boolean bool = this.isAmountSufficent;
        if (bool != null && !bool.booleanValue()) {
            if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
                DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
            }
            this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
            this.paymentsBankListener.disableView(true);
            if (this.isSelected) {
                this.nextInstrumentOpenRequired = true;
                deselectView();
                openNextInstrument();
                return;
            }
            return;
        }
        if (isLimitExhaust()) {
            this.paymentsBankListener.disableView(true);
        } else {
            this.insufficuentAmountError.set("");
            if (this.balanceApiHit) {
                this.paymentsBankListener.disableView(false);
            }
        }
        if (this.isValid) {
            return;
        }
        Toast.makeText(this.mContext, this.mContext.getString(R.string.pg_merchant_doesnt_accpet) + " " + ((String) this.mPrimaryInformation.get()), 1).show();
    }

    private void openNextInstrument() {
        if (this.mContext == null || !this.nextInstrumentOpenRequired) {
            return;
        }
        setSelected(false);
        this.paymentsBankListener.setViewDeselected();
        Intent intent = new Intent();
        intent.setAction(SDKConstants.OPEN_AUTO_INSTRUMENT_PPB_POSTPAID);
        intent.putExtra(SDKConstants.IS_POSTPAID, this.isPostpaid);
        if (this.isPostpaid) {
            intent.putExtra(SDKConstants.SELECTED_INSTRUMENT, SDKConstants.GA_KEY_POSTPAID);
        } else {
            intent.putExtra(SDKConstants.SELECTED_INSTRUMENT, COsHXoE.rVmO);
        }
        MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).zDWsfFRp(intent);
    }

    public void completeTransaction(TransactionProcessor transactionProcessor) {
        this.transactionProcessor = transactionProcessor;
        Boolean bool = this.isPasscodeRequired;
        if (bool == null || bool.booleanValue()) {
            Activity activity = (Activity) this.mContext;
            boolean z10 = this.isPostpaid;
            PayUtility.open2FAScreen(activity, z10 ? SDKConstants.DC_TXN_SCOPE : "bank_txn", z10 ? SDKConstants.FLOW_TYPE_DC_TXN : SDKConstants.FLOW_TYPE_BANK_TXN, Boolean.TRUE, AmountFormatUtils.priceWithDecimal((((AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()) - getTotalInstantDiscount()) + getInstrumentConvenienceFee()) + getUpdatedPlatformFee()) - DirectPaymentBL.getInstance().getStoreCashRedeemPoints()), getFDUIModel());
            return;
        }
        double netPayableAmountInDouble = PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee());
        final PostpaidLocationListner postpaidLocationListner = this.paymentsBankListener.getPostpaidLocationListner();
        boolean z11 = geoLocationRequiredInFetchBalance(netPayableAmountInDouble) && LocationUtils.isLocationPermissionNotGiven(this.mContext);
        final Boolean boolValueOf = Boolean.valueOf(z11);
        if (!this.isPostpaid || DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            goForTransaction("");
            return;
        }
        if (geoLocationRequiredInFetchBalance(netPayableAmountInDouble)) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_REQUIRED));
        }
        if (deviceBindingStatusInFromFetchBalance(netPayableAmountInDouble) || securityShieldStatusInFetchBalance(netPayableAmountInDouble)) {
            PayUtility.checkIfDeviceBindingExistForPostpaid((Activity) this.mContext, netPayableAmountInDouble, deviceBindingStatusInFromFetchBalance(netPayableAmountInDouble), securityShieldStatusInFetchBalance(netPayableAmountInDouble), new OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener() { // from class: net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.viewmodel.PaytmPaymentsBankViewModel.4
                @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener
                public void deviceBindingFailure(boolean z12) {
                    AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.POSTPAID_DEVICE_BINDING_INITIATE));
                    if (z12) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.POSTPAID_DEVICE_BINDING_BACK_BUTTON));
                    } else {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.POSTPAID_DEVICE_BINDING_FAILURE));
                    }
                }

                @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener
                public void deviceBindingSuccess(boolean z12, boolean z13) {
                    if (z12) {
                        DirectPaymentBL.getInstance().setPostpaidDeviceBindingInitiated(true);
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.POSTPAID_DEVICE_BINDING_SUCCESS));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.POSTPAID_DEVICE_BINDING_INITIATE));
                    }
                    if (z13) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_REQUIRED));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_OPENED));
                    } else if (boolValueOf.booleanValue()) {
                        DirectPaymentBL.getInstance().setPostpaidLocationListner(postpaidLocationListner);
                        LocationUtils.askLocationPermission(PaytmPaymentsBankViewModel.this.mContext);
                    } else {
                        PaytmPaymentsBankViewModel.this.isLocationPermissionAvailable = true;
                        PaytmPaymentsBankViewModel.this.goForPostPaidTransaction();
                    }
                }

                @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener
                public void deviceBindingSuccess(boolean z12) {
                }
            });
        } else if (z11) {
            DirectPaymentBL.getInstance().setPostpaidLocationListner(postpaidLocationListner);
            LocationUtils.askLocationPermission(this.mContext);
        } else {
            this.isLocationPermissionAvailable = true;
            goForPostPaidTransaction();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
