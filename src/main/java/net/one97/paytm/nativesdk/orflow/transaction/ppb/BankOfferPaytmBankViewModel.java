package net.one97.paytm.nativesdk.orflow.transaction.ppb;

import aedbszp.MY3jR;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.text.SpannableString;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LocationInfoRequest;
import net.one97.paytm.nativesdk.Utils.LocationUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.AccountBalance;
import net.one97.paytm.nativesdk.common.model.BalanceInfo;
import net.one97.paytm.nativesdk.common.model.IsDisabled;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SelectedInstrument;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.UIModel.FDUIModel;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PaytmPaymentsBankListener;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PostpaidLocationListner;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import p346l8.IjfY.LwAUqfUpxBRxY;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankOfferPaytmBankViewModel extends BaseViewModel {
    public boolean alreadyOpened;
    public JQAVH amount;
    boolean balanceApiHit;
    public ObservableInt balanceTxtVisiblity;
    public JQAVH bankOfferText;
    public ObservableInt bankOfferVisibility;
    public JQAVH cashBackText;
    public ObservableInt cashBackTextVisibility;
    private boolean checkBalanceDone;
    public JQAVH displayTextPostPaid;
    private double fdBalance;
    public ObservableInt fdVisibility;
    public ObservableInt fetchBalanceMsgVisiblity;
    public JQAVH insufficuentAmountError;
    private Boolean isAmountSufficent;
    private IsDisabled isDisabled;
    private boolean isLocationPermissionAvailable;
    public Boolean isPasscodeRequired;
    boolean isPostpaid;
    private boolean isTermsChecked;
    private boolean isValid;
    private Context mContext;
    public JQAVH mFDInformation;
    public JQAVH mPrimaryInformation;
    public JQAVH mSecondaryInformation;
    public ObservableInt mictLinesVisibility;
    public ObservableInt paybackVisibility;
    private PaymentModes paymentModes;
    private PaytmPaymentsBankListener paymentsBankListener;
    private String pin;
    private String ppblBalance;
    private View proceedButton;
    public ObservableBoolean radioChecked;
    private SelectedInstrument selectedInstrument;
    public ObservableInt termVisibility;
    public JQAVH termsNConditionPostPaid;
    private TransactionListener transactionListener;

    public BankOfferPaytmBankViewModel(Context context, PaymentModes paymentModes, PaytmPaymentsBankListener paytmPaymentsBankListener, TransactionListener transactionListener, boolean z10, boolean z11) {
        super(context, paytmPaymentsBankListener);
        this.mPrimaryInformation = new JQAVH();
        this.mSecondaryInformation = new JQAVH();
        this.mFDInformation = new JQAVH();
        this.insufficuentAmountError = new JQAVH();
        this.amount = new JQAVH("");
        this.mictLinesVisibility = new ObservableInt(8);
        this.paybackVisibility = new ObservableInt(8);
        this.bankOfferText = new JQAVH(new SpannableString(""));
        this.bankOfferVisibility = new ObservableInt(8);
        this.cashBackText = new JQAVH("");
        this.cashBackTextVisibility = new ObservableInt(8);
        this.termVisibility = new ObservableInt(8);
        this.displayTextPostPaid = new JQAVH();
        this.termsNConditionPostPaid = new JQAVH();
        this.fetchBalanceMsgVisiblity = new ObservableInt();
        this.balanceTxtVisiblity = new ObservableInt();
        this.fdVisibility = new ObservableInt(8);
        this.isLocationPermissionAvailable = false;
        this.pin = "";
        this.radioChecked = new ObservableBoolean(false);
        this.checkBalanceDone = false;
        this.isTermsChecked = true;
        this.ppblBalance = "";
        this.fdBalance = 0.0d;
        this.isPostpaid = z11;
        this.mContext = context;
        this.paymentModes = paymentModes;
        this.paymentsBankListener = paytmPaymentsBankListener;
        this.transactionListener = transactionListener;
        this.isValid = z10;
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        PromoPayOptionAdapterParam selectedPaymentInstrument = companion.getInstance().getSelectedPaymentInstrument();
        if (selectedPaymentInstrument != null && selectedPaymentInstrument.getFetchBalanceResponse() != null && selectedPaymentInstrument.getFetchBalanceResponse().getBody() != null) {
            this.isPasscodeRequired = companion.getInstance().getSelectedPaymentInstrument().getFetchBalanceResponse().getBody().getPasscodeRequired();
        }
        init();
    }

    private void callBalanceAPI(String str) {
        NativeSDKRepository.INSTANCE.getInstance().fetchBalance(str, new NativeSDKRepository.Callback<CJRFetchBalanceResponse>() { // from class: net.one97.paytm.nativesdk.orflow.transaction.ppb.BankOfferPaytmBankViewModel.1
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, CJRFetchBalanceResponse cJRFetchBalanceResponse) {
                BankOfferPaytmBankViewModel.this.handleFetchBalanceError(volleyError);
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(CJRFetchBalanceResponse cJRFetchBalanceResponse) {
                BankOfferPaytmBankViewModel.this.handleFetchBalanceResponse(cJRFetchBalanceResponse);
            }
        });
    }

    private Boolean checkIfAmountSufficient() {
        String value = (this.paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0 || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo() == null || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance() == null || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue() == null) ? "" : this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getAccountBalance().getValue();
        boolean zIsHybridCase = isHybridCase();
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        Boolean boolValueOf = Boolean.valueOf(PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(value, zIsHybridCase, 0.0d, verticalFeeUtility.getPlatformFee()));
        this.isAmountSufficent = boolValueOf;
        if (!boolValueOf.booleanValue() && this.paymentModes.getPayChannelOptions() != null && this.paymentModes.getPayChannelOptions().size() > 0 && this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo() != null && this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getRedemptionAllowed() != null && this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getRedemptionAllowed().booleanValue()) {
            this.isAmountSufficent = Boolean.valueOf(PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(Double.toString(AmountFormatUtils.parseDouble(value) + this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getRedeemableInvestmentBalance()), isHybridCase(), 0.0d, verticalFeeUtility.getPlatformFee()));
        }
        return this.isAmountSufficent;
    }

    private boolean deviceBindingStatusInFromFetchBalance(double d10) {
        PromoPayOptionAdapterParam selectedPaymentInstrument = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
        if (selectedPaymentInstrument == null || selectedPaymentInstrument.getFetchBalanceResponse() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody().getDeviceBinding() == null) {
            return false;
        }
        return PaymentModeUtils.getDeviceBindingRequiredStatus(selectedPaymentInstrument.getFetchBalanceResponse().getBody().getDeviceBinding(), d10);
    }

    private FDUIModel getFDUIModel(String str) {
        if (this.fdVisibility.get() != 0 || AmountFormatUtils.parseDouble(str) <= AmountFormatUtils.parseDouble(this.ppblBalance)) {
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
        sb2.append(this.ppblBalance);
        widgetRowItem.setRightText(sb2.toString());
        widgetRowItem.setLeftTitle((String) this.mPrimaryInformation.get());
        Context context2 = this.mContext;
        int i11 = R.string.pg_upi_wallet_balance;
        widgetRowItem.setLeftSubTitle(context2.getString(i11, this.ppblBalance));
        arrayList.add(widgetRowItem);
        FDUIModel.WidgetRowItem widgetRowItem2 = new FDUIModel.WidgetRowItem();
        widgetRowItem2.setImage(Integer.valueOf(R.drawable.indb_bank_logo));
        widgetRowItem2.setRightText(this.mContext.getString(i10) + AmountFormatUtils.priceToString(Double.valueOf(AmountFormatUtils.parseDouble(str) - AmountFormatUtils.parseDouble(this.ppblBalance))));
        widgetRowItem2.setLeftTitle(this.mContext.getString(R.string.pg_amount_from_fd));
        widgetRowItem2.setLeftSubTitle(this.mContext.getString(R.string.pg_with_indusind_bank) + this.mContext.getString(i11, AmountFormatUtils.priceToString(Double.valueOf(this.fdBalance))));
        arrayList.add(widgetRowItem2);
        FDUIModel.WidgetFooterItem widgetFooterItem = new FDUIModel.WidgetFooterItem();
        widgetFooterItem.setLeftText(this.mContext.getString(R.string.pg_amount_to_be_paid));
        widgetFooterItem.setRightText(this.mContext.getString(i10) + str);
        fDUIModel.setRowList(arrayList);
        fDUIModel.setFooterItem(widgetFooterItem);
        return fDUIModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFetchBalanceError(VolleyError volleyError) {
        this.paymentsBankListener.enableProceedButton();
        this.fetchBalanceMsgVisiblity.set(8);
        this.balanceTxtVisiblity.set(0);
        openNextInstrument();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFetchBalanceResponse(CJRFetchBalanceResponse cJRFetchBalanceResponse) {
        this.fetchBalanceMsgVisiblity.set(8);
        if (cJRFetchBalanceResponse == null || cJRFetchBalanceResponse.getBody() == null || cJRFetchBalanceResponse.getBody().getBalanceInfo() == null) {
            this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_balance_fetch_error));
            openNextInstrument();
            return;
        }
        this.balanceTxtVisiblity.set(0);
        this.ppblBalance = cJRFetchBalanceResponse.getBody().getBalanceInfo().getValue();
        this.fdBalance = cJRFetchBalanceResponse.getBody().getRedeemableInvestmentBalance();
        String currencyRegional = cJRFetchBalanceResponse.getBody().getBalanceInfo().getCurrencyRegional();
        Boolean redemptionAllowed = cJRFetchBalanceResponse.getBody().getRedemptionAllowed();
        if (cJRFetchBalanceResponse.getBody().getPasscodeRequired() != null) {
            this.isPasscodeRequired = cJRFetchBalanceResponse.getBody().getPasscodeRequired();
        }
        BalanceInfo balanceInfo = new BalanceInfo();
        AccountBalance accountBalance = new AccountBalance();
        accountBalance.setValue(this.ppblBalance);
        accountBalance.setCurrency(currencyRegional);
        balanceInfo.setAccountBalance(accountBalance);
        balanceInfo.setRedeemableInvestmentBalance(this.fdBalance);
        balanceInfo.setRedemptionAllowed(redemptionAllowed);
        this.paymentModes.getPayChannelOptions().get(0).setBalanceInfo(balanceInfo);
        if (this.isPostpaid) {
            this.mSecondaryInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_balance_postpaid, AmountFormatUtils.priceWithDecimal(this.ppblBalance))).toString());
        } else {
            this.mSecondaryInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_balance_ppbl, AmountFormatUtils.priceWithDecimal(this.ppblBalance))).toString());
            if (redemptionAllowed.booleanValue()) {
                this.fdVisibility.set(0);
                setFDAmount(Double.valueOf(this.fdBalance));
            }
        }
        Boolean boolCheckIfAmountSufficient = checkIfAmountSufficient();
        this.isAmountSufficent = boolCheckIfAmountSufficient;
        if (boolCheckIfAmountSufficient.booleanValue()) {
            this.paymentsBankListener.addOnBoardingData(cJRFetchBalanceResponse);
            sendSelectGAEvent();
        } else {
            this.paymentsBankListener.disableView(true);
            this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
            openNextInstrument();
        }
        this.balanceApiHit = true;
        setAmountIfNeeded();
        if (this.alreadyOpened) {
            setSelectedInstrument(true);
        }
        this.checkBalanceDone = true;
    }

    private void init() {
        this.fetchBalanceMsgVisiblity.set(0);
        this.balanceTxtVisiblity.set(8);
        this.fdVisibility.set(8);
        this.mPrimaryInformation.set(PaymentModeUtils.getConfigurableDisplayName(this.mContext, this.paymentModes));
        callBalanceAPI(this.paymentModes.getPaymentMode());
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes != null && paymentModes.getPayChannelOptions() != null && this.paymentModes.getPayChannelOptions().size() > 0) {
            this.isDisabled = this.paymentModes.getIsDisabled();
            this.mSecondaryInformation.set(this.mContext.getString(R.string.pg_check_balance));
        }
        if (this.isPostpaid) {
            this.balanceTxtVisiblity.set(0);
            if (this.paymentModes.getOnboarding()) {
                this.mSecondaryInformation.set(this.mContext.getString(R.string.pg_native_use_now_next_month));
            }
        }
        setPaySecurelyText();
    }

    private void openNextInstrument() {
        if (this.mContext == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction(SDKConstants.OPEN_AUTO_INSTRUMENT_PPB_POSTPAID);
        MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).zDWsfFRp(intent);
    }

    private boolean securityShieldStatusInFetchBalance(double d10) {
        PromoPayOptionAdapterParam selectedPaymentInstrument = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
        if (selectedPaymentInstrument == null || selectedPaymentInstrument.getFetchBalanceResponse() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody().getTwoFAConfig() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody().getTwoFAConfig().getSecurityShield() == null) {
            return false;
        }
        return PaymentModeUtils.getSecurityShieldRequiredStatus(selectedPaymentInstrument.getFetchBalanceResponse().getBody().getTwoFAConfig().getSecurityShield(), d10);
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
        Boolean bool;
        if (DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && DirectPaymentBL.getInstance().isPaytmWalletChecked() && (bool = this.isAmountSufficent) != null && bool.booleanValue()) {
            this.amount.set(this.mContext.getResources().getString(R.string.pg_nativesdk_amount, MerchantBL.getMerchantInstance().getWithoutDoubleAmount(Double.valueOf(DirectPaymentBL.getInstance().getDifferentialAmount()).doubleValue())));
        } else {
            this.amount.set("");
        }
    }

    private void setFDAmount(Double d10) {
        if (this.fdVisibility.get() != 0 || d10 == null) {
            return;
        }
        if (this.paymentModes.getPayChannelOptions() == null || this.paymentModes.getPayChannelOptions().size() <= 0 || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getPartnerBankBalances() == null || this.paymentModes.getPayChannelOptions().get(0).getBalanceInfo().getPartnerBankBalances().size() != 1) {
            this.mFDInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_fdbalance, AmountFormatUtils.priceWithDecimal(d10.doubleValue()))).toString());
        } else {
            this.mFDInformation.set(Html.fromHtml(this.mContext.getString(R.string.pg_nativesdk_fdbalance_indusind_new, AmountFormatUtils.priceWithDecimal(d10.doubleValue()))).toString());
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        this.paymentsBankListener.deselectView();
        this.mictLinesVisibility.set(8);
        this.paybackVisibility.set(8);
        this.termVisibility.set(8);
    }

    public Boolean geoLocationRequiredInFetchBalance(double d10) {
        PromoPayOptionAdapterParam selectedPaymentInstrument = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
        return (selectedPaymentInstrument == null || selectedPaymentInstrument.getFetchBalanceResponse() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody().getGeoLocationConfig() == null) ? Boolean.FALSE : Boolean.valueOf(PaymentModeUtils.getGeoLocationRequiredStatus(selectedPaymentInstrument.getFetchBalanceResponse().getBody().getGeoLocationConfig(), d10));
    }

    public String getAuthToken() {
        PromoPayOptionAdapterParam selectedPaymentInstrument = PromoHelper.INSTANCE.getInstance().getSelectedPaymentInstrument();
        return (selectedPaymentInstrument == null || selectedPaymentInstrument.getFetchBalanceResponse() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody().getTwoFAConfig() == null || selectedPaymentInstrument.getFetchBalanceResponse().getBody().getTwoFAConfig().getAuthToken() == null) ? "" : selectedPaymentInstrument.getFetchBalanceResponse().getBody().getTwoFAConfig().getAuthToken();
    }

    public void goForPostPaidTransaction() {
        if (geoLocationRequiredInFetchBalance(PaymentCalcUtils.getNetPayableAmountInDouble(getTotalInstantDiscount(), getInstrumentConvenienceFee())).booleanValue()) {
            if (this.isLocationPermissionAvailable) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_PERMISSION_AVAILABLE));
            }
            ((Activity) this.mContext).startActivityForResult(new Intent(this.mContext, (Class<?>) LocationInfoRequest.class), SDKConstants.REQUEST_LOCATION);
            return;
        }
        DirectPaymentBL.getInstance().setLatitude("");
        DirectPaymentBL.getInstance().setLongitude("");
        DirectPaymentBL.getInstance().setPostpaidgeolocationFlow(false);
        goForTransaction("", getAuthToken());
    }

    public void hideAmount() {
        this.amount.set("");
    }

    public boolean isCheckBalanceDone() {
        return this.checkBalanceDone;
    }

    public boolean isHybridCase() {
        return DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && DirectPaymentBL.getInstance().isPaytmWalletChecked();
    }

    public void onCheckChangedTerms(CompoundButton compoundButton, boolean z10) {
        if (z10) {
            this.isTermsChecked = true;
            this.paymentsBankListener.toggleProceed(z10);
        } else {
            this.isTermsChecked = false;
            this.paymentsBankListener.toggleProceed(z10);
        }
    }

    public void payMethodSelected(View view) {
        if (this.alreadyOpened) {
            return;
        }
        this.alreadyOpened = true;
        updateBalanceAndErrorView();
        DirectPaymentBL.getInstance().closeOpnedView();
        setAmountIfNeeded();
        this.paymentsBankListener.showAnimation();
        IsDisabled isDisabled = this.isDisabled;
        if (isDisabled == null || !isDisabled.getStatus()) {
            if (this.mContext.getString(R.string.pg_check_balance).equalsIgnoreCase((String) this.mSecondaryInformation.get())) {
                this.fetchBalanceMsgVisiblity.set(0);
                this.balanceTxtVisiblity.set(8);
                callBalanceAPI(this.paymentModes.getPaymentMode());
                this.paymentsBankListener.markViewSelected();
            } else if (!this.isPostpaid || this.checkBalanceDone) {
                setSelectedInstrument(true);
            } else {
                this.fetchBalanceMsgVisiblity.set(0);
                this.balanceTxtVisiblity.set(8);
                callBalanceAPI(this.paymentModes.getPaymentMode());
                this.paymentsBankListener.markViewSelected();
            }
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
    }

    public void proceedClicked(View view, double d10) {
        if (!this.isPostpaid || this.isTermsChecked) {
            if (this.balanceApiHit) {
                completeTransaction(d10);
                return;
            }
            this.fetchBalanceMsgVisiblity.set(0);
            this.balanceTxtVisiblity.set(8);
            callBalanceAPI(this.paymentModes.getPaymentMode());
        }
    }

    public void refreshLayout() {
        if (this.balanceApiHit) {
            try {
                Boolean boolCheckIfAmountSufficient = checkIfAmountSufficient();
                this.isAmountSufficent = boolCheckIfAmountSufficient;
                if (!boolCheckIfAmountSufficient.booleanValue()) {
                    this.paymentsBankListener.disableView(true);
                    this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
                    openNextInstrument();
                    return;
                }
            } catch (Exception unused) {
            }
        }
        payMethodSelected(null);
        this.bankOfferText.set(new SpannableString(""));
        this.bankOfferVisibility.set(8);
        this.cashBackTextVisibility.set(8);
        this.cashBackText.set("");
        setAmountIfNeeded();
    }

    public void setProceedButtonView(View view) {
        this.proceedButton = view;
    }

    public void setSelectedInstrument(boolean z10) {
        Boolean bool;
        String str = (String) this.mPrimaryInformation.get();
        String str2 = (String) this.mSecondaryInformation.get();
        SelectedInstrument selectedInstrument = new SelectedInstrument();
        this.selectedInstrument = selectedInstrument;
        selectedInstrument.setPrimaryName(str);
        this.selectedInstrument.setSecondaryName(str2);
        this.selectedInstrument.setBaseViewModel(this);
        DirectPaymentBL.getInstance().setSelectedInstrument(this.selectedInstrument);
        if (z10 && (bool = this.isAmountSufficent) != null && bool.booleanValue()) {
            this.paymentsBankListener.onFetchBalance(this.isPasscodeRequired);
        }
    }

    public void updateBalanceAndErrorView() {
        if (this.balanceApiHit) {
            this.isAmountSufficent = checkIfAmountSufficient();
        }
        Boolean bool = this.isAmountSufficent;
        if (bool != null && !bool.booleanValue()) {
            if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
                DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
            }
            this.insufficuentAmountError.set(this.mContext.getString(R.string.pg_native_insufficent_balance));
            this.paymentsBankListener.disableView(true);
            return;
        }
        this.insufficuentAmountError.set("");
        this.paymentsBankListener.disableView(false);
        if (this.isValid) {
            return;
        }
        Toast.makeText(this.mContext, this.mContext.getString(R.string.pg_merchant_doesnt_accpet) + " " + ((String) this.mPrimaryInformation.get()), 1).show();
    }

    public void completeTransaction(double d10) {
        boolean z10 = false;
        if (!this.isPostpaid) {
            MerchantBL.getMerchantInstance().setUseFDasPaymode(d10 > AmountFormatUtils.parseDouble(this.ppblBalance));
            Boolean bool = this.isPasscodeRequired;
            if (bool != null && !bool.booleanValue()) {
                goForTransaction("", "");
                return;
            }
            String doubleFormaAmount = AmountFormatUtils.getDoubleFormaAmount(d10);
            Activity activity = (Activity) this.mContext;
            boolean z11 = this.isPostpaid;
            PayUtility.open2FAScreen(activity, z11 ? SDKConstants.DC_TXN_SCOPE : "bank_txn", z11 ? SDKConstants.FLOW_TYPE_DC_TXN : SDKConstants.FLOW_TYPE_BANK_TXN, Boolean.TRUE, doubleFormaAmount, getFDUIModel(doubleFormaAmount));
            return;
        }
        final PostpaidLocationListner postpaidLocationListner = this.paymentsBankListener.getPostpaidLocationListner();
        if (geoLocationRequiredInFetchBalance(d10).booleanValue() && LocationUtils.isLocationPermissionNotGiven(this.mContext)) {
            z10 = true;
        }
        final Boolean boolValueOf = Boolean.valueOf(z10);
        if (geoLocationRequiredInFetchBalance(d10).booleanValue()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParamsForGeoLocation(SDKConstants.GA_EVENT_PG_POSTPAID_GEOLOCATION_REQUIRED));
        }
        if (deviceBindingStatusInFromFetchBalance(d10) || securityShieldStatusInFetchBalance(d10)) {
            PayUtility.checkIfDeviceBindingExistForPostpaid((Activity) this.mContext, d10, deviceBindingStatusInFromFetchBalance(d10), securityShieldStatusInFetchBalance(d10), new OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener() { // from class: net.one97.paytm.nativesdk.orflow.transaction.ppb.BankOfferPaytmBankViewModel.2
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
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(qYkcJkCHDCbfS.oHp));
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getDeviceBindingEventParams(SDKConstants.PP_SECURITY_SHIELD_OPENED));
                    } else if (boolValueOf.booleanValue()) {
                        DirectPaymentBL.getInstance().setPostpaidLocationListner(postpaidLocationListner);
                        LocationUtils.askLocationPermissionForOrFlow(BankOfferPaytmBankViewModel.this.mContext);
                    } else {
                        BankOfferPaytmBankViewModel.this.isLocationPermissionAvailable = true;
                        BankOfferPaytmBankViewModel.this.goForPostPaidTransaction();
                    }
                }

                @Override // net.one97.paytm.nativesdk.app.OAuthDeviceBindingCallbackListener.OAuthDeviceBindingListener
                public void deviceBindingSuccess(boolean z12) {
                }
            });
        } else if (z10) {
            DirectPaymentBL.getInstance().setPostpaidLocationListner(postpaidLocationListner);
            LocationUtils.askLocationPermissionForOrFlow(this.mContext);
        } else {
            this.isLocationPermissionAvailable = true;
            goForPostPaidTransaction();
        }
    }

    public void goForTransaction(String str, String str2) {
        PayUtility.sendPayClickedGAEvent(this.isPostpaid ? SDKConstants.GA_KEY_POSTPAID : "Payments Bank", SDKConstants.GA_KEY_SAVED_CARDS);
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId()));
        HashMap<String, String> paymentsBankParam = PayUtility.getPaymentsBankParam(this.paymentModes.getPaymentMode(), str);
        String str3 = "PPBL".equalsIgnoreCase(this.paymentModes.getPaymentMode()) ? BaseViewModel.PaymentType.PPB : "postpaid";
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), strAddAuthDefaultParams, paymentsBankParam);
        paymentInstrument.setGaPaymentMethod(this.isPostpaid ? SDKConstants.GA_KEY_POSTPAID : "Payments Bank");
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_SAVED_CARDS);
        paymentInstrument.setAuthToken(str2);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(LwAUqfUpxBRxY.mtxAuANWRdKodc);
        }
        TransactionProcessor transactionProcessor = new TransactionProcessor(this.mContext, str3, paymentInstrument);
        transactionProcessor.setPaymentIntent(PromoHelper.INSTANCE.getInstance().getPaymentIntent());
        transactionProcessor.setTransactionListener(this.transactionListener);
        DirectPaymentBL.getInstance().setCurrentTransactionProcessor(transactionProcessor);
        transactionProcessor.startTransaction(this.proceedButton);
        this.proceedButton.setOnClickListener(null);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
