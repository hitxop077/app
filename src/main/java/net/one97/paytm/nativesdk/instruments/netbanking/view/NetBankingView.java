package net.one97.paytm.nativesdk.instruments.netbanking.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.HicDZW;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.W7Cnq5;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.DownTimeBankInfo;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.databinding.NativeNetBankingLayoutBinding;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.netbanking.adapter.MajorBankListAdapter;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener;
import net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.NetBankingViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener;
import net.one97.paytm.nativesdk.paymethods.listeners.UpiEncouragementListener;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NetBankingView extends PGBaseView implements NetBankingListener, MajorBankListAdapter.GridBankOptionClickListener {
    private FragmentManager fragmentManager;
    private ArrayList<PayChannelOptions> mBankList;
    private Q5YIo mImplViewModel;
    private MajorBankListAdapter majorBankListAdapter;
    private PaymentModes netBanking;
    private NativeNetBankingLayoutBinding netBankingLayoutBinding;
    public NetBankingViewModel netBankingViewModel;
    private VpaBankAccountDetail selectedVpaDetail;
    UpiEncouragementStripListener upiEncouragementListener;

    public NetBankingView(Context context, Instruments instruments, FragmentManager fragmentManager) {
        super(instruments, context);
        this.mBankList = new ArrayList<>();
        this.context = context;
        this.fragmentManager = fragmentManager;
    }

    private void autoselectFirstBank() {
        if (this.netBankingViewModel.getLastChannelSelected() == null && !this.mBankList.isEmpty()) {
            bankSelected(this.mBankList.get(0));
            selectItemOnAdapter(0);
            enableProceedButton();
        }
    }

    private void clickOnLayout() {
        PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
    }

    private PayChannelOptions getViewAllBankPayOption() {
        PayChannelOptions payChannelOptions = new PayChannelOptions();
        payChannelOptions.setChannelDisplayName(this.context.getString(R.string.pg_view_all));
        return payChannelOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getNetbankingView$0() {
        if (this.netBankingViewModel.getLastChannelSelected() != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ENCOURAGEMENT, SDKConstants.UPI_NET_BANKING, MerchantBL.getMerchantInstance().getOrderId(), this.netBankingViewModel.getLastChannelSelected().getChannelName(), MerchantBL.getMerchantInstance().getMid()));
        }
        onUpiPayClick(this.netBankingViewModel.otherSelectedVpa);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getNetbankingView$1(View view) {
        if (this.netBankingViewModel.isSelected) {
            return;
        }
        onNetBankingSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProceedClick$2(TransactionProcessor transactionProcessor, boolean z10) {
        if (z10) {
            PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_NETBANKING, SDKConstants.GA_KEY_NEW, this.netBankingViewModel.getSelectedChannelCode());
            this.netBankingViewModel.goForTransaction(transactionProcessor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onProceedClick$3(final TransactionProcessor transactionProcessor, boolean z10) {
        if (z10) {
            isDeviceBindingRequiredForAddNPay(this.context, new OnDeviceBindingInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.LNd998w
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnDeviceBindingInternalListener
                public final void onStatusReceived(boolean z11) {
                    this.eszJ2B0a.lambda$onProceedClick$2(transactionProcessor, z11);
                }
            });
            return;
        }
        Intent intent = new Intent();
        intent.setAction(SDKConstants.CLOSE_BOTTOMSHEET);
        intent.putExtra(SDKConstants.UPI_ENCOURAGEMENT_STRIP_SELECTION, true);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    private void onNetBankingSelected() {
        DirectPaymentBL.getInstance().closeOpnedView();
        setSelected(true);
        this.netBankingViewModel.setSelected(true);
        selectedView();
        this.netBankingLayoutBinding.tvSubtext.setVisibility(8);
        this.netBankingViewModel.netBankingBankListVisiblity.set(0);
        changeArrowIcon(true);
        autoselectFirstBank();
    }

    private void selectedView() {
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        PaytmBaseView.isOnceClicked = true;
        checkForScrollTo(this.netBankingLayoutBinding.getRoot());
    }

    private void setTitleText() {
        if (PaymentCalcUtils.isHybridCase()) {
            setBottomSheetTitle(this.context.getString(R.string.pg_pay_remaining_amount, AmountFormatUtils.priceWithDecimal(PaymentCalcUtils.getDiffAmount())));
        } else {
            setBottomSheetTitle(this.context.getString(R.string.pg_select_your_bank));
        }
    }

    private void updateViewButtonState(boolean z10) {
        if (!this.netBankingViewModel.isAllNetBankingFragment()) {
            this.netBankingViewModel.updateProceedButtonState(z10);
        } else if (this.netBankingViewModel.getAllNetBankingListViewModel() != null) {
            this.netBankingViewModel.getAllNetBankingListViewModel().updateProceedButtonState(z10);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void bankSelected(PayChannelOptions payChannelOptions) {
        this.netBankingViewModel.bankSelected(payChannelOptions);
        clickOnLayout();
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_PAYMENT_CONFIRMATION, SDKConstants.GA_NB_BANK_SELECTED, payChannelOptions.getChannelName()));
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void changeArrowIcon(boolean z10) {
        if (z10) {
            this.netBankingLayoutBinding.ivRightArrow.animate().rotation(180.0f).setDuration(300L).start();
        } else {
            this.netBankingLayoutBinding.ivRightArrow.animate().rotation(0.0f).setDuration(300L).start();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public boolean checkValidatePromoText(boolean z10) {
        if (!this.netBankingViewModel.isAllNetBankingFragment()) {
            return super.checkValidatePromoText(z10);
        }
        if (this.netBankingViewModel.getNetBankingProvidersFragment() == null) {
            return false;
        }
        return this.netBankingViewModel.getNetBankingProvidersFragment().checkValidatePromoText(z10);
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void closeCachierSheet() {
        Instruments instruments = this.instruments;
        if (instruments != null) {
            instruments.closeCashierSheet();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        NetBankingViewModel netBankingViewModel = this.netBankingViewModel;
        netBankingViewModel.isOtherBankSelected = false;
        netBankingViewModel.upiPayOptionVisibility.set(8);
        this.netBankingViewModel.setLastChannelSelected(null);
        Iterator<PayChannelOptions> it2 = this.mBankList.iterator();
        while (it2.hasNext()) {
            it2.next().setSelected(false);
        }
        this.netBankingViewModel.deselectView();
        MajorBankListAdapter majorBankListAdapter = this.majorBankListAdapter;
        if (majorBankListAdapter != null) {
            majorBankListAdapter.setLastSelectedPosition(-1);
            this.majorBankListAdapter.notifyDataSetChanged();
        }
        this.netBankingViewModel.showHideBankList(false);
        setSelected(false);
        this.netBankingLayoutBinding.tvSubtext.setVisibility(0);
        this.netBankingViewModel.unregisterReceiver();
        try {
            ViewKeyboardUtils.hideKeyboard((Activity) this.context);
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        updateViewButtonState(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        updateViewButtonState(false);
        updateProceedButtonBackground(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void getBottomSheetTitle() {
        setTitleText();
    }

    public HashMap<String, String> getNBTopBankNames() {
        if (DirectPaymentBL.getInstance() == null || DirectPaymentBL.getInstance().getGtmStringValues() == null || !DirectPaymentBL.getInstance().getGtmStringValues().containsKey(SDKConstants.NB_TOP_BANK_NAMES)) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        String str = (String) DirectPaymentBL.getInstance().getGtmStringValues().get(SDKConstants.NB_TOP_BANK_NAMES);
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public PaytmBaseView getNetBankingView(VaiTyLF vaiTyLF, Class cls) {
        this.mImplViewModel = new KpPYc30(vaiTyLF).eszJ2B0a(cls);
        return getNetbankingView();
    }

    public PaytmBaseView getNetbankingView() {
        LayoutInflater layoutInflater = (LayoutInflater) this.context.getSystemService("layout_inflater");
        setGetFocus(false);
        setMorePaymentOption(true);
        NativeNetBankingLayoutBinding nativeNetBankingLayoutBinding = (NativeNetBankingLayoutBinding) W7Cnq5.oZ7qYn(layoutInflater, R.layout.native_net_banking_layout, null, true);
        this.netBankingLayoutBinding = nativeNetBankingLayoutBinding;
        nativeNetBankingLayoutBinding.rvBankList.setNestedScrollingEnabled(false);
        this.mBankList.clear();
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.NET_BANKING);
        this.netBanking = instrument;
        if (instrument != null) {
            if (instrument.getPayChannelOptions().size() > 7) {
                this.mBankList.addAll(this.netBanking.getPayChannelOptions().subList(0, 7));
                this.mBankList.add(getViewAllBankPayOption());
            } else {
                this.mBankList.addAll(this.netBanking.getPayChannelOptions());
            }
        }
        NetBankingViewModel netBankingViewModel = new NetBankingViewModel(this.context, this.netBanking, this);
        this.netBankingViewModel = netBankingViewModel;
        netBankingViewModel.setUpiEncouragementStripListener(new UpiEncouragementStripListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.N1vNRFSd
            @Override // net.one97.paytm.nativesdk.instruments.upipush.callbacks.UpiEncouragementStripListener
            public final void onUpiPayOptionClicked() {
                this.eszJ2B0a.lambda$getNetbankingView$0();
            }
        });
        initializeChargesAndOfferDetailView(this.netBankingLayoutBinding.llChangesAndOfferDetail, this.netBankingViewModel.getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView(), true);
        this.netBankingViewModel.setFragmentManager(this.fragmentManager);
        this.netBankingLayoutBinding.setNetBankingViewModel(this.netBankingViewModel);
        this.netBankingLayoutBinding.tvUpiCheckbox.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ObservableBoolean observableBoolean = NetBankingView.this.netBankingViewModel.upiCheckboxChecked;
                observableBoolean.set(!observableBoolean.get());
            }
        });
        this.netBankingLayoutBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$getNetbankingView$1(view);
            }
        });
        MajorBankListAdapter majorBankListAdapter = new MajorBankListAdapter(this.mBankList, getNBTopBankNames(), this, false);
        this.majorBankListAdapter = majorBankListAdapter;
        this.netBankingLayoutBinding.rvBankList.setAdapter(majorBankListAdapter);
        this.netBankingLayoutBinding.rvBankList.addItemDecoration(new ItemOffsetDecoration(this.context, R.dimen.dimen_12dp));
        this.netBankingLayoutBinding.rvBankList.setLayoutManager(new GridLayoutManager(this.context, 4));
        this.netBankingLayoutBinding.rlViewAllBanks.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NetBankingView.this.netBankingViewModel.showOtherBankVisiblity.set(8);
                NetBankingView.this.netBankingLayoutBinding.flAllListNbContainer.setVisibility(0);
                NetBankingView.this.enableProceedButton();
                NetBankingView.this.netBankingViewModel.onShowOtherBankClick();
            }
        });
        final TextView textView = (TextView) this.netBankingLayoutBinding.upiPayOption.getRoot().findViewById(R.id.upiPayText);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        this.netBankingViewModel.upiPayOptionText.addOnPropertyChangedCallback(new HicDZW.MY3jR() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView.3
            @Override // androidx.databinding.HicDZW.MY3jR
            public void onPropertyChanged(HicDZW hicDZW, int i10) {
                textView.setText((CharSequence) NetBankingView.this.netBankingViewModel.upiPayOptionText.get());
            }
        });
        if (DirectPaymentBL.getInstance().isAddMoney() && GTMLoader.getString(SDKConstants.CF_LABEL_WV_GTM).contains("NET_BANKING") && !DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            this.netBankingLayoutBinding.tvGeneralPayModeInfo.setVisibility(0);
        }
        this.view = this.netBankingLayoutBinding.getRoot();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public int getSelectedItem() {
        MajorBankListAdapter majorBankListAdapter = this.majorBankListAdapter;
        if (majorBankListAdapter != null) {
            return majorBankListAdapter.getMSelectedPosition();
        }
        return 0;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return this.netBankingViewModel.getVerifyResponseModel();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void hidePaymentsLoader() {
        if (this.netBankingLayoutBinding != null) {
            onProgressStop();
        }
    }

    public void makeUpiPushPayment(String str, String str2, String str3, String str4) {
        if (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof NetBankingView) {
            this.netBankingViewModel.callMtCommonPayApi(this.selectedVpaDetail, str2, str, str3, false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.adapter.MajorBankListAdapter.GridBankOptionClickListener
    public void onBankItemClick(int i10) {
        if (this.mBankList.size() > i10) {
            if (7 == i10) {
                this.netBankingLayoutBinding.flAllListNbContainer.setVisibility(0);
                enableProceedButton();
                selectItemOnAdapter(i10);
                this.netBankingViewModel.onShowOtherBankClick();
                return;
            }
            if (this.majorBankListAdapter.getMSelectedPosition() == i10) {
                bankSelected(this.mBankList.get(i10));
                selectItemOnAdapter(i10);
            } else {
                bankSelected(this.mBankList.get(i10));
                selectItemOnAdapter(i10);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void onBankListVisible() {
        DirectPaymentBL.getInstance().closeOpnedView();
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        MajorBankListAdapter majorBankListAdapter = this.majorBankListAdapter;
        if (majorBankListAdapter != null) {
            majorBankListAdapter.notifyDataSetChanged();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        onProceedClick(proceedButtonInfo.getTransactionProcessor());
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void onProceedClick(final TransactionProcessor transactionProcessor) {
        if (this.netBankingViewModel.getLastChannelSelected() == null) {
            Context context = this.context;
            ViewKeyboardUtils.showErrorInSnackBar(context, context.getString(R.string.pg_please_select_an_option_to_pay), this.context.getString(R.string.pg_no_option_selected), false);
            return;
        }
        if (this.netBankingViewModel.getLastChannelSelected() != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_PAYMENT_CONFIRMATION, SDKConstants.GA_NB_BANK_SELECTION_PAYMENT_CONFIRMED, this.netBankingViewModel.getLastChannelSelected().getChannelCode()));
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", SDKConstants.AI_KEY_NB));
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) {
            return;
        }
        if (isWalletReactivateFlowForAddNPay()) {
            registerWalletEventFlux(new OnWalletReactivationInternalListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.RFQ3AA8
                @Override // net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationInternalListener
                public final void onStatusReceived(boolean z10) {
                    this.eszJ2B0a.lambda$onProceedClick$3(transactionProcessor, z10);
                }
            });
            openWallReactivationFlow();
        } else {
            PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_NETBANKING, SDKConstants.GA_KEY_NEW, this.netBankingViewModel.getSelectedChannelCode());
            this.netBankingViewModel.goForTransaction(transactionProcessor);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void onUpiPayClick(VpaBankAccountDetail vpaBankAccountDetail) {
        this.selectedVpaDetail = vpaBankAccountDetail;
        if (DeviceInfoUtils.isPaytmApp(this.context) && PaymentModeUtils.isUpiPushEnabled() && this.selectedVpaDetail != null) {
            if (!DirectPaymentBL.getInstance().isBankOffersAvailable() && !ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
                this.netBankingViewModel.startUpiPush(this.context, this.selectedVpaDetail, "push", String.valueOf(PaymentCalcUtils.getDiffAmount()), false, new TransactionProcessor(getContext(), this));
            } else if (this.context instanceof UpiEncouragementListener) {
                Intent intent = new Intent();
                intent.setAction(SDKConstants.CLOSE_BOTTOMSHEET);
                aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
                ((UpiEncouragementListener) this.context).autoSelectUpiPushView(this.selectedVpaDetail.getPgBankCode());
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        if (this.netBanking == null) {
            this.netBankingLayoutBinding.rlViewAllBanks.performClick();
        }
        this.netBankingViewModel.setBankListVisible();
        autoselectFirstBank();
        setSelected(true);
        this.netBankingLayoutBinding.tvSubtext.setVisibility(8);
        setTitleText();
        this.netBankingViewModel.setPaySecurelyText();
        PaytmBaseView.isOnceClicked = true;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.netBankingViewModel.refreshLayout();
        MajorBankListAdapter majorBankListAdapter = this.majorBankListAdapter;
        if (majorBankListAdapter != null) {
            majorBankListAdapter.notifyDataSetChanged();
        }
    }

    public void registerProceedButton() {
        initialize();
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void selectItemOnAdapter(int i10) {
        MajorBankListAdapter majorBankListAdapter = this.majorBankListAdapter;
        if (majorBankListAdapter != null) {
            if (i10 == 7) {
                if (majorBankListAdapter.getMSelectedPosition() != -1) {
                    this.mBankList.get(this.majorBankListAdapter.getMSelectedPosition()).setSelected(false);
                }
                MajorBankListAdapter majorBankListAdapter2 = this.majorBankListAdapter;
                majorBankListAdapter2.notifyItemChanged(majorBankListAdapter2.getMSelectedPosition());
                clearChargesAndOffer();
                return;
            }
            this.mBankList.get(i10).setSelected(true);
            if (this.majorBankListAdapter.getMSelectedPosition() != -1 && this.majorBankListAdapter.getMSelectedPosition() != i10) {
                this.mBankList.get(this.majorBankListAdapter.getMSelectedPosition()).setSelected(false);
            }
            MajorBankListAdapter majorBankListAdapter3 = this.majorBankListAdapter;
            majorBankListAdapter3.notifyItemChanged(majorBankListAdapter3.getMSelectedPosition());
            this.majorBankListAdapter.setLastSelectedPosition(i10);
            this.majorBankListAdapter.notifyItemChanged(i10);
        }
    }

    public void sendGAEventBackPressed() {
        PaymentModes paymentModes;
        MajorBankListAdapter majorBankListAdapter = this.majorBankListAdapter;
        if (majorBankListAdapter == null || majorBankListAdapter.getMSelectedPosition() == -1 || (paymentModes = this.netBanking) == null || paymentModes.getPayChannelOptions() == null || this.netBanking.getPayChannelOptions().size() <= this.majorBankListAdapter.getMSelectedPosition()) {
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventNB(SDKConstants.GA_NB_PAYMENT_CONFIRMATION, SDKConstants.GA_NB_BANK_SELECTION_BACK_CLICKED, this.netBanking.getPayChannelOptions().get(this.majorBankListAdapter.getMSelectedPosition()).getChannelName()));
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void showDowntimeMessage(DownTimeBankInfo downTimeBankInfo) {
        if (downTimeBankInfo.getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
            Context context = this.context;
            ViewKeyboardUtils.showDownTimeView(context, this.netBankingLayoutBinding.tvDowntimeMessage, SafeColors.color(context, Kc.AAnYcst.backgroundNegativeWeak, R.color.pg_background_negative_weak), ExtensionsKt.getSafeString(downTimeBankInfo.getBankMessage(), this.context.getString(R.string.pg_bank_severe_health_message)));
            disableProceedButton();
            updateProceedButtonBackground(false);
            return;
        }
        if (downTimeBankInfo.getBankHealth().equalsIgnoreCase(HealthType.YELLOW.name())) {
            Context context2 = this.context;
            ViewKeyboardUtils.showDownTimeView(context2, this.netBankingLayoutBinding.tvDowntimeMessage, SafeColors.color(context2, Kc.AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak), ExtensionsKt.getSafeString(downTimeBankInfo.getBankMessage(), this.context.getString(R.string.pg_bank_moderate_health_message)));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener
    public void updateAdapter() {
        MajorBankListAdapter majorBankListAdapter = this.majorBankListAdapter;
        if (majorBankListAdapter != null) {
            majorBankListAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ItemOffsetDecoration extends RecyclerView.U080F {
        private int mItemOffset;

        public ItemOffsetDecoration(int i10) {
            this.mItemOffset = i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
            super.getItemOffsets(rect, view, recyclerView, iMpOqqn);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int i10 = childAdapterPosition % 4;
            int i11 = childAdapterPosition / 4;
            rect.set(i10 == 0 ? 0 : this.mItemOffset / 2, i11 != 0 ? this.mItemOffset / 2 : 0, i10 == 3 ? 0 : this.mItemOffset / 2, this.mItemOffset / 2);
        }

        public ItemOffsetDecoration(Context context, int i10) {
            this(context.getResources().getDimensionPixelSize(i10));
        }
    }

    private void setBottomSheetTitle(String str) {
    }
}
