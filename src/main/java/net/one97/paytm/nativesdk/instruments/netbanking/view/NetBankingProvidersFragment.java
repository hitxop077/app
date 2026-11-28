package net.one97.paytm.nativesdk.instruments.netbanking.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnticipateInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.transition.ChangeBounds;
import com.android.volley.Request;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.HealthType;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.WebViewActivity;
import net.one97.paytm.nativesdk.bank_mandate.listeners.MandateBankSelectedListener;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.databinding.NativeSdkNetbankingBankListBinding;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EMIBankSelectionListener;
import net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.BottomSheetCloseListener;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingListener;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.NbPayOption;
import net.one97.paytm.nativesdk.instruments.netbanking.modal.SectionWrapper;
import net.one97.paytm.nativesdk.instruments.netbanking.viewmodel.AllNetBankingListViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import p497q7.SFMiYa;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class NetBankingProvidersFragment extends W7Cnq5 implements NetBankingProviderListner {
    public static final String TAG = "NetBankingProvidersFragment";
    private AllNetBankingListAdapter allNetBankingListDataAdapter;
    private AllNetBankingListViewModel allNetBankingListViewModel;
    private BottomSheetCloseListener bottomSheetCloseListener;
    private EMIBankSelectionListener emiListener;
    private List<PayChannelOptions> enabledNBList;
    private boolean isLoggedIn;
    private PayChannelOptions lastSelectedChannel;
    private String latestSelectedChannelCode;
    private int listSize;
    private BaseViewActions listener;
    private NativeSdkNetbankingBankListBinding lytNetbankingBankListBinding;
    private MandateBankSelectedListener mandateListener;
    private NbPayOption nbPayOption;
    private ArrayList<BankData> subventionBankList;
    private List<SectionWrapper> dataList = new ArrayList();
    private boolean isFromEmi = false;
    private boolean isFromMandate = false;
    private boolean channelCodeFound = false;
    private boolean isSelectionCleared = false;
    private Queue<String> queue = new LinkedList();
    private int visibleTabCount = 3;
    private boolean tabHasCC = false;
    private boolean tabHasDC = false;
    private boolean tabHasNBFC = false;

    public NetBankingProvidersFragment() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateTabIndicator(int i10) {
        int i11 = this.visibleTabCount;
        float f10 = i11 <= 1 ? 0.0f : i10 / (i11 - 1);
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(this.lytNetbankingBankListBinding.llDebitCreditOptionContainer);
        int i12 = R.id.bg2;
        rfq3aa8.kOOHmYh(i12, f10);
        rfq3aa8.sMxPLer(i12, 1.0f / i11);
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.oG3PNj(new AnticipateInterpolator(1.0f));
        changeBounds.nZaGFW(300L);
        androidx.transition.RFQ3AA8.aXYSYCVY(this.lytNetbankingBankListBinding.llDebitCreditOptionContainer, changeBounds);
        rfq3aa8.rjljd6i(this.lytNetbankingBankListBinding.llDebitCreditOptionContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkListAfterSearch() {
        if (this.allNetBankingListDataAdapter == null) {
            this.channelCodeFound = false;
            return;
        }
        for (int i10 = 0; i10 < this.allNetBankingListDataAdapter.getList().size() && !this.channelCodeFound && this.queue.peek() != null && this.allNetBankingListDataAdapter.getChannelCode() != null && !this.allNetBankingListDataAdapter.getChannelCode().equals(this.queue.peek()) && getList(this.queue.peek()); i10++) {
            checkListPresent(i10, this.queue.peek());
            sendBroadcastOfSelection(this.lastSelectedChannel);
        }
        this.channelCodeFound = false;
    }

    private void checkListPresent(int i10, String str) {
        if (this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().getChannelCode().equals(str)) {
            this.allNetBankingListDataAdapter.getList().get(i10).greenTickVisible.set(false);
            this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().showCheckingOffer = false;
            this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().showCheckingConvenienceFee = false;
            this.allNetBankingListDataAdapter.notifyItemChanged(i10);
            this.channelCodeFound = true;
            if (this.queue.peek() != null && isTwoChannelCodePresent(this.queue.peek(), this.latestSelectedChannelCode)) {
                this.queue.remove();
                this.queue.add(this.latestSelectedChannelCode);
            }
            this.allNetBankingListDataAdapter.setLastSelectedChannel(this.latestSelectedChannelCode);
            sendBroadcastOfSelection(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelectionForNetBanking() {
        if (!isNetBankingFlow() || this.isSelectionCleared || TextUtils.isEmpty(this.latestSelectedChannelCode)) {
            return;
        }
        this.lytNetbankingBankListBinding.llChangesAndOfferDetail.clear();
        this.allNetBankingListViewModel.clearChargesAndOffer();
        deselectSelectPosition(this.latestSelectedChannelCode);
        this.listener.disableProceedButton();
        this.isSelectionCleared = true;
    }

    private void deselectLastSelectPosition(String str) {
        AllNetBankingListAdapter allNetBankingListAdapter = this.allNetBankingListDataAdapter;
        if (allNetBankingListAdapter != null && str != null && allNetBankingListAdapter.getList() != null && this.allNetBankingListDataAdapter.getList().size() > 0) {
            for (int i10 = 0; i10 < this.allNetBankingListDataAdapter.getList().size() && !this.channelCodeFound && !str.equals(this.latestSelectedChannelCode); i10++) {
                checkListPresent(i10, str);
            }
        }
        this.channelCodeFound = false;
    }

    private void deselectSelectPosition(String str) {
        AllNetBankingListAdapter allNetBankingListAdapter = this.allNetBankingListDataAdapter;
        if (allNetBankingListAdapter == null || str == null || allNetBankingListAdapter.getList() == null || this.allNetBankingListDataAdapter.getList().size() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < this.allNetBankingListDataAdapter.getList().size(); i10++) {
            if (this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().getChannelCode().equals(str)) {
                this.allNetBankingListDataAdapter.getList().get(i10).greenTickVisible.set(false);
                this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().showCheckingOffer = false;
                this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().showCheckingConvenienceFee = false;
                this.allNetBankingListDataAdapter.notifyItemChanged(i10);
                return;
            }
        }
    }

    public static NetBankingProvidersFragment getInstance(boolean z10, boolean z11, boolean z12, BottomSheetCloseListener bottomSheetCloseListener) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("fromemi", z11);
        bundle.putBoolean("from_mandate", z10);
        bundle.putBoolean(SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, z12);
        NetBankingProvidersFragment netBankingProvidersFragment = bottomSheetCloseListener != null ? new NetBankingProvidersFragment(bottomSheetCloseListener) : new NetBankingProvidersFragment();
        netBankingProvidersFragment.setArguments(bundle);
        return netBankingProvidersFragment;
    }

    private boolean getList(String str) {
        for (int i10 = 0; i10 < this.allNetBankingListDataAdapter.getList().size(); i10++) {
            if (this.allNetBankingListDataAdapter.getList().get(i10).childSections.getChannelCode().matches(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabPosition(boolean z10, boolean z11, boolean z12) {
        if (z10) {
            return 0;
        }
        if (z11) {
            if (this.tabHasCC) {
                return 1;
            }
        } else if (z12) {
            boolean z13 = this.tabHasCC;
            return this.tabHasDC ? (z13 ? 1 : 0) + 1 : z13 ? 1 : 0;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleItemSelection(int i10) {
        AllNetBankingListAdapter allNetBankingListAdapter;
        if (i10 == -1 || (allNetBankingListAdapter = this.allNetBankingListDataAdapter) == null || i10 < 0 || allNetBankingListAdapter.getList() == null || this.allNetBankingListDataAdapter.getList().size() <= i10) {
            return;
        }
        SectionWrapper sectionWrapper = this.allNetBankingListDataAdapter.getList().get(i10);
        if (sectionWrapper.getChildSections() == null || sectionWrapper.getChildSections().getDownTimeBankInfo() == null || !sectionWrapper.getChildSections().getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
            if (sectionWrapper.getChildSections() != null && sectionWrapper.getChildSections().getChannelCode() != null) {
                this.latestSelectedChannelCode = sectionWrapper.getChildSections().getChannelCode();
            }
            sectionWrapper.greenTickVisible.set(true);
            if (!TextUtils.isEmpty(this.allNetBankingListDataAdapter.getChannelCode()) && !this.allNetBankingListDataAdapter.getChannelCode().equals(sectionWrapper.childSections.getChannelCode())) {
                deselectLastSelectPosition(this.allNetBankingListDataAdapter.getChannelCode());
            }
            if (TextUtils.isEmpty(this.allNetBankingListDataAdapter.getChannelCode()) && this.queue.isEmpty()) {
                this.queue.add(this.latestSelectedChannelCode);
            }
            this.allNetBankingListDataAdapter.setLastSelectedChannel(sectionWrapper.childSections.getChannelCode());
            if (sectionWrapper.isSectionHeader()) {
                return;
            }
            PayChannelOptions childSections = sectionWrapper.getChildSections();
            if (childSections.getDownTimeBankInfo() != null && childSections.getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
                sectionWrapper.greenTickVisible.set(false);
                return;
            }
            this.lastSelectedChannel = childSections;
            this.allNetBankingListViewModel.setSelectedInstrument(childSections);
            if (this.isLoggedIn) {
                sendBroadcastOfSelection(childSections);
            } else {
                this.allNetBankingListViewModel.completeTransaction((AppCompatActivity) getContext());
            }
            this.allNetBankingListDataAdapter.notifyItemChanged(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleUpiEncouragementClick(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericEventUPI(SDKConstants.GA_UPI_ENCOURAGEMENT, SDKConstants.UPI_NET_BANKING, MerchantBL.getMerchantInstance().getOrderId(), str, MerchantBL.getMerchantInstance().getMid()));
        VpaBankAccountDetail vpaBankAccountDetailIsToShowUpiPayOption = UpiUtils.isToShowUpiPayOption(str, getContext());
        BaseViewActions baseViewActions = this.listener;
        if (baseViewActions instanceof NetBankingListener) {
            ((NetBankingListener) baseViewActions).onUpiPayClick(vpaBankAccountDetailIsToShowUpiPayOption);
        }
    }

    private void initAdapter() {
        Boolean bool;
        ArrayList<PayChannelOptions> payChannelOptions = this.nbPayOption.getPayChannelOptions();
        this.enabledNBList = new ArrayList();
        if (payChannelOptions == null) {
            bool = null;
        } else if (this.isFromEmi) {
            ArrayList<BankData> arrayList = this.subventionBankList;
            if (arrayList == null || arrayList.size() <= 0) {
                for (PayChannelOptions payChannelOptions2 : payChannelOptions) {
                    if (payChannelOptions2.getChannelName() != null && PaymentModeUtils.toShowEmiOption(payChannelOptions2)) {
                        payChannelOptions2.setBankNameToShow(CardEmiUtils.getBankNameToShow(payChannelOptions2));
                        this.enabledNBList.add(payChannelOptions2);
                    }
                }
            } else {
                for (BankData bankData : this.subventionBankList) {
                    PayChannelOptions payChannelOptions3 = new PayChannelOptions();
                    payChannelOptions3.setChannelName(bankData.getBankName());
                    payChannelOptions3.setChannelCode(bankData.getBankCode());
                    payChannelOptions3.setIconUrl(bankData.getBankLogoUrl());
                    payChannelOptions3.setBankData(bankData);
                    payChannelOptions3.setEmiType(bankData.getCardType());
                    payChannelOptions3.setBankNameToShow(bankData.getBankNameToShow());
                    this.enabledNBList.add(payChannelOptions3);
                }
            }
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            for (PayChannelOptions payChannelOptions4 : this.enabledNBList) {
                if ("DEBIT_CARD".equalsIgnoreCase(payChannelOptions4.getEmiType())) {
                    z11 = true;
                } else if ("CREDIT_CARD".equalsIgnoreCase(payChannelOptions4.getEmiType())) {
                    z10 = true;
                } else if (SDKConstants.NBFC.equalsIgnoreCase(payChannelOptions4.getEmiType())) {
                    z12 = true;
                }
            }
            if ((z10 ? 1 : 0) + (z11 ? 1 : 0) + (z12 ? 1 : 0) >= 2) {
                bool = Boolean.TRUE;
                setupCardTypeFilters(z10, z11, z12);
            } else {
                bool = Boolean.FALSE;
                this.lytNetbankingBankListBinding.llDebitCreditOptionContainer.setVisibility(8);
            }
        } else {
            if (this.isFromMandate) {
                Collections.sort(payChannelOptions, PayChannelOptions.channelNameComparator);
            }
            for (PayChannelOptions payChannelOptions5 : payChannelOptions) {
                if (payChannelOptions5.getChannelName() != null) {
                    this.enabledNBList.add(payChannelOptions5);
                }
            }
            bool = null;
        }
        if (this.enabledNBList.isEmpty()) {
            onEmptyList(false);
            return;
        }
        preparedata();
        this.lytNetbankingBankListBinding.rvBankList.setLayoutManager(new LinearLayoutManager(getContext()));
        if (getContext() != null) {
            AllNetBankingListAdapter allNetBankingListAdapter = new AllNetBankingListAdapter(getContext(), this.isFromEmi, this.isFromMandate, this.dataList, bool == Boolean.TRUE ? AllNetBankingListAdapter.CardTypeForFiltration.CREDIT_CARD : null, this, new AllNetBankingListAdapter.ItemSelectionListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment.4
                @Override // net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter.ItemSelectionListener
                public void itemSelected(int i10) {
                    if (NetBankingProvidersFragment.this.isNetBankingFlow() && NetBankingProvidersFragment.this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().getDownTimeBankInfo() != null && NetBankingProvidersFragment.this.allNetBankingListDataAdapter.getList().get(i10).getChildSections().getDownTimeBankInfo().getBankHealth().equalsIgnoreCase(HealthType.RED.name())) {
                        return;
                    }
                    NetBankingProvidersFragment.this.handleItemSelection(i10);
                    if (NetBankingProvidersFragment.this.isNetBankingFlow()) {
                        NetBankingProvidersFragment.this.allNetBankingListViewModel.clearChargesAndOffer();
                        NetBankingProvidersFragment.this.lytNetbankingBankListBinding.llChangesAndOfferDetail.refresh();
                        NetBankingProvidersFragment.this.isSelectionCleared = false;
                    }
                }

                @Override // net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter.ItemSelectionListener
                public void onScrolled() {
                    ViewKeyboardUtils.hideKeyboard(NetBankingProvidersFragment.this.lytNetbankingBankListBinding.searchView, NetBankingProvidersFragment.this.getActivity());
                }

                @Override // net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter.ItemSelectionListener
                public void openUpiPushView(String str) {
                    NetBankingProvidersFragment.this.handleUpiEncouragementClick(str);
                }

                @Override // net.one97.paytm.nativesdk.instruments.netbanking.adapter.AllNetBankingListAdapter.ItemSelectionListener
                public void toggleCheckBoxState(PayChannelOptions payChannelOptions6) {
                    NetBankingProvidersFragment.this.allNetBankingListViewModel.setSelectedInstrument(payChannelOptions6);
                }
            });
            this.allNetBankingListDataAdapter = allNetBankingListAdapter;
            this.lytNetbankingBankListBinding.rvBankList.setAdapter(allNetBankingListAdapter);
            this.listSize = this.allNetBankingListDataAdapter.getList().size();
            this.lytNetbankingBankListBinding.rvBankList.setNestedScrollingEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNetBankingFlow() {
        return (this.isFromEmi || this.isFromMandate) ? false : true;
    }

    private boolean isNotNetBankingFlow() {
        return this.isFromEmi || this.isFromMandate;
    }

    private boolean isTwoChannelCodePresent(String str, String str2) {
        return getList(str) && getList(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$0(View view) {
        if (this.allNetBankingListDataAdapter != null) {
            this.lytNetbankingBankListBinding.tvSelectDebitCard.setTextAppearance(R.style.cc_dc_selection_emi_bank_list_selected);
            TextView textView = this.lytNetbankingBankListBinding.tvSelectCreditCard;
            int i10 = R.style.cc_dc_selection_emi_bank_list_unselected;
            textView.setTextAppearance(i10);
            this.lytNetbankingBankListBinding.tvSelectNBFC.setTextAppearance(i10);
            animateTabIndicator(getTabPosition(false, true, false));
            this.allNetBankingListDataAdapter.showDebitCardsOnly(this.lytNetbankingBankListBinding.searchView.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityCreated$1(View view) {
        if (this.allNetBankingListDataAdapter != null) {
            this.lytNetbankingBankListBinding.tvSelectNBFC.setTextAppearance(R.style.cc_dc_selection_emi_bank_list_selected);
            TextView textView = this.lytNetbankingBankListBinding.tvSelectCreditCard;
            int i10 = R.style.cc_dc_selection_emi_bank_list_unselected;
            textView.setTextAppearance(i10);
            this.lytNetbankingBankListBinding.tvSelectDebitCard.setTextAppearance(i10);
            animateTabIndicator(getTabPosition(false, false, true));
            this.allNetBankingListDataAdapter.showNBFCOnly(this.lytNetbankingBankListBinding.searchView.getText().toString());
        }
    }

    private void preparedata() {
        HashMap map = new HashMap();
        this.dataList.clear();
        for (PayChannelOptions payChannelOptions : this.enabledNBList) {
            map.put(payChannelOptions.getChannelName().charAt(0) + "", Boolean.TRUE);
            this.dataList.add(new SectionWrapper(false, payChannelOptions, ""));
        }
    }

    private void sendBroadcastOfSelection(PayChannelOptions payChannelOptions) {
        BankData bankData;
        Intent intent = new Intent();
        intent.setAction(SDKConstants.NET_BANKING_ACTION_FILTER);
        if (payChannelOptions != null) {
            bankData = new BankData();
            bankData.setBankCode(payChannelOptions.getChannelCode());
            bankData.setBankName(payChannelOptions.getChannelName());
            bankData.setBankNameRegional(payChannelOptions.getChannelNameRegional());
            bankData.setCardType(payChannelOptions.getEmiType());
            bankData.setBankNameToShow(payChannelOptions.getBankNameToShow());
            ArrayList<BankData> arrayList = this.subventionBankList;
            if (arrayList != null && arrayList.size() > 0) {
                bankData.setBankLogoUrl(payChannelOptions.getIconUrl());
            } else if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null) {
                bankData.setBankLogoUrl(DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getIconBaseUrl() + payChannelOptions.getIconUrl());
            }
        } else {
            bankData = null;
        }
        intent.putExtra(EMIConstants.SELECTED_BANK, bankData);
        intent.putExtra(SDKConstants.PAY_CHANNEL_OPTIONS_SELECTED, payChannelOptions);
        if (getContext() != null) {
            aedbszp.MY3jR.aXYSYCVY(getContext().getApplicationContext()).zDWsfFRp(intent);
        }
        EMIBankSelectionListener eMIBankSelectionListener = this.emiListener;
        if (eMIBankSelectionListener != null) {
            eMIBankSelectionListener.onBankSelected(bankData, Boolean.FALSE);
            return;
        }
        MandateBankSelectedListener mandateBankSelectedListener = this.mandateListener;
        if (mandateBankSelectedListener != null) {
            mandateBankSelectedListener.onBankSelected(payChannelOptions);
            dismissAllowingStateLoss();
        }
    }

    private void setupCardTypeFilters(boolean z10, boolean z11, boolean z12) {
        if (!z10 && !z11 && !z12) {
            this.lytNetbankingBankListBinding.llDebitCreditOptionContainer.setVisibility(8);
            return;
        }
        this.tabHasCC = z10;
        this.tabHasDC = z11;
        this.tabHasNBFC = z12;
        this.visibleTabCount = (z10 ? 1 : 0) + (z11 ? 1 : 0) + (z12 ? 1 : 0);
        this.lytNetbankingBankListBinding.llDebitCreditOptionContainer.setVisibility(0);
        this.lytNetbankingBankListBinding.tvSelectCreditCard.setVisibility(z10 ? 0 : 8);
        this.lytNetbankingBankListBinding.tvSelectDebitCard.setVisibility(z11 ? 0 : 8);
        this.lytNetbankingBankListBinding.tvSelectNBFC.setVisibility(z12 ? 0 : 8);
        if (z10) {
            this.lytNetbankingBankListBinding.tvSelectCreditCard.setTextAppearance(R.style.cc_dc_selection_emi_bank_list_selected);
            TextView textView = this.lytNetbankingBankListBinding.tvSelectDebitCard;
            int i10 = R.style.cc_dc_selection_emi_bank_list_unselected;
            textView.setTextAppearance(i10);
            this.lytNetbankingBankListBinding.tvSelectNBFC.setTextAppearance(i10);
        } else if (z11) {
            this.lytNetbankingBankListBinding.tvSelectDebitCard.setTextAppearance(R.style.cc_dc_selection_emi_bank_list_selected);
            this.lytNetbankingBankListBinding.tvSelectNBFC.setTextAppearance(R.style.cc_dc_selection_emi_bank_list_unselected);
        } else if (z12) {
            this.lytNetbankingBankListBinding.tvSelectNBFC.setTextAppearance(R.style.cc_dc_selection_emi_bank_list_selected);
        }
        if (z11) {
            this.lytNetbankingBankListBinding.tvSelectDebitCard.setBackgroundResource(R.color.transparent);
        }
        if (z12) {
            this.lytNetbankingBankListBinding.tvSelectNBFC.setBackgroundResource(R.color.transparent);
        }
        float f10 = 1.0f / this.visibleTabCount;
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(this.lytNetbankingBankListBinding.llDebitCreditOptionContainer);
        int i11 = R.id.bg2;
        rfq3aa8.sMxPLer(i11, f10);
        rfq3aa8.kOOHmYh(i11, 0.0f);
        rfq3aa8.rjljd6i(this.lytNetbankingBankListBinding.llDebitCreditOptionContainer);
    }

    public boolean checkValidatePromoText(boolean z10) {
        return this.lytNetbankingBankListBinding.llChangesAndOfferDetail.checkValidatePromoText(z10);
    }

    public void clickTnC() {
        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), (Class<?>) WebViewActivity.class);
            intent.putExtra(Constants.WEB_URL, Constants.TNC_URL);
            getActivity().startActivity(intent);
        }
    }

    public AllNetBankingListViewModel getAllNetBankingListViewModel() {
        return this.allNetBankingListViewModel;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.lytNetbankingBankListBinding.edtCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NetBankingProvidersFragment.this.allNetBankingListViewModel.cancelTextVisibility.set(8);
                NetBankingProvidersFragment.this.lytNetbankingBankListBinding.searchView.setText("");
            }
        });
        this.allNetBankingListViewModel.cancelTextVisibility.set(8);
        this.lytNetbankingBankListBinding.tvSelectDebitCard.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onActivityCreated$0(view);
            }
        });
        this.lytNetbankingBankListBinding.tvSelectNBFC.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onActivityCreated$1(view);
            }
        });
        this.lytNetbankingBankListBinding.tvSelectCreditCard.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NetBankingProvidersFragment.this.allNetBankingListDataAdapter != null) {
                    NetBankingProvidersFragment.this.lytNetbankingBankListBinding.tvSelectCreditCard.setTextAppearance(R.style.cc_dc_selection_emi_bank_list_selected);
                    TextView textView = NetBankingProvidersFragment.this.lytNetbankingBankListBinding.tvSelectDebitCard;
                    int i10 = R.style.cc_dc_selection_emi_bank_list_unselected;
                    textView.setTextAppearance(i10);
                    NetBankingProvidersFragment.this.lytNetbankingBankListBinding.tvSelectNBFC.setTextAppearance(i10);
                    NetBankingProvidersFragment netBankingProvidersFragment = NetBankingProvidersFragment.this;
                    netBankingProvidersFragment.animateTabIndicator(netBankingProvidersFragment.getTabPosition(true, false, false));
                    NetBankingProvidersFragment.this.allNetBankingListDataAdapter.showCreditCardsOnly(NetBankingProvidersFragment.this.lytNetbankingBankListBinding.searchView.getText().toString());
                }
            }
        });
    }

    public void onBackPressed() {
        BottomSheetCloseListener bottomSheetCloseListener = this.bottomSheetCloseListener;
        if (bottomSheetCloseListener != null) {
            this.lastSelectedChannel = null;
            bottomSheetCloseListener.closeBottomSheet();
            this.bottomSheetCloseListener = null;
            onDismiss(getDialog());
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isFromEmi = arguments.getBoolean("fromemi", false);
            this.isFromMandate = arguments.getBoolean("from_mandate", false);
            this.isLoggedIn = arguments.getBoolean(SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, false);
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        setStyle(0, R.style.FullScreenDialogStyle);
        View viewInflate = View.inflate(getActivity(), R.layout.native_sdk_netbanking_bank_list, null);
        bottomSheetDialog.setContentView(viewInflate);
        ViewGroup.LayoutParams layoutParams = ((View) viewInflate.getParent()).getLayoutParams();
        layoutParams.height = -1;
        ((View) viewInflate.getParent()).setLayoutParams(layoutParams);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) viewInflate.getParent());
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setDraggable(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ActionBar supportActionBar;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.lytNetbankingBankListBinding = NativeSdkNetbankingBankListBinding.inflate(LayoutInflater.from(getActivity()), viewGroup, false);
        if (getActivity() != null && (supportActionBar = ((AppCompatActivity) getActivity()).getSupportActionBar()) != null) {
            supportActionBar.uTIfLNK0();
        }
        if (this.isFromEmi) {
            this.lytNetbankingBankListBinding.tnc.setVisibility(0);
        } else {
            this.lytNetbankingBankListBinding.tnc.setVisibility(8);
        }
        this.lytNetbankingBankListBinding.tnc.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NetBankingProvidersFragment.this.clickTnC();
            }
        });
        this.lytNetbankingBankListBinding.imgCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NetBankingProvidersFragment.this.onBackPressed();
            }
        });
        AllNetBankingListViewModel allNetBankingListViewModel = new AllNetBankingListViewModel(getContext(), this.isFromEmi, this.isFromMandate, this, this.listener);
        this.allNetBankingListViewModel = allNetBankingListViewModel;
        this.lytNetbankingBankListBinding.setAllNetBankingViewModel(allNetBankingListViewModel);
        if (isNotNetBankingFlow()) {
            this.lytNetbankingBankListBinding.llChangesAndOfferDetail.setVisibility(8);
            this.lytNetbankingBankListBinding.ProceedPayButton.setVisibility(8);
            this.lytNetbankingBankListBinding.cfAndOfferDetail.setVisibility(8);
            this.lytNetbankingBankListBinding.tvSelectBank.setVisibility(8);
            this.lytNetbankingBankListBinding.imgCancel.setVisibility(8);
        } else {
            ChargesAndOfferDetailView.ChargesAndOfferDataListener changesAndOfferDataListener = this.allNetBankingListViewModel.getChangesAndOfferDataListener();
            if (changesAndOfferDataListener == null) {
                this.lytNetbankingBankListBinding.llChangesAndOfferDetail.setVisibility(8);
            } else {
                NativeSdkNetbankingBankListBinding nativeSdkNetbankingBankListBinding = this.lytNetbankingBankListBinding;
                nativeSdkNetbankingBankListBinding.llChangesAndOfferDetail.initialize(changesAndOfferDataListener, nativeSdkNetbankingBankListBinding.cfAndOfferDetail);
                this.lytNetbankingBankListBinding.llChangesAndOfferDetail.refresh();
            }
        }
        this.lytNetbankingBankListBinding.ProceedPayButton.registerProceedButtonLifecycle(this);
        this.allNetBankingListViewModel.updateProceedButtonState(false);
        if (this.emiListener != null && getContext() != null) {
            this.emiListener.setBottomSheetTitleNBProvider(getContext().getString(R.string.pg_emi_title));
        }
        return this.lytNetbankingBankListBinding.getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.lastSelectedChannel = null;
        this.allNetBankingListViewModel.clearChargesAndOffer();
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onEmptyList(boolean z10) {
        this.lytNetbankingBankListBinding.listEmptyLayoutContainer.getRoot().setVisibility(0);
        if (z10) {
            this.lytNetbankingBankListBinding.listEmptyLayoutContainer.txvMsg.setText(R.string.pg_native_nb_list_empty_mg);
        } else {
            this.lytNetbankingBankListBinding.searchGp.setVisibility(8);
            this.lytNetbankingBankListBinding.listEmptyLayoutContainer.txvMsg.setText(R.string.pg_native_no_result_found);
        }
        this.allNetBankingListViewModel.netbakingRecyclerVisiblity.set(8);
        this.allNetBankingListViewModel.updateProceedButtonState(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onListUpdate(List<SectionWrapper> list) {
        if (list != null) {
            this.dataList.clear();
            HashMap map = new HashMap();
            for (SectionWrapper sectionWrapper : list) {
                this.dataList.add(sectionWrapper);
                map.put(sectionWrapper.childSections.getChannelName().charAt(0) + "", Boolean.TRUE);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onNetBankingListReceived(NbPayOption nbPayOption) {
        if (nbPayOption == null) {
            onEmptyList(false);
            AllNetBankingListViewModel allNetBankingListViewModel = this.allNetBankingListViewModel;
            if (allNetBankingListViewModel != null) {
                allNetBankingListViewModel.progressBarVisiblity.set(8);
                return;
            }
            return;
        }
        onNonEmptyList();
        this.nbPayOption = nbPayOption;
        this.allNetBankingListViewModel.setPayMode(nbPayOption.getPaymentMode());
        initAdapter();
        this.lytNetbankingBankListBinding.searchView.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NetBankingProvidersFragment.this.checkListAfterSearch();
                    }
                }, 10L);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                if (NetBankingProvidersFragment.this.allNetBankingListDataAdapter != null) {
                    NetBankingProvidersFragment.this.allNetBankingListDataAdapter.getFilter().filter(charSequence);
                    NetBankingProvidersFragment.this.clearSelectionForNetBanking();
                }
                if (charSequence.length() > 0) {
                    NetBankingProvidersFragment.this.allNetBankingListViewModel.cancelTextVisibility.set(0);
                } else {
                    NetBankingProvidersFragment.this.allNetBankingListViewModel.cancelTextVisibility.set(8);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.NetBankingProviderListner
    public void onNonEmptyList() {
        this.lytNetbankingBankListBinding.listEmptyLayoutContainer.getRoot().setVisibility(8);
        this.lytNetbankingBankListBinding.searchGp.setVisibility(0);
        this.allNetBankingListViewModel.netbakingRecyclerVisiblity.set(0);
        if (isNotNetBankingFlow()) {
            this.allNetBankingListViewModel.updateProceedButtonState(false);
        }
    }

    public void setEmiListener(EMIBankSelectionListener eMIBankSelectionListener) {
        this.emiListener = eMIBankSelectionListener;
    }

    public void setListener(BaseViewActions baseViewActions) {
        this.listener = baseViewActions;
    }

    public void setMandateListener(MandateBankSelectedListener mandateBankSelectedListener) {
        this.mandateListener = mandateBankSelectedListener;
    }

    public void setSubventionBankList(ArrayList<BankData> arrayList) {
        this.subventionBankList = arrayList;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int i10) {
        View viewInflate = View.inflate(getActivity(), R.layout.native_sdk_netbanking_bank_list, null);
        dialog.setContentView(viewInflate);
        ((View) viewInflate.getParent()).setBackgroundColor(getResources().getColor(R.color.transparent));
    }

    public NetBankingProvidersFragment(BottomSheetCloseListener bottomSheetCloseListener) {
        this.bottomSheetCloseListener = bottomSheetCloseListener;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.NetworkUnavailable
    public void onNetworkUnavailable(Request request) {
    }
}
