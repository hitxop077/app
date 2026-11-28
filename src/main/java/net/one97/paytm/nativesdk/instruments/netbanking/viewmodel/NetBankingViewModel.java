package net.one97.paytm.nativesdk.instruments.netbanking.viewmodel;

import aedbszp.MY3jR;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentManager;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.SelectedInstrument;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.BottomSheetCloseListener;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.PaytmAssistParams;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NetBankingViewModel extends BaseViewModel implements BottomSheetCloseListener {
    private static final String TAG = "net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.NetBankingViewModel";
    private BroadcastReceiver broadcastReceiver;
    public ObservableInt downtimeVisibility;
    private FragmentManager fragmentManager;
    private boolean isAllNetBankingFragment;
    private boolean isBroadcastRegistered;
    public boolean isOtherBankSelected;
    private PayChannelOptions lastChannelSelected;
    private NetBankingListener listener;
    public JQAVH lowSuccessRateMessage;
    private Context mContext;
    private PaymentModes netBanking;
    public ObservableInt netBankingBankListVisiblity;
    private NetBankingProvidersFragment netBankingProvidersFragment;
    public VpaBankAccountDetail otherSelectedVpa;
    public ObservableBoolean radioChecked;
    private SelectedInstrument selectedInstrument;
    public ObservableInt showOtherBankVisiblity;
    public ObservableBoolean upiCheckboxChecked;
    public ObservableInt upiCheckboxLayoutVisibility;
    public JQAVH upiConsentBoxText;
    private UpiEncouragementStripListener upiEncouragementStripListener;
    public JQAVH upiPayOptionText;
    public ObservableInt upiPayOptionVisibility;

    public NetBankingViewModel(Context context, PaymentModes paymentModes, NetBankingListener netBankingListener) {
        super(context, netBankingListener);
        this.netBankingBankListVisiblity = new ObservableInt();
        this.showOtherBankVisiblity = new ObservableInt();
        this.radioChecked = new ObservableBoolean(false);
        this.isBroadcastRegistered = false;
        this.upiCheckboxLayoutVisibility = new ObservableInt(8);
        this.upiPayOptionVisibility = new ObservableInt(8);
        this.upiCheckboxChecked = new ObservableBoolean(true);
        this.upiConsentBoxText = new JQAVH();
        this.upiPayOptionText = new JQAVH();
        this.isAllNetBankingFragment = false;
        this.isOtherBankSelected = false;
        this.downtimeVisibility = new ObservableInt(8);
        this.lowSuccessRateMessage = new JQAVH();
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.NetBankingViewModel.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                DirectPaymentBL.getInstance().setSelectedInstrument(NetBankingViewModel.this.selectedInstrument);
                NetBankingViewModel.this.listener.closeCachierSheet();
                PayChannelOptions payChannelOptions = (PayChannelOptions) intent.getSerializableExtra(SDKConstants.PAY_CHANNEL_OPTIONS_SELECTED);
                NetBankingViewModel.this.setLastChannelSelected(payChannelOptions);
                if (payChannelOptions != null) {
                    ((BaseViewModel) NetBankingViewModel.this).paymentIntents = null;
                    if (SDKUtility.isAppInvokeFlow()) {
                        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_NB_BANK_SELECTED, payChannelOptions.getChannelName()));
                    }
                    NetBankingViewModel netBankingViewModel = NetBankingViewModel.this;
                    netBankingViewModel.isOtherBankSelected = true;
                    netBankingViewModel.showUpiConsentCheckbox(netBankingViewModel.getSelectedChannelCode());
                }
                if (!NetBankingViewModel.this.isAllNetBankingFragment) {
                    NetBankingViewModel.this.setPaySecurelyText();
                } else if (NetBankingViewModel.this.getAllNetBankingListViewModel() != null) {
                    NetBankingViewModel.this.getAllNetBankingListViewModel().setPaySecurelyText();
                }
            }
        };
        this.netBanking = paymentModes;
        this.netBankingBankListVisiblity.set(8);
        this.showOtherBankVisiblity.set(8);
        this.listener = netBankingListener;
        this.mContext = context;
        setPaySecurelyText();
    }

    private void hideAllViews() {
        this.netBankingBankListVisiblity.set(8);
        this.upiCheckboxLayoutVisibility.set(8);
        this.upiPayOptionVisibility.set(8);
        this.downtimeVisibility.set(8);
        clearChargesAndOffer();
    }

    private void hideUpiConsentCheckbox() {
        this.upiCheckboxLayoutVisibility.set(8);
        this.upiCheckboxChecked.set(false);
    }

    private void hideUpiPayOption() {
        this.upiPayOptionVisibility.set(8);
    }

    public static void loadImage(ImageView imageView, String str) {
        LogUtility.d(TAG, "Image - " + str);
        try {
            Context context = imageView.getContext();
            if (!(context instanceof AppCompatActivity) || ((AppCompatActivity) context).isFinishing()) {
                return;
            }
            VVpVRy.zPJpxWz(context.getApplicationContext()).pIeOLUO0(str).oFBLnx7(imageView);
        } catch (IllegalArgumentException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUpiConsentCheckbox(String str) {
        if (UpiUtils.isToShowUpiConsent(str)) {
            this.upiCheckboxLayoutVisibility.set(0);
            this.upiCheckboxChecked.set(true);
            this.upiConsentBoxText.set(this.mContext.getString(R.string.pg_upi_consent_text, getLastChannelSelected().getChannelDisplayName() == null ? getLastChannelSelected().getChannelCode() : getLastChannelSelected().getChannelDisplayName()));
        } else {
            hideUpiConsentCheckbox();
            if (PaymentCalcUtils.isUpiOverAllLimitExhaust()) {
                return;
            }
            showUpiPayOption();
        }
    }

    private void showUpiPayOption() {
        if (getLastChannelSelected() != null) {
            this.otherSelectedVpa = UpiUtils.isToShowUpiPayOption(getLastChannelSelected().getChannelCode(), this.mContext);
            setUpiEncouragementStripText(false, "");
            if (DirectPaymentBL.getInstance().isBankOffersAvailable() && this.otherSelectedVpa != null && MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().containsKey(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT)) {
                String str = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo().get(SDKConstants.KEY_UPI_ENCOURAGEMENT_OFFER_TEXT);
                Objects.requireNonNull(str);
                if (str.equalsIgnoreCase("Y")) {
                    ApplyPromoResponse.PaymentOffer paymentOffer = ApiSession.getInstance().getPaymentOffer(UpiUtils.buildUpiPaymentOption(this.otherSelectedVpa));
                    if (OfferPromoUtils.isFetchedOfferValid(paymentOffer)) {
                        setUpiEncouragementStripText(true, paymentOffer.getPromotext());
                    }
                }
            }
        }
    }

    public void bankSelected(PayChannelOptions payChannelOptions) {
        hideUpiConsentCheckbox();
        hideUpiPayOption();
        this.lastChannelSelected = payChannelOptions;
        setSelectedInstrument(payChannelOptions);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        if (getLastChannelSelected() != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(getLastChannelSelected().getChannelCode());
            this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent(PayMethodType.NET_BANKING.name(), null, arrayList, null, null, Double.valueOf(getTotalInstantDiscount()), null);
        }
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(PaymentCalcUtils.getDiffAmount() + "");
        paymentOption.setPayMethod(PayMethodType.NET_BANKING.name());
        paymentOption.setBankCode(getLastChannelSelected().getChannelCode());
        paymentOption.setIssuingBank(getLastChannelSelected().getChannelCode());
        paymentOption.setApplySubvention(false);
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        return paymentOption;
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.BottomSheetCloseListener
    public void closeBottomSheet() {
        setLastChannelSelected(null);
        refreshLayout();
        ((InstrumentActivity) this.mContext).getSupportFragmentManager().fJF5ikJ();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
        this.listener.onProceedClick(new TransactionProcessor(appCompatActivity, null));
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        setPaySecurelyText();
    }

    public AllNetBankingListViewModel getAllNetBankingListViewModel() {
        NetBankingProvidersFragment netBankingProvidersFragment = this.netBankingProvidersFragment;
        if (netBankingProvidersFragment == null) {
            return null;
        }
        return netBankingProvidersFragment.getAllNetBankingListViewModel();
    }

    public PayChannelOptions getLastChannelSelected() {
        return this.lastChannelSelected;
    }

    public NetBankingProvidersFragment getNetBankingProvidersFragment() {
        return this.netBankingProvidersFragment;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.NET_BANKING.name();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ProceedButtonState getProceedButtonState(boolean z10) {
        ProceedButtonState proceedButtonState = super.getProceedButtonState(z10);
        proceedButtonState.setBankCode(getLastChannelSelected() != null ? getLastChannelSelected().getChannelCode() : "");
        proceedButtonState.setPaymentType(PayMethodType.NET_BANKING.name());
        return proceedButtonState;
    }

    public String getSelectedChannelCode() {
        PayChannelOptions payChannelOptions = this.lastChannelSelected;
        return payChannelOptions != null ? payChannelOptions.getChannelCode() : "";
    }

    public Object getVerifyResponseModel() {
        return ConvenienceFeeController.INSTANCE.getInstance().getVerifyResponseModel(getUpdatedPaymentIntent());
    }

    public void goForTransaction(TransactionProcessor transactionProcessor) {
        if (checkValidatePromoText()) {
            return;
        }
        HashMap<String, String> nBTranscationParam = PayUtility.getNBTranscationParam(PayMethodType.NET_BANKING.name(), getSelectedChannelCode());
        PaytmAssistParams paytmAssistParams = new PaytmAssistParams();
        if (!TextUtils.isEmpty(getSelectedChannelCode())) {
            paytmAssistParams.setBankCode(getSelectedChannelCode());
        }
        paytmAssistParams.setPayType("NB");
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.mContext, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), nBTranscationParam);
        if (!TextUtils.isEmpty(getSelectedChannelCode())) {
            paymentInstrument.setBankCode(getSelectedChannelCode());
        }
        paymentInstrument.setPayType("NB");
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_NETBANKING);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS_REDIRECTION);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentType("Net banking");
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setAssistParams(paytmAssistParams);
        transactionProcessor.setOfferBody(getPaymentOffer());
        transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
        transactionProcessor.startTransaction();
        if (this.upiCheckboxLayoutVisibility.get() == 0) {
            makeUpiConsentApiRequest(getSelectedChannelCode(), this.upiCheckboxChecked.get());
        }
        NetBankingProvidersFragment netBankingProvidersFragment = this.netBankingProvidersFragment;
        if (netBankingProvidersFragment == null || !netBankingProvidersFragment.isVisible()) {
            return;
        }
        hideUpiConsentCheckbox();
        setLastChannelSelected(null);
        this.netBankingProvidersFragment.dismiss();
        ((InstrumentActivity) this.mContext).getSupportFragmentManager().fJF5ikJ();
    }

    public boolean isAllNetBankingFragment() {
        return this.isAllNetBankingFragment;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isChargesFetchAble() {
        return getLastChannelSelected() != null;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isOfferFetchAble() {
        return getLastChannelSelected() != null;
    }

    public void makeUpiConsentApiRequest(String str, boolean z10) {
        NativeSDKRepository.INSTANCE.getInstance().makeUpiConsentApiCall(str, z10);
    }

    public void onShowOtherBankClick() {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.OTHER_OPTION_NB, SDKConstants.NET_BANKING, ""));
        MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).eLbhX59K(this.broadcastReceiver, new IntentFilter(SDKConstants.NET_BANKING_ACTION_FILTER));
        this.isBroadcastRegistered = true;
        setLastChannelSelected(null);
        this.netBankingProvidersFragment = NetBankingProvidersFragment.getInstance(false, false, true, this);
        ((InstrumentActivity) this.mContext).getSupportFragmentManager().rtsRj().eLbhX59K(R.id.fragment_container, this.netBankingProvidersFragment, NetBankingProvidersFragment.TAG).oZ7qYn(NetBankingProvidersFragment.class.getSimpleName()).qLLw0g();
        this.netBankingProvidersFragment.setListener(this.listener);
        this.isAllNetBankingFragment = true;
    }

    public void refreshLayout() {
        setPaySecurelyText();
        if (TextUtils.isEmpty(getSelectedChannelCode())) {
            hideUpiConsentCheckbox();
        } else {
            showUpiConsentCheckbox(getSelectedChannelCode());
        }
    }

    public void setBankListVisible() {
        if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
            DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
        }
        showHideBankList(true);
        PayUtility.sendDefaultPaymodeGAEvent();
        PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
    }

    public void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    public void setLastChannelSelected(PayChannelOptions payChannelOptions) {
        this.lastChannelSelected = payChannelOptions;
    }

    public void setSelectedInstrument(PayChannelOptions payChannelOptions) {
        clearChargesAndOffer();
        SelectedInstrument selectedInstrument = new SelectedInstrument();
        this.selectedInstrument = selectedInstrument;
        PaymentModes paymentModes = this.netBanking;
        if (paymentModes != null) {
            selectedInstrument.setPrimaryName(paymentModes.getDisplayNameRegional());
        } else {
            selectedInstrument.setPrimaryName(PayMethodType.NET_BANKING.name());
        }
        this.selectedInstrument.setSecondaryName(payChannelOptions.getChannelNameRegional());
        this.selectedInstrument.setBaseViewModel(this);
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_NB_BANK_SELECTED, payChannelOptions.getChannelCode()));
        }
        this.isOtherBankSelected = false;
        DirectPaymentBL.getInstance().setSelectedInstrument(this.selectedInstrument);
        this.listener.closeCachierSheet();
        if (payChannelOptions.getDownTimeBankInfo() != null) {
            this.downtimeVisibility.set(0);
            this.listener.showDowntimeMessage(payChannelOptions.getDownTimeBankInfo());
            this.lastChannelSelected = payChannelOptions;
            if (payChannelOptions.getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
                return;
            }
        } else {
            this.downtimeVisibility.set(8);
        }
        fetchChargesAndOffer();
        showUpiConsentCheckbox(getSelectedChannelCode());
    }

    public void setUpiEncouragementStripListener(UpiEncouragementStripListener upiEncouragementStripListener) {
        this.upiEncouragementStripListener = upiEncouragementStripListener;
    }

    public void setUpiEncouragementStripText(boolean z10, String str) {
        VpaBankAccountDetail vpaBankAccountDetail = this.otherSelectedVpa;
        if (vpaBankAccountDetail != null && vpaBankAccountDetail.getPerTxnLimit() != null && !TextUtils.isEmpty(this.otherSelectedVpa.getPerTxnLimit().toString()) && PaymentCalcUtils.isUpiLimitLessThanDiffAmount(this.otherSelectedVpa.getPerTxnLimit().toString())) {
            hideUpiPayOption();
            return;
        }
        if (!DeviceInfoUtils.isPaytmApp(this.mContext) || !PaymentModeUtils.isUpiPushEnabled() || this.otherSelectedVpa == null) {
            hideUpiPayOption();
            return;
        }
        if (GTMLoader.getBoolean(SDKConstants.PG_SHOULD_SHOW_UPI_ENCOURAGEMENT_STRIP, false)) {
            this.upiPayOptionVisibility.set(0);
            if (DirectPaymentBL.getInstance().isAddMoney()) {
                this.upiPayOptionText.set(ViewKeyboardUtils.getUPIEncouragementStripSpannable(this.mContext, "", z10, this.upiEncouragementStripListener, true));
            } else {
                this.upiPayOptionText.set(ViewKeyboardUtils.getUPIEncouragementStripSpannable(this.mContext, getLastChannelSelected().getChannelDisplayName() == null ? getLastChannelSelected().getChannelCode() : getLastChannelSelected().getChannelDisplayName(), z10, this.upiEncouragementStripListener, false));
            }
        }
    }

    public void showHideBankList(boolean z10) {
        if (!z10) {
            hideUpiConsentCheckbox();
            clearChargesAndOffer();
            setSelected(false);
            this.showOtherBankVisiblity.set(8);
            this.listener.changeArrowIcon(false);
            DirectPaymentBL.getInstance().setPaytmBaseView(null);
            this.radioChecked.set(false);
            this.netBankingBankListVisiblity.set(8);
            return;
        }
        this.netBankingBankListVisiblity.set(0);
        this.showOtherBankVisiblity.set(0);
        this.listener.onBankListVisible();
        this.listener.changeArrowIcon(true);
        this.radioChecked.set(true);
        if (getLastChannelSelected() != null) {
            showUpiConsentCheckbox(getSelectedChannelCode());
            fetchChargesAndOffer();
        } else {
            hideUpiConsentCheckbox();
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, SDKConstants.AI_KEY_NB, "YES"));
            if ("ADDANDPAY".equals(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_ADDANDPAY_CLICKED, SDKConstants.AI_KEY_NB));
            }
        }
    }

    public void unregisterReceiver() {
        try {
            if (this.isBroadcastRegistered) {
                MY3jR.aXYSYCVY(this.mContext.getApplicationContext()).osx7Pl0E(this.broadcastReceiver);
            }
        } catch (Exception unused) {
            LogUtility.e("NetBankingViewModel", "unregistering failed.");
        }
    }
}
