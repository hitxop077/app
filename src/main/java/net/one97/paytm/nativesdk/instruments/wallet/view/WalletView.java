package net.one97.paytm.nativesdk.instruments.wallet.view;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.W7Cnq5;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import com.pairip.VMRunner;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.databinding.WalletLytInstrumentInfoBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.InstrumentsSelectionManager;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiView;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener;
import net.one97.paytm.nativesdk.instruments.wallet.viewmodel.ToolbarState;
import net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletToolbarViewModel;
import net.one97.paytm.nativesdk.instruments.wallet.viewmodel.WalletViewModel;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.walletOtp.IOTPEventDispatcher;
import net.one97.paytm.nativesdk.walletOtp.view.OtpView;
import net.one97.paytm.nativesdk.walletOtp.view.SubscriptionOtpBottomSheet;
import net.one97.paytm.nativesdk.widget.BreakLineTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class WalletView extends PGBaseView implements WalletListener, OtpView.OtpViewWatcher, IOTPEventDispatcher {
    private static final String TAG = "WalletView";
    private final BroadcastReceiver broadcastReceiver;
    private boolean isSubsWalletViewDisabled;
    private boolean isValid;
    private boolean isWalletInDisabledCategory;
    private ProceedButtonInfo mProceedButtonInfo;
    private final BroadcastReceiver networkConnectivityReceiver;
    private int resendCount;
    private WalletLytInstrumentInfoBinding walletLytInstrumentInfoBinding;
    private WalletToolbarViewModel walletToolbarViewModel;
    private WalletViewModel walletViewModel;

    public WalletView(Context context, Instruments instruments, boolean z10) {
        super(instruments, context);
        this.broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.WalletView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                VMRunner.invoke("zOyIPVah9A3iTkgs", new Object[]{this, context2, intent});
            }
        };
        this.networkConnectivityReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.WalletView.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if ("android.net.conn.CONNECTIVITY_CHANGE".equalsIgnoreCase(intent.getAction()) && NetworkUrlUtils.isNetworkAvailable(context2) && WalletView.this.walletViewModel != null && WalletView.this.walletViewModel.isWalletSelected() && PaymentCalcUtils.getFlowTypeWallet().equals("NONE")) {
                    WalletView.this.fetchChargesAndOffer();
                }
            }
        };
        this.isValid = z10;
        registerBroadcast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableDisableView(boolean z10) {
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && !PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY") && DirectPaymentBL.getInstance().isUpiOnBoarded() && DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
            z10 = false;
        }
        if (z10) {
            this.walletLytInstrumentInfoBinding.tvPrimaryInfo.setAlpha(1.0f);
            this.walletLytInstrumentInfoBinding.tvSecondaryInfo.setAlpha(1.0f);
            this.walletLytInstrumentInfoBinding.cbWalletView.setAlpha(1.0f);
            this.walletLytInstrumentInfoBinding.ivWalletIcon.setAlpha(1.0f);
            this.walletLytInstrumentInfoBinding.clWalletView.setClickable(true);
            this.walletLytInstrumentInfoBinding.clWalletView.setFocusable(true);
            this.walletLytInstrumentInfoBinding.clWalletView.setEnabled(true);
            BreakLineTextView breakLineTextView = this.walletLytInstrumentInfoBinding.tvPrimaryInfo;
            breakLineTextView.setContentDescription(breakLineTextView.getText());
            this.walletLytInstrumentInfoBinding.cbWalletView.setImportantForAccessibility(1);
            this.walletLytInstrumentInfoBinding.tvSecondaryInfo.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong));
            WalletViewModel walletViewModel = this.walletViewModel;
            if (walletViewModel != null) {
                walletViewModel.setBalanceText();
                this.walletViewModel.setDisable(false);
                setDisabled(false);
                return;
            }
            return;
        }
        this.isSubsWalletViewDisabled = true;
        this.walletLytInstrumentInfoBinding.cbWalletView.setAlpha(0.4f);
        this.walletLytInstrumentInfoBinding.ivWalletIcon.setAlpha(0.4f);
        this.walletLytInstrumentInfoBinding.clWalletView.setClickable(false);
        this.walletLytInstrumentInfoBinding.clWalletView.setFocusable(false);
        this.walletLytInstrumentInfoBinding.clWalletView.setEnabled(false);
        BreakLineTextView breakLineTextView2 = this.walletLytInstrumentInfoBinding.tvPrimaryInfo;
        breakLineTextView2.setContentDescription(this.context.getString(R.string.pg_disable_wallet, breakLineTextView2.getText()));
        this.walletLytInstrumentInfoBinding.cbWalletView.setImportantForAccessibility(2);
        this.walletLytInstrumentInfoBinding.tvSecondaryInfo.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong));
        if (this.walletViewModel != null) {
            if (DirectPaymentBL.getInstance().isWalletInDisabledCategory()) {
                this.walletViewModel.mSecondaryInformation.set(this.context.getString(R.string.pg_insufficient_text));
            } else if (this.walletViewModel.isWalletInactive()) {
                this.walletViewModel.setBalanceText();
            } else if (this.walletViewModel.isLimitExhaust()) {
                this.walletViewModel.setBalanceText();
                this.walletLytInstrumentInfoBinding.tvSecondaryInfo.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNeutralMedium, R.color.pg_text_primary_medium));
                this.walletLytInstrumentInfoBinding.tvLimitExhaust.setVisibility(0);
            } else {
                this.walletViewModel.mSecondaryInformation.set(this.context.getString(R.string.pg_insufficient_text, String.valueOf(PaymentCalcUtils.getWalletBalance(true))));
            }
            this.walletViewModel.setDisable(true);
            setDisabled(true);
        }
    }

    private boolean isTenureSelected() {
        if (!this.isValid || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() || DirectPaymentBL.getInstance().isRemainingAmountInDecimals() || !DirectPaymentBL.getInstance().isMultiItemEmiFlow()) {
            return false;
        }
        if (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof EmiView) {
            return ((EmiView) DirectPaymentBL.getInstance().getPaytmBaseView()).isTenureSelected();
        }
        if (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof SavedCardView) {
            return ((SavedCardView) DirectPaymentBL.getInstance().getPaytmBaseView()).isTenureSelected();
        }
        if (DirectPaymentBL.getInstance().getLastSelectedEmiSavedView() != null) {
            return ((SavedCardView) DirectPaymentBL.getInstance().getPaytmBaseView()).isTenureSelected();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getWalletView$0(View view) {
        selectWallet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getWalletView$1(CompoundButton compoundButton, boolean z10) {
        this.walletViewModel.onWalletCheckChanged(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetWalletToOldState$3() {
        InstrumentProceedButton instrumentProceedButton;
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey());
        if (PaymentModeUtils.isDebitCreditFrozen(instrument) || PaymentModeUtils.isWalletInActive(instrument)) {
            View view = this.view;
            int i10 = R.id.rl_wallet_error;
            view.findViewById(i10).setBackgroundColor(0);
            int iConvertDpToPixel = ViewKeyboardUtils.convertDpToPixel(this.context, 0);
            int iConvertDpToPixel2 = ViewKeyboardUtils.convertDpToPixel(this.context, 0);
            this.view.findViewById(i10).setPadding(iConvertDpToPixel, iConvertDpToPixel2, iConvertDpToPixel, iConvertDpToPixel2);
            this.walletLytInstrumentInfoBinding.tvWalletError.setTextAppearance(R.style.error_appearance);
            this.walletViewModel.setWalletInitialState();
        } else {
            this.view.findViewById(R.id.rl_wallet_error).setVisibility(8);
        }
        instrument.getIsActive().setStatus(Boolean.FALSE);
        disableView(true);
        this.walletToolbarViewModel.disableStickyToolbarWallet();
        this.walletViewModel.payMethodSelected();
        DirectPaymentBL.getInstance().setReactivationFlow(false);
        if (!PaymentModeUtils.is_NONE_FLOW() || (instrumentProceedButton = this.instrumentProceedButton) == null) {
            return;
        }
        instrumentProceedButton.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setWalletToActiveState$2() {
        if (DirectPaymentBL.getInstance().isReactivated()) {
            DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey()).getIsActive().setStatus(Boolean.TRUE);
            this.view.findViewById(R.id.rl_wallet_error).setBackgroundColor(0);
            this.walletViewModel.setWalletMsgForReactivationGONE();
            this.walletViewModel.setPaySecurelyText();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetWalletToOldState() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$resetWalletToOldState$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectWallet() {
        if (isTenureSelected()) {
            showTenureDialog();
        } else {
            this.walletViewModel.payMethodSelected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWalletToActiveState() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$setWalletToActiveState$2();
            }
        });
    }

    private void showTenureDialog() {
        Context context = this.context;
        int i10 = R.string.pg_native_uncheck_balance_select_emi_tenure_to_proceed_new;
        int i11 = R.string.pg_configured_balance_display_name;
        String string = context.getString(i10, context.getString(i11));
        if (!this.walletLytInstrumentInfoBinding.cbWalletView.isChecked()) {
            Context context2 = this.context;
            string = context2.getString(R.string.pg_native_select_balance_select_emi_tenure_to_proceed_new, context2.getString(i11));
        }
        Context context3 = this.context;
        DialogUtility.showTwoButtonDialogNew(context3, context3.getString(R.string.pg_native_are_you_sure), string, this.context.getString(R.string.pg_ok), this.context.getString(R.string.pg_cancel), new SetOnAlertButtonListeners() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.WalletView.4
            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onPositiveClicked() {
                WalletView.this.walletViewModel.payMethodSelected();
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnAlertButtonListeners
            public void onNegativeClicked() {
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void changeOutsidePaytmWallet(boolean z10) {
        this.walletToolbarViewModel.selectInstrument(z10, ToolbarState.WalletView.INSTANCE);
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void closeCachierSheet() {
        this.instruments.closeCashierSheet();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            this.walletViewModel.payMethodSelected();
        } else if (DirectPaymentBL.getInstance().isSubsCriptionFlowWrapper() && "ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) && !DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
            this.walletViewModel.hideOtpView();
            this.walletViewModel.payMethodSelected();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void deselectView() {
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || (DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().isWalletOnly() && "ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable()))) {
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("VVIP deselectView ADDANDPAY");
            return;
        }
        if (PaymentCalcUtils.isOnlyWalletPresent() || PaymentCalcUtils.isOnlyWalletEnabled()) {
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("VVIP deselectView " + PaymentCalcUtils.isOnlyWalletEnabled() + " " + PaymentCalcUtils.isOnlyWalletEnabled());
            return;
        }
        PayUtility.sendDefaultPaymodeGAEvent();
        this.walletToolbarViewModel.selectInstrument(false, ToolbarState.WalletView.INSTANCE);
        this.walletLytInstrumentInfoBinding.cbWalletView.setChecked(false);
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (directPaymentBL.isSubsCriptionFlowWrapper() && directPaymentBL.getPaymentFlowAvailable().equals("ADDANDPAY")) {
            this.walletViewModel.getProceedButtonState(false, this.context.getString(R.string.pg_amount_pay));
        }
        if (DirectPaymentBL.getInstance().getPaytmBaseView() != null && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof WalletView) && !PaymentCalcUtils.isHybridSupported()) {
            DirectPaymentBL.getInstance().setPaytmBaseView(null);
        }
        setSelected(false);
        this.walletViewModel.setSelected(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void disableView(boolean z10) {
        enableDisableView(!z10);
        changeBehaviour(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.walletViewModel.getVerifyResponseModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaytmBaseView getWalletView(PaymentModes paymentModes, InstrumentsSelectionManager instrumentsSelectionManager) {
        p724xq.RFQ3AA8 rfq3aa8 = p724xq.RFQ3AA8.eszJ2B0a;
        rfq3aa8.eszJ2B0a("VVIP getWalletView");
        WalletLytInstrumentInfoBinding walletLytInstrumentInfoBinding = (WalletLytInstrumentInfoBinding) W7Cnq5.oZ7qYn((LayoutInflater) this.context.getSystemService("layout_inflater"), R.layout.wallet_lyt_instrument_info, null, true);
        this.walletLytInstrumentInfoBinding = walletLytInstrumentInfoBinding;
        this.view = walletLytInstrumentInfoBinding.getRoot();
        this.walletViewModel = new WalletViewModel(this.context, paymentModes, this, this.isValid, instrumentsSelectionManager);
        Context context = this.context;
        this.walletToolbarViewModel = (WalletToolbarViewModel) new KpPYc30((VaiTyLF) context, KpPYc30.MY3jR.getInstance((Application) context.getApplicationContext())).eszJ2B0a(WalletToolbarViewModel.class);
        enableDisableView(this.isValid);
        this.walletLytInstrumentInfoBinding.tvWalletError.setMovementMethod(LinkMovementMethod.getInstance());
        this.walletLytInstrumentInfoBinding.setWalletViewModel(this.walletViewModel);
        initializeChargesAndOfferDetailView(this.walletLytInstrumentInfoBinding.llChangesAndOfferDetail, this.walletViewModel.getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView());
        this.walletToolbarViewModel.getWalletSelection().observe((RkdvoZ) this.context, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.WalletView.3
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(ToolbarState toolbarState) {
                if (toolbarState instanceof ToolbarState.WalletView) {
                    WalletView.this.selectWallet();
                }
            }
        });
        this.walletToolbarViewModel.initializeToolbar((String) this.walletViewModel.mPrimaryInformation.get(), paymentModes, ToolbarState.WalletView.INSTANCE);
        this.view = this.walletLytInstrumentInfoBinding.getRoot();
        this.walletLytInstrumentInfoBinding.clWalletView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$getWalletView$0(view);
            }
        });
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey());
        if (PaymentModeUtils.isDebitCreditFrozen(instrument)) {
            this.walletLytInstrumentInfoBinding.tvWalletError.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong));
            this.walletLytInstrumentInfoBinding.tvWalletError.setBackground(this.context.getResources().getDrawable(R.drawable.secure_card_rounded_bg));
            this.walletLytInstrumentInfoBinding.tvWalletError.setPadding(25, 0, 25, 0);
            this.walletLytInstrumentInfoBinding.tvWalletError.setTextSize(2, 10.0f);
        }
        if (DirectPaymentBL.getInstance().isWalletInactiveForNewUserFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams(SDKConstants.GA_NEW_USER_CANNOT_ONBOARD_EVENT_CATEGORY_ADD_MONEY, SDKConstants.ALL_IN_ONE_SDK, SDKConstants.GA_NEW_USER_CANNOT_USE_BALANCE_EVENT_ACTION_ADD_MONEY, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, "", ""));
            this.walletLytInstrumentInfoBinding.tvWalletError.setBackground(this.context.getResources().getDrawable(R.drawable.secure_card_rounded_bg));
            this.walletLytInstrumentInfoBinding.tvWalletError.setPadding(25, 0, 25, 0);
            this.walletLytInstrumentInfoBinding.tvWalletError.setTextSize(2, 10.0f);
        }
        if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            this.walletLytInstrumentInfoBinding.cbWalletView.setButtonDrawable(R.drawable.radio_drawable);
        }
        if (PaymentModeUtils.isWalletForReactivation(instrument)) {
            if (PaymentModeUtils.isAllowReactivation()) {
                enableDisableView(true);
                this.walletLytInstrumentInfoBinding.tvWalletError.setTextAppearance(R.style.wallet_reactivation);
                View view = this.view;
                int i10 = R.id.rl_wallet_error;
                view.findViewById(i10).setBackgroundResource(R.drawable.wallet_reactivation_bg);
                int iConvertDpToPixel = ViewKeyboardUtils.convertDpToPixel(this.context, 8);
                int iConvertDpToPixel2 = ViewKeyboardUtils.convertDpToPixel(this.context, 2);
                this.view.findViewById(i10).setPadding(iConvertDpToPixel, iConvertDpToPixel2, iConvertDpToPixel, iConvertDpToPixel2);
                this.walletViewModel.setWalletMsgForReactivation();
                DirectPaymentBL.getInstance().setReactivationFlow(true);
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getParamsForWallet(SDKConstants.GA_WALLET_REACTIVATION_AVAIABLE, DirectPaymentBL.getInstance().getCustomerId(), MerchantBL.getMerchantInstance().getOrderId(), SDKConstants.OS_TYPE, MerchantBL.getMerchantInstance().getMid(), DirectPaymentBL.getInstance().getLegacyPaymentFlowAvailable()));
                rfq3aa8.eszJ2B0a("VVIP isAllowReactivation");
            } else {
                DirectPaymentBL.getInstance().setReactivationFlow(false);
            }
        }
        this.walletLytInstrumentInfoBinding.cbWalletView.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.LNd998w
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.lambda$getWalletView$1(compoundButton, z10);
            }
        });
        this.walletViewModel.setPaySecurelyText();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public boolean isEmiHybridDisabled() {
        return this.walletViewModel.isEmiHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public boolean isHybridDisabled() {
        return this.walletViewModel.isHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void loadInstruments(boolean z10) {
        this.instruments.loadInstruments(z10);
    }

    public void makePayment(String str) {
        ProceedButtonInfo proceedButtonInfo = this.mProceedButtonInfo;
        if (proceedButtonInfo != null) {
            this.walletViewModel.makePayment(proceedButtonInfo.getTransactionProcessor(), str);
        } else {
            this.walletViewModel.makePayment(new TransactionProcessor(this.context, this), str);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        super.onDestroy();
        unRegisterBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.walletOtp.view.OtpView.OtpViewWatcher
    public void onOtpClickedValidated(String str) {
        this.walletViewModel.validateWalletOtp(str);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onPause() {
        super.onPause();
        DirectPaymentBL.getInstance();
        if (DirectPaymentBL.isWalletReactivateFlow()) {
            return;
        }
        unRegisterBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        p724xq.RFQ3AA8 rfq3aa8 = p724xq.RFQ3AA8.eszJ2B0a;
        rfq3aa8.eszJ2B0a("VVIP WalletView onProceedButtonClicked");
        if (proceedButtonInfo.getTransactionProcessor().isSetCancelAndDeselectWallet()) {
            resetWalletToOldState();
        } else {
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                this.isSubsWalletViewDisabled = false;
            }
            setWalletToActiveState();
        }
        this.mProceedButtonInfo = proceedButtonInfo;
        if (proceedButtonInfo.getTransactionProcessor().isSetCancelAndDeselectWallet()) {
            return;
        }
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            if (PaymentCalcUtils.isHybridCase() || DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                return;
            }
            this.walletViewModel.proceedClicked(proceedButtonInfo.getTransactionProcessor());
            return;
        }
        if (!DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
            SubscriptionOtpBottomSheet subscriptionOtpBottomSheetNewInstance = SubscriptionOtpBottomSheet.newInstance(this);
            subscriptionOtpBottomSheetNewInstance.show(((AppCompatActivity) this.context).getSupportFragmentManager(), subscriptionOtpBottomSheetNewInstance.getTag());
        } else {
            if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
                this.walletViewModel.proceedClicked(proceedButtonInfo.getTransactionProcessor());
                return;
            }
            if (this.isSubsWalletViewDisabled) {
                return;
            }
            rfq3aa8.eszJ2B0a("VVIP WalletView onProceedButtonClicked isPaytmOtpValidated true");
            loadInstruments(true);
            selectWallet();
            disableView(true);
            this.walletToolbarViewModel.disableStickyToolbarWallet();
        }
    }

    @Override // net.one97.paytm.nativesdk.walletOtp.view.OtpView.OtpViewWatcher
    public void onResendOtpClicked() {
        if (this.resendCount < 5) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventParams("", SDKConstants.GA_SUBS_RESEND_OTP, "", ""));
            this.walletViewModel.sendWalletOtp();
        } else {
            Context context = this.context;
            Toast.makeText(context, context.getString(R.string.pg_native_max_limit_reached), 0).show();
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.wallet.view.WalletView.5
                @Override // java.lang.Runnable
                public void run() {
                    WalletView.this.resendCount = 0;
                }
            }, 10000L);
        }
        this.resendCount++;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onResume() {
        super.onResume();
        registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        PaymentModeUtils.updatePaymentOptionChangedHashmap(this, SDKConstants.GA_KEY_SAVED_CARDS);
        this.walletViewModel.payMethodSelected();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void registerBroadcast() {
        if (this.isRegistered || this.context == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.DISABLE_WALLET_UPI_COLLECT);
        intentFilter.addAction(SDKConstants.ENABLE_WALLET_UPI_COLLECT);
        intentFilter.addAction(SDKConstants.UNREGISTER_BROADCAST);
        intentFilter.addAction(SDKConstants.DESELECT_WALLET);
        intentFilter.addAction(SDKConstants.DESELECT_WALLET_H5_FAILED);
        intentFilter.addAction(SDKConstants.ACTIVATE_WALLET_H5_SUCCESS);
        aedbszp.MY3jR.aXYSYCVY(this.context).eLbhX59K(this.broadcastReceiver, intentFilter);
        Context context = this.context;
        if (context != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null, 4);
            } else {
                context.registerReceiver(this.networkConnectivityReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null);
            }
        }
        super.registerBroadcast();
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void setSelectedView() {
        p724xq.RFQ3AA8 rfq3aa8 = p724xq.RFQ3AA8.eszJ2B0a;
        rfq3aa8.eszJ2B0a("VVIP setSelectedView");
        if (!PaymentCalcUtils.isHybridSupported() || !DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
        }
        if (!DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            this.walletToolbarViewModel.selectInstrument(true, ToolbarState.WalletView.INSTANCE);
            rfq3aa8.eszJ2B0a("VVIP setSelectedView selectInstrument");
        }
        this.walletLytInstrumentInfoBinding.cbWalletView.setChecked(true);
        DirectPaymentBL.getInstance().setWalletChecked(true);
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, "WALLET", "YES"));
        }
        changeBehaviour(false);
        setSelected(true);
        this.walletViewModel.setSelected(true);
        this.walletViewModel.checkValidatePromoText(false);
    }

    public void showHideBorder(boolean z10) {
        if (z10) {
            this.walletLytInstrumentInfoBinding.clWalletView.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.context, R.drawable.rounded_corner_bg));
        } else {
            this.walletLytInstrumentInfoBinding.clWalletView.setBackground(null);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void showInsufficientBalanceText(boolean z10) {
        if (z10) {
            if (this.walletLytInstrumentInfoBinding.tvSecondaryInfo.getVisibility() == 8) {
                this.walletLytInstrumentInfoBinding.tvSecondaryInfo.setVisibility(0);
            }
            this.walletLytInstrumentInfoBinding.tvSecondaryInfo.setTextColor(SafeColors.color(this.context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong));
        }
    }

    @Override // net.one97.paytm.nativesdk.walletOtp.IOTPEventDispatcher
    public void subscriptionOtpValidated() {
        if (this.instrumentProceedButton != null) {
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("VVIP subscriptionOtpValidated instrumentProceedButton performClick");
            this.instrumentProceedButton.getProceedButtonView().performClick();
        } else if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            this.walletViewModel.proceedClicked(this.mProceedButtonInfo.getTransactionProcessor());
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("VVIP subscriptionOtpValidated isWalletAmountSufficientToPay");
        } else {
            p724xq.RFQ3AA8.eszJ2B0a.eszJ2B0a("VVIP subscriptionOtpValidated loadInstruments");
            loadInstruments(true);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void unRegisterBroadcast() {
        super.unRegisterBroadcast();
        try {
            Context context = this.context;
            if (context != null) {
                aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(this.broadcastReceiver);
                this.context.unregisterReceiver(this.networkConnectivityReceiver);
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.wallet.listeners.WalletListener
    public void changeBehaviour(boolean z10) {
    }
}
