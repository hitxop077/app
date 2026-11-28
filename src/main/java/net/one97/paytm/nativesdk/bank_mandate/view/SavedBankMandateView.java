package net.one97.paytm.nativesdk.bank_mandate.view;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.paytm.utility.imagelib.VVpVRy;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.UpiPushCallbackListener;
import net.one97.paytm.nativesdk.bank_mandate.adapter.BankMandateAuthenticateAdapter;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.BankMandatePTCModel;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.MandateAccountDetails;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.bank_mandate.listeners.BankMandateAuthListener;
import net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.SavedMandateViewModel;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.databinding.SavedMandateLayoutBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.widget.MultipleLineNotifier;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedBankMandateView extends PGBaseView implements MandateViewActionListener, UpiPushCallbackListener.CheckBalanceListener {
    private String authType;
    protected double mAvailableBalance;
    private boolean mBankNameIsAlreadyMultiline;
    private ViewGroup parentViewGroup;
    private PaymentModes paymentModes;
    private SavedMandateLayoutBinding savdMdDataBindingUtil;
    private SavedMandateBanksItem savedMandateDetails;
    private SavedMandateViewModel savedMandateViewModel;
    VpaBankAccountDetail similarVPA;

    public SavedBankMandateView(Context context, SavedMandateBanksItem savedMandateBanksItem, PaymentModes paymentModes, Instruments instruments, ViewGroup viewGroup) {
        super(instruments, context);
        this.authType = "";
        this.mBankNameIsAlreadyMultiline = false;
        this.parentViewGroup = null;
        this.context = context;
        this.savedMandateDetails = savedMandateBanksItem;
        this.paymentModes = paymentModes;
        this.savedMandateViewModel = new SavedMandateViewModel(context, this);
        this.parentViewGroup = viewGroup;
    }

    private Boolean checkIfVpaPresentWithRefId(SavedMandateBanksItem savedMandateBanksItem) {
        if (UpiUtils.getAllVpas() != null && UpiUtils.getAllVpas().size() > 0) {
            for (VpaBankAccountDetail vpaBankAccountDetail : UpiUtils.getAllVpas()) {
                if (vpaBankAccountDetail.getAccRefId().equals(savedMandateBanksItem.getAccRefId()) && vpaBankAccountDetail.getMpinSet().equals("Y")) {
                    this.similarVPA = vpaBankAccountDetail;
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }

    private void hideCheckBalanceLoader() {
        ViewKeyboardUtils.stopAnimation(this.savdMdDataBindingUtil.ltvLoadingCheckbalance);
        this.savdMdDataBindingUtil.ltvLoadingCheckbalance.setVisibility(8);
        this.savdMdDataBindingUtil.tvCheckBalance.setVisibility(0);
    }

    private void initView(final SavedMandateLayoutBinding savedMandateLayoutBinding, final SavedMandateBanksItem savedMandateBanksItem) {
        Context context = this.context;
        if (context != null && savedMandateBanksItem != null) {
            savedMandateLayoutBinding.rbBankName.setText(SDKUtility.getTitleForSavedMandate(context, savedMandateBanksItem));
        }
        savedMandateLayoutBinding.rbBankName.setOnMultipleLineNotifier(new MultipleLineNotifier() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView.1
            @Override // net.one97.paytm.nativesdk.widget.MultipleLineNotifier
            public void becameMultiLine() {
                if (SavedBankMandateView.this.mBankNameIsAlreadyMultiline || savedMandateBanksItem == null) {
                    return;
                }
                savedMandateLayoutBinding.txtAccount.setVisibility(0);
                savedMandateLayoutBinding.rbBankName.setText(savedMandateBanksItem.getChannelName());
                savedMandateLayoutBinding.rbBankName.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                savedMandateLayoutBinding.txtAccount.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_nach_logo, 0);
                if (TextUtils.isEmpty(savedMandateBanksItem.getMaskedAccountNumber()) || savedMandateBanksItem.getMaskedAccountNumber().length() <= 4) {
                    savedMandateLayoutBinding.txtAccount.setText(((PaytmBaseView) SavedBankMandateView.this).context.getResources().getString(R.string.pg_saved_e_nach_multiline_title, savedMandateBanksItem.getMaskedAccountNumber()));
                } else {
                    savedMandateLayoutBinding.txtAccount.setText(((PaytmBaseView) SavedBankMandateView.this).context.getResources().getString(R.string.pg_saved_e_nach_multiline_title, savedMandateBanksItem.getMaskedAccountNumber().substring(savedMandateBanksItem.getMaskedAccountNumber().length() - 4)));
                }
                SavedBankMandateView.this.mBankNameIsAlreadyMultiline = true;
            }
        });
        VVpVRy.zPJpxWz(this.context).pIeOLUO0(savedMandateBanksItem.getIconUrl()).oFBLnx7(savedMandateLayoutBinding.ivSavedMandateBank);
        savedMandateLayoutBinding.rbCheck.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                if (z10) {
                    SavedBankMandateView.this.setSelected(true);
                    SavedBankMandateView.this.selectedView();
                    SavedBankMandateView.this.savedMandateViewModel.setPaySecurelyText();
                    if (savedMandateBanksItem.getMandateAuthMode() == null || savedMandateBanksItem.getMandateAuthMode().size() <= 0) {
                        return;
                    }
                    savedMandateLayoutBinding.includeAuthUsingViewSaved.clBankEMandateAuth.setVisibility(0);
                    BankMandateAuthenticateAdapter bankMandateAuthenticateAdapter = new BankMandateAuthenticateAdapter(((PaytmBaseView) SavedBankMandateView.this).context, savedMandateBanksItem.getMandateAuthMode(), new BankMandateAuthListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView.2.1
                        @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.BankMandateAuthListener
                        public void onAuthTypeSelected(String str) {
                            SavedBankMandateView.this.authType = str;
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            savedMandateLayoutBinding.includeAuthUsingViewSaved.tvAuthenticateUsing.setTextColor(SafeColors.color(((PaytmBaseView) SavedBankMandateView.this).context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_primary_medium));
                        }
                    });
                    savedMandateLayoutBinding.includeAuthUsingViewSaved.rvBankEMandateAuthList.setHasFixedSize(true);
                    savedMandateLayoutBinding.includeAuthUsingViewSaved.rvBankEMandateAuthList.setLayoutManager(new LinearLayoutManager(((PaytmBaseView) SavedBankMandateView.this).context, 0, false));
                    savedMandateLayoutBinding.includeAuthUsingViewSaved.rvBankEMandateAuthList.setAdapter(bankMandateAuthenticateAdapter);
                }
            }
        });
        savedMandateLayoutBinding.clMainSavedMandate.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                savedMandateLayoutBinding.rbCheck.setChecked(true);
                savedMandateLayoutBinding.clMainSavedMandate.setClickable(false);
                PayUtility.sendDefaultPaymodeGAEvent();
                PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
                PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            }
        });
        savedMandateLayoutBinding.tvCheckBalance.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SavedBankMandateView savedBankMandateView = SavedBankMandateView.this;
                savedBankMandateView.getBalance(savedBankMandateView.similarVPA);
            }
        });
        if (checkIfVpaPresentWithRefId(savedMandateBanksItem).booleanValue()) {
            savedMandateLayoutBinding.llCheckBalanceContainer.setVisibility(0);
        } else {
            savedMandateLayoutBinding.llCheckBalanceContainer.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProceedButtonClicked$0(BankMandatePTCModel bankMandatePTCModel) {
        if (bankMandatePTCModel != null) {
            MandateAccountDetails mandateAccountDetails = new MandateAccountDetails();
            mandateAccountDetails.setChannelName(this.savedMandateDetails.getChannelName());
            mandateAccountDetails.setAccountNumber(this.savedMandateDetails.getMaskedAccountNumber());
            mandateAccountDetails.setIfsc(bankMandatePTCModel.getBankIfsc());
            mandateAccountDetails.setIconUrl(this.savedMandateDetails.getIconUrl());
            mandateAccountDetails.setAccountType(this.savedMandateDetails.getAccountType());
            mandateAccountDetails.setMandateType(SDKConstants.SAVED_MANDATE);
            mandateAccountDetails.setAuthType(this.authType);
            mandateAccountDetails.setPaymentMode(this.paymentModes.getPaymentMode());
            new BankMandateSubscriptionDetailsFragment();
            BankMandateSubscriptionDetailsFragment bankMandateSubscriptionDetailsFragmentNewInstance = BankMandateSubscriptionDetailsFragment.newInstance(mandateAccountDetails);
            enableDisableAccessibility(Boolean.FALSE);
            ((InstrumentActivity) this.context).getSupportFragmentManager().rtsRj().eLbhX59K(R.id.fragment_container, bankMandateSubscriptionDetailsFragmentNewInstance, BankMandateSubscriptionDetailsFragment.TAG).oZ7qYn(null).qLLw0g();
            bankMandateSubscriptionDetailsFragmentNewInstance.setListener(this);
        }
    }

    private void showCheckBalanceLoader() {
        ViewKeyboardUtils.startAnimation(this.savdMdDataBindingUtil.ltvLoadingCheckbalance);
        this.savdMdDataBindingUtil.ltvLoadingCheckbalance.setVisibility(0);
        this.savdMdDataBindingUtil.tvCheckBalance.setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void clearAllSelection() {
        this.authType = "";
        this.savdMdDataBindingUtil.clMainSavedMandate.setClickable(true);
        this.savdMdDataBindingUtil.includeAuthUsingViewSaved.clBankEMandateAuth.setVisibility(8);
        this.savdMdDataBindingUtil.svdMandatePayButton.getRoot().setVisibility(8);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        this.savdMdDataBindingUtil.rbCheck.setChecked(false);
        if (MerchantBL.getMerchantInstance().isZeroSubscriptionFlow && DirectPaymentBL.getInstance().getPaytmBaseView() != null && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof SavedBankMandateView)) {
            DirectPaymentBL.getInstance().setPaytmBaseView(null);
        }
        setSelected(false);
        clearAllSelection();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.savedMandateViewModel.updateProceedButtonState(true);
    }

    public void disableView(boolean z10) {
        setDisabled(true);
        this.savdMdDataBindingUtil.rbCheck.setChecked(false);
        this.savdMdDataBindingUtil.tvInsufficientBalance.setVisibility(0);
        if (this.mAvailableBalance == 0.0d) {
            this.savdMdDataBindingUtil.llCheckBalanceContainer.setVisibility(8);
        } else {
            this.savdMdDataBindingUtil.llCheckBalanceContainer.setVisibility(0);
        }
        this.savdMdDataBindingUtil.tvInsufficientBalance.setAlpha(1.0f);
        this.savdMdDataBindingUtil.clMainSavedMandate.setClickable(false);
        this.savdMdDataBindingUtil.clMainSavedMandate.setAlpha(0.4f);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.savedMandateViewModel.updateProceedButtonState(false);
    }

    public void getBalance(VpaBankAccountDetail vpaBankAccountDetail) {
        if (PaytmSDK.getUpiCallBackListener() != null) {
            PaytmSDK.getUpiCallBackListener().checkBalance((Activity) this.context, vpaBankAccountDetail.getAccRefId(), 233, this, "PG", !this.savedMandateViewModel.isBioAuthApplicable);
        }
    }

    public SavedMandateBanksItem getSavedMandateDetails() {
        return this.savedMandateDetails;
    }

    public PaytmBaseView getSavedMandateView() {
        SavedMandateLayoutBinding savedMandateLayoutBinding = (SavedMandateLayoutBinding) androidx.databinding.W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.saved_mandate_layout, null, false);
        this.savdMdDataBindingUtil = savedMandateLayoutBinding;
        this.view = savedMandateLayoutBinding.getRoot();
        InstrumentProceedButton instrumentProceedButton = this.savdMdDataBindingUtil.svdMandatePayButton.proceedButton;
        this.instrumentProceedButton = instrumentProceedButton;
        instrumentProceedButton.registerProceedButtonLifecycle((RkdvoZ) this.context);
        SavedMandateBanksItem savedMandateBanksItem = this.savedMandateDetails;
        if (savedMandateBanksItem != null) {
            initView(this.savdMdDataBindingUtil, savedMandateBanksItem);
        }
        return this;
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void onCloseClick() {
        enableDisableAccessibility(Boolean.TRUE);
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onError(int i10, String str, boolean z10) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, this.similarVPA.getBank(), "UPI", "failure", "", "", ""));
        hideCheckBalanceLoader();
        if (this.context == null || TextUtils.isEmpty(str) || !z10 || !isSelected()) {
            return;
        }
        if (i10 != 4) {
            Toast.makeText(this.context, str, 0).show();
        } else if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onSessionExpire(null);
        }
    }

    @Override // net.one97.paytm.nativesdk.app.UpiPushCallbackListener.CheckBalanceListener
    public void onFetchBalanceSuccess(String str) {
        String string;
        if (this.context == null) {
            return;
        }
        hideCheckBalanceLoader();
        try {
            this.mAvailableBalance = Double.parseDouble(str);
            updateCheckBalanceLayout();
            this.savdMdDataBindingUtil.tvCheckBalance.setText(Html.fromHtml(this.context.getString(R.string.pg_nativesdk_balance, AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount(this.mAvailableBalance)))).toString());
            this.savdMdDataBindingUtil.tvCheckBalance.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium));
            this.savdMdDataBindingUtil.tvCheckBalance.setOnClickListener(null);
            if (PaymentCalcUtils.isPayableAmountGreaterThanOwnedMoney(str, PaymentCalcUtils.isHybridCase(), 0.0d, VerticalFeeUtility.INSTANCE.getPlatformFee())) {
                string = this.context.getString(R.string.pg_native_sufficent_balance);
            } else {
                string = this.context.getString(R.string.pg_native_insufficent_balance);
                disableView(true);
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_CHECK_BALANCE_ACTION, this.similarVPA.getBank(), "UPI", "success", string, "", ""));
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        try {
            if (TextUtils.isEmpty(this.authType)) {
                this.savdMdDataBindingUtil.includeAuthUsingViewSaved.tvAuthenticateUsing.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNegativeStrong, R.color.pg_text_negative_strong));
                return;
            }
            if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo() == null || this.context == null) {
                return;
            }
            this.savedMandateViewModel.getBankMandatePTCModel(this.savedMandateDetails, this.authType, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo(), this.paymentModes).observe((RkdvoZ) this.context, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.JQAVH
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    this.njNibPNp.lambda$onProceedButtonClicked$0((BankMandatePTCModel) obj);
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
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

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        PaymentModeUtils.updatePaymentOptionChangedHashmap(this, SDKConstants.GA_KEY_SAVED_CARDS);
        setSelected(true);
        PaytmBaseView.isOnceClicked = true;
        this.savdMdDataBindingUtil.rbCheck.setChecked(true);
        this.savdMdDataBindingUtil.clMainSavedMandate.setClickable(false);
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void scrollTo(final View view) {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.SavedBankMandateView.5
            @Override // java.lang.Runnable
            public void run() {
                View view2 = view;
                if (view2 == null || view2.getParent() == null || ((ViewGroup) view.getParent()) == null) {
                    return;
                }
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                ((PaytmBaseView) SavedBankMandateView.this).instruments.getScrollView().fIz14cTt(0, iArr[1] - 200, 800);
            }
        }, 200L);
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void selectedView() {
        this.savdMdDataBindingUtil.svdMandatePayButton.getRoot().setVisibility(0);
        DirectPaymentBL.getInstance().closeOpnedView();
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        PaytmBaseView.isOnceClicked = true;
        scrollTo(this.parentViewGroup);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void startCheckingOfferAnimation() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void stopCheckingOfferAnimation() {
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void updateCheckBalanceLayout() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void changeOfferTextBgColor(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void setAmount(String str) {
    }
}
