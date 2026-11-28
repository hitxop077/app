package net.one97.paytm.nativesdk.bank_mandate.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.GridLayoutManager;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.DeviceInfoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.bank_mandate.adapter.BankMandateAuthenticateAdapter;
import net.one97.paytm.nativesdk.bank_mandate.adapter.BankMandateBankSelectAdapter;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.BankMandatePTCModel;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.MandateAccountDetails;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.bank_mandate.listeners.BankMandateAuthListener;
import net.one97.paytm.nativesdk.bank_mandate.listeners.MandateBankSelectedListener;
import net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.BankMandateViewModel;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.databinding.BankEMandateNewAcBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel;
import net.one97.paytm.nativesdk.instruments.netbanking.listeners.RecyclerItemClickListner;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankMandateView extends PGBaseView implements MandateViewActionListener {
    private String accountType;
    private BankMandateBankSelectAdapter adapter;
    private String authType;
    private ArrayList<PayChannelOptions> availableBanks;
    private BankEMandateNewAcBinding bankEMandateNewAcBinding;
    private BankMandateViewModel bankMandateViewModel;
    private String channelCode;
    private FragmentManager fragmentManager;
    private String iconUrl;
    private boolean isViewAllClicked;
    private Q5YIo mImplViewModel;
    private MandateAccountDetails mandateAccountDetails;
    private PaymentModes paymentModes;

    public BankMandateView(Context context, Instruments instruments, FragmentManager fragmentManager) {
        super(instruments, context);
        this.iconUrl = "";
        this.authType = "";
        this.channelCode = "";
        this.accountType = "";
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.bankMandateViewModel = new BankMandateViewModel(context, this);
    }

    private int calculateSpanCountForAuthModes() {
        Context context = this.context;
        if (!(context instanceof AppCompatActivity)) {
            return 2;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        int screenWidth = DeviceInfoUtils.getScreenWidth(appCompatActivity);
        float density = DeviceInfoUtils.getDensity(appCompatActivity);
        return Math.min(Math.max(Math.max(1, (screenWidth - ((int) (16 * density))) / ((int) (120 * density))), 1), 4);
    }

    private boolean checkFieldsValidation() {
        if (!ValidationUtils.validateBankAccountNumber(this.bankEMandateNewAcBinding.tiEtBankAc.getText().toString())) {
            this.bankEMandateNewAcBinding.tilEnterBankAc.setError(this.context.getResources().getString(R.string.pg_invalid_account_number_error));
            return false;
        }
        if (!ValidationUtils.isValidIFSCode(this.bankEMandateNewAcBinding.tiEtIfsc.getText().toString())) {
            this.bankEMandateNewAcBinding.tilEnterIfsc.setError(this.context.getResources().getString(R.string.pg_invalid_ifsc_error));
            return false;
        }
        if (this.bankEMandateNewAcBinding.tiEtName.getText().toString().trim().matches("^[A-Za-z\\s]+$")) {
            return true;
        }
        this.bankEMandateNewAcBinding.tilEnterName.setError(this.context.getResources().getString(R.string.pg_invalid_name_error));
        return false;
    }

    private int getNoticeStrongTextColor() {
        return SafeColors.color(this.context, Kc.AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong);
    }

    private List<String> getOrderedAuthModes(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            if (list.contains("DEBIT_CARD")) {
                arrayList.add("DEBIT_CARD");
            }
            if (list.contains("NET_BANKING")) {
                arrayList.add("NET_BANKING");
            }
            if (list.contains(SDKConstants.AADHAR)) {
                arrayList.add(SDKConstants.AADHAR);
            }
            if (list.contains(SDKConstants.CUSTID) || list.contains(SDKConstants.PAN)) {
                arrayList.add(SDKConstants.PAN);
            }
        }
        return arrayList;
    }

    private PayChannelOptions getViewAllBankPayOption() {
        PayChannelOptions payChannelOptions = new PayChannelOptions();
        payChannelOptions.setChannelName(this.context.getString(R.string.pg_other_banks));
        return payChannelOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideEnterDetailsKeyboard() {
        if (ViewKeyboardUtils.hideKeyboard((Activity) this.context)) {
            return;
        }
        ViewKeyboardUtils.hideKeyboard(this.bankEMandateNewAcBinding.getRoot(), this.context);
    }

    private void initView() {
        selectedView();
        sendBroadcast(false);
        this.paymentModes = DirectPaymentBL.getInstance().getInstrument(PayMethodType.BANK_MANDATE);
        MandateAccountDetails mandateAccountDetails = DirectPaymentBL.getInstance().getMandateAccountDetails();
        this.mandateAccountDetails = mandateAccountDetails;
        if (mandateAccountDetails == null) {
            setBottomSheetTitle(this.context.getResources().getString(R.string.pg_subs_e_nach_select_bank_text));
            this.bankMandateViewModel.showBankSelectView();
            PaymentModes paymentModes = this.paymentModes;
            if (paymentModes != null && paymentModes.getPayChannelOptions() != null && !this.paymentModes.getPayChannelOptions().isEmpty()) {
                setMandateAdapter();
            }
        } else {
            setBottomSheetTitle(this.context.getResources().getString(R.string.pg_verify_details_text));
            this.bankMandateViewModel.hideBankSelectView();
            setViewsFocus(this.bankEMandateNewAcBinding.tiEtName, false);
            setViewsFocus(this.bankEMandateNewAcBinding.tiEtBankAc, false);
            setViewsFocus(this.bankEMandateNewAcBinding.tiEtIfsc, false);
            this.bankMandateViewModel.tvBankMandateChangeVisibility.set(8);
            if (!TextUtils.isEmpty(this.mandateAccountDetails.getChannelName())) {
                this.bankEMandateNewAcBinding.tvBankMandateSelectedBank.setText(this.mandateAccountDetails.getChannelName());
                this.channelCode = this.mandateAccountDetails.getChannelCode();
                this.authType = "";
                VVpVRy.zPJpxWz(this.context).pIeOLUO0(this.mandateAccountDetails.getIconUrl()).oFBLnx7(this.bankEMandateNewAcBinding.ivBankMandateSelectedLogo);
                this.iconUrl = this.mandateAccountDetails.getIconUrl();
            }
            if (!TextUtils.isEmpty(this.mandateAccountDetails.getAccountHolderName())) {
                this.bankEMandateNewAcBinding.tiEtName.setText(this.mandateAccountDetails.getAccountHolderName());
            }
            if (!TextUtils.isEmpty(this.mandateAccountDetails.getAccountNumber())) {
                this.bankEMandateNewAcBinding.tiEtBankAc.setText(this.mandateAccountDetails.getAccountNumber());
            }
            if (!TextUtils.isEmpty(this.mandateAccountDetails.getIfsc())) {
                this.bankEMandateNewAcBinding.tiEtIfsc.setText(this.mandateAccountDetails.getIfsc());
            }
        }
        setTextChangeListener();
        setTypeFaceForTextInputLayout();
        this.bankEMandateNewAcBinding.btnProceedMandate.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$initView$1(view);
            }
        });
        String amountDeductionInfo = SDKUtility.setAmountDeductionInfo(this.context);
        if (amountDeductionInfo != null) {
            this.bankEMandateNewAcBinding.tvProceedDeductInfo.setText(amountDeductionInfo);
            this.bankEMandateNewAcBinding.tvProceedDeductInfo.setVisibility(0);
        }
    }

    private void initializeAccountTypeRadioButton() {
        setupAccountTypeRadioButtonListener();
        this.bankEMandateNewAcBinding.clAccountTypeRadio.setVisibility(0);
        this.bankEMandateNewAcBinding.rbSavingsAccountType.setChecked(true);
        this.bankEMandateNewAcBinding.rbCurrentAccountType.setChecked(false);
        this.accountType = SDKConstants.SAVINGS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(BankMandatePTCModel bankMandatePTCModel) {
        if (bankMandatePTCModel != null) {
            startMandateDetailsFragment(bankMandatePTCModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        if (checkFieldsValidation()) {
            try {
                if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo() == null || this.context == null) {
                    return;
                }
                this.bankMandateViewModel.getBankMandatePTCModel(this.bankEMandateNewAcBinding.tiEtBankAc.getText().toString(), this.bankEMandateNewAcBinding.tiEtName.getText().toString(), this.bankEMandateNewAcBinding.tiEtIfsc.getText().toString(), this.authType, this.channelCode, DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo(), this.paymentModes, this.accountType).observe((RkdvoZ) this.context, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.HicDZW
                    @Override // androidx.lifecycle.RNKsLmd
                    public final void onChanged(Object obj) {
                        this.njNibPNp.lambda$initView$0((BankMandatePTCModel) obj);
                    }
                });
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAuthAdapter$3(boolean z10, PayChannelOptions payChannelOptions, String str) {
        this.authType = str;
        if (z10) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("Auth Mode", SDKConstants.GA_SUBS_SELECT_ENACH_AUTH, SDKConstants.GA_SUBS_ENACH_SCRREN_BANK_ENTER));
        } else if (payChannelOptions != null) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("Auth Mode", SDKConstants.GA_SUBS_SELECT_ENACH_AUTH, SDKConstants.GA_SUBS_ENACH_SCRREN_BANK_ENTER, !TextUtils.isEmpty(payChannelOptions.getChannelName()) ? payChannelOptions.getChannelName() : "", this.authType));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupAccountTypeRadioButtonListener$4(View view) {
        if (this.bankEMandateNewAcBinding.rbSavingsAccountType.isChecked()) {
            this.accountType = SDKConstants.SAVINGS;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupAccountTypeRadioButtonListener$5(View view) {
        if (this.bankEMandateNewAcBinding.rbCurrentAccountType.isChecked()) {
            this.accountType = SDKConstants.CURRENT;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAllBanksList() {
        NetBankingProvidersFragment netBankingProvidersFragment = NetBankingProvidersFragment.getInstance(true, false, true, null);
        UvR31Td uvR31TdRtsRj = this.fragmentManager.rtsRj();
        uvR31TdRtsRj.aXYSYCVY(R.id.child_container, netBankingProvidersFragment);
        uvR31TdRtsRj.oZ7qYn(null);
        uvR31TdRtsRj.qLLw0g();
        netBankingProvidersFragment.setMandateListener(new MandateBankSelectedListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.W7Cnq5
            @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateBankSelectedListener
            public final void onBankSelected(PayChannelOptions payChannelOptions) {
                this.eszJ2B0a.lambda$loadAllBanksList$2(payChannelOptions);
            }
        });
        netBankingProvidersFragment.setListener(this);
        this.bankMandateViewModel.hideAllViews();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onSelectBank, reason: merged with bridge method [inline-methods] */
    public void lambda$loadAllBanksList$2(PayChannelOptions payChannelOptions) {
        if (payChannelOptions == null) {
            return;
        }
        if (this.isViewAllClicked) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams(SDKConstants.GA_SUBS_EC_SELECT_BANK, SDKConstants.GA_SUBS_SELECT_ENACH_VIEW_ALL_PICK_BANK, "ENACH_bank_selection"));
        } else {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams(SDKConstants.GA_SUBS_EC_SELECT_BANK, SDKConstants.GA_SUBS_SELECT_ENACH_SELECT, "ENACH_bank_selection"));
        }
        DirectPaymentBL.getInstance().setMandateFlowStage("bank_enter");
        this.bankEMandateNewAcBinding.tvBankMandateSelectedBank.setText(payChannelOptions.getChannelName());
        this.bankEMandateNewAcBinding.tiEtIfsc.setText("");
        this.bankEMandateNewAcBinding.tiEtBankAc.setText("");
        this.bankEMandateNewAcBinding.tiEtName.setText("");
        this.channelCode = payChannelOptions.getChannelCode();
        if (DirectPaymentBL.getInstance().isMandateAuthModeEnabled()) {
            this.authType = "";
            initializeAccountTypeRadioButton();
            if (payChannelOptions.getMandateAuthMode() != null && !payChannelOptions.getMandateAuthMode().isEmpty()) {
                setAuthAdapter(false, payChannelOptions);
            }
        }
        VVpVRy.zPJpxWz(this.context).pIeOLUO0(payChannelOptions.getIconUrl()).oFBLnx7(this.bankEMandateNewAcBinding.ivBankMandateSelectedLogo);
        this.iconUrl = payChannelOptions.getIconUrl();
        if (DirectPaymentBL.getInstance().getSavedMandateBanksItemList() != null && DirectPaymentBL.getInstance().getSavedMandateBanksItemList().size() > 0) {
            List<SavedMandateBanksItem> savedMandateBanksItemList = DirectPaymentBL.getInstance().getSavedMandateBanksItemList();
            for (int i10 = 0; i10 < savedMandateBanksItemList.size(); i10++) {
                if ((savedMandateBanksItemList.get(i10).getChannelName() != null && payChannelOptions.getChannelName() != null && savedMandateBanksItemList.get(i10).getChannelName().equalsIgnoreCase(payChannelOptions.getChannelName())) || (savedMandateBanksItemList.get(i10).getChannelCode() != null && payChannelOptions.getChannelCode() != null && savedMandateBanksItemList.get(i10).getChannelCode().equalsIgnoreCase(payChannelOptions.getChannelCode()))) {
                    this.bankEMandateNewAcBinding.tiEtIfsc.setText(savedMandateBanksItemList.get(i10).getIfsc());
                    this.bankEMandateNewAcBinding.tiEtName.setText(savedMandateBanksItemList.get(i10).getAccountHolderName());
                    break;
                }
            }
        }
        setBottomSheetTitle(this.context.getResources().getString(R.string.pg_enter_details_text));
        this.bankMandateViewModel.hideBankSelectView();
        setViewsFocus(this.bankEMandateNewAcBinding.tiEtName, true);
        setViewsFocus(this.bankEMandateNewAcBinding.tiEtBankAc, true);
        setViewsFocus(this.bankEMandateNewAcBinding.tiEtIfsc, true);
        this.bankMandateViewModel.tvBankMandateChangeVisibility.set(0);
        this.bankEMandateNewAcBinding.tvBankMandateChange.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BankMandateView bankMandateView = BankMandateView.this;
                bankMandateView.setBottomSheetTitle(((PaytmBaseView) bankMandateView).context.getResources().getString(R.string.pg_subs_e_nach_select_bank_text));
                BankMandateView.this.hideEnterDetailsKeyboard();
                BankMandateView.this.bankMandateViewModel.showBankSelectView();
                if (BankMandateView.this.adapter != null && DirectPaymentBL.getInstance().getSelectedMandateBank() != null) {
                    BankMandateView.this.adapter.notifyDataSetChanged();
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams(SDKConstants.GA_SUBS_EC_SELECT_BANK, SDKConstants.GA_SUBS_SELECT_ENACH_BANK_CHANGE, SDKConstants.GA_SUBS_ENACH_SCRREN_BANK_ENTER));
            }
        });
    }

    private void sendBroadcast(boolean z10) {
        DirectPaymentBL.getInstance().setSelectedMandateBank(null);
        Intent intent = new Intent();
        if (z10) {
            intent.setAction(SDKConstants.CLOSE_BOTTOMSHEET);
        } else {
            intent.setAction(SDKConstants.DISABLE_PAY_BOTTOMSHEET);
        }
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    private void setAuthAdapter(final boolean z10, final PayChannelOptions payChannelOptions) {
        List<String> orderedAuthModes = getOrderedAuthModes(z10 ? this.mandateAccountDetails.getMandateAuthMode() : payChannelOptions.getMandateAuthMode());
        if (orderedAuthModes.isEmpty()) {
            return;
        }
        this.bankEMandateNewAcBinding.tvAuthTypeTitle.setVisibility(0);
        this.bankEMandateNewAcBinding.rvAuthModes.setVisibility(0);
        this.bankEMandateNewAcBinding.tvAuthTypeTitle.setText(this.context.getResources().getString(R.string.pg_subs_e_nach_authenticate_using));
        BankMandateAuthenticateAdapter bankMandateAuthenticateAdapter = new BankMandateAuthenticateAdapter(this.context, orderedAuthModes, new BankMandateAuthListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.GU39Hcg
            @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.BankMandateAuthListener
            public final void onAuthTypeSelected(String str) {
                this.eszJ2B0a.lambda$setAuthAdapter$3(z10, payChannelOptions, str);
            }
        });
        int iCalculateSpanCountForAuthModes = calculateSpanCountForAuthModes();
        this.bankEMandateNewAcBinding.rvAuthModes.setHasFixedSize(true);
        this.bankEMandateNewAcBinding.rvAuthModes.setLayoutManager(new GridLayoutManager(this.context, iCalculateSpanCountForAuthModes));
        this.bankEMandateNewAcBinding.rvAuthModes.setAdapter(bankMandateAuthenticateAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottomSheetTitle(String str) {
        Q5YIo q5YIo = this.mImplViewModel;
        if (q5YIo != null) {
            ((GridBottomSheetViewModel) q5YIo).setTitleText(str);
        }
    }

    private void setMandateAdapter() {
        final ArrayList<PayChannelOptions> bankMandatePayChannelOptions = SDKUtils.getBankMandatePayChannelOptions(this.paymentModes.getPayChannelOptions());
        this.availableBanks = bankMandatePayChannelOptions;
        final ArrayList arrayList = new ArrayList();
        int iMin = Math.min(8, bankMandatePayChannelOptions.size());
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(bankMandatePayChannelOptions.get(i10));
        }
        arrayList.add(getViewAllBankPayOption());
        this.adapter = new BankMandateBankSelectAdapter(this.context, arrayList);
        this.bankEMandateNewAcBinding.rvGridBankList.setHasFixedSize(true);
        this.bankEMandateNewAcBinding.rvGridBankList.setLayoutManager(new GridLayoutManager(this.context, 3));
        this.bankEMandateNewAcBinding.rvGridBankList.setAdapter(this.adapter);
        this.bankEMandateNewAcBinding.rvGridBankList.addOnItemTouchListener(new RecyclerItemClickListner(this.context, new RecyclerItemClickListner.OnItemClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView.1
            @Override // net.one97.paytm.nativesdk.instruments.netbanking.listeners.RecyclerItemClickListner.OnItemClickListener
            public void onItemClick(View view, int i11) {
                if (i11 == -1) {
                    return;
                }
                if (BankMandateView.this.adapter != null) {
                    DirectPaymentBL.getInstance().setSelectedMandateBank(((PayChannelOptions) arrayList.get(i11)).getChannelCode());
                    BankMandateView.this.adapter.notifyDataSetChanged();
                }
                if (i11 != 8) {
                    BankMandateView.this.lambda$loadAllBanksList$2((PayChannelOptions) bankMandatePayChannelOptions.get(i11));
                    return;
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams(SDKConstants.GA_SUBS_EC_SELECT_BANK, SDKConstants.GA_SUBS_SELECT_ENACH_VIEW_ALL, "ENACH_bank_viewAll"));
                BankMandateView.this.isViewAllClicked = true;
                BankMandateView.this.loadAllBanksList();
            }
        }));
    }

    private void setTextChangeListener() {
        this.bankEMandateNewAcBinding.tiEtName.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BankMandateView.this.bankEMandateNewAcBinding.tilEnterName.setError(null);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
        this.bankEMandateNewAcBinding.tiEtBankAc.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView.4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BankMandateView.this.bankEMandateNewAcBinding.tilEnterBankAc.setError(null);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
        this.bankEMandateNewAcBinding.tiEtIfsc.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                BankMandateView.this.bankEMandateNewAcBinding.tilEnterIfsc.setError(null);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
    }

    private void setTypeFaceForTextInputLayout() {
        TextInputLayout textInputLayout = this.bankEMandateNewAcBinding.tilEnterBankAc;
        Typeface typeface = Typeface.SANS_SERIF;
        textInputLayout.setTypeface(typeface);
        this.bankEMandateNewAcBinding.tilEnterIfsc.setTypeface(typeface);
        this.bankEMandateNewAcBinding.tilEnterName.setTypeface(typeface);
    }

    private void setViewsFocus(View view, boolean z10) {
        view.setFocusable(z10);
        view.setFocusableInTouchMode(z10);
    }

    private void setupAccountTypeRadioButtonListener() {
        this.bankEMandateNewAcBinding.rbSavingsAccountType.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setupAccountTypeRadioButtonListener$4(view);
            }
        });
        this.bankEMandateNewAcBinding.rbCurrentAccountType.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$setupAccountTypeRadioButtonListener$5(view);
            }
        });
    }

    private void startMandateDetailsFragment(BankMandatePTCModel bankMandatePTCModel) {
        MandateAccountDetails mandateAccountDetails = new MandateAccountDetails();
        mandateAccountDetails.setChannelName(this.bankEMandateNewAcBinding.tvBankMandateSelectedBank.getText().toString());
        mandateAccountDetails.setAccountNumber(bankMandatePTCModel.getAccountNumber());
        mandateAccountDetails.setIfsc(bankMandatePTCModel.getBankIfsc());
        mandateAccountDetails.setIconUrl(this.iconUrl);
        mandateAccountDetails.setAccountHolderName(bankMandatePTCModel.getAccountHolderName());
        mandateAccountDetails.setAccountType(bankMandatePTCModel.getAccountType());
        mandateAccountDetails.setAuthType(bankMandatePTCModel.getAuthType());
        mandateAccountDetails.setMandateType(SDKConstants.NEW_MANDATE);
        mandateAccountDetails.setPaymentMode(this.paymentModes.getPaymentMode());
        new BankMandateSubscriptionDetailsFragment();
        BankMandateSubscriptionDetailsFragment bankMandateSubscriptionDetailsFragmentNewInstance = BankMandateSubscriptionDetailsFragment.newInstance(mandateAccountDetails);
        enableDisableAccessibility(Boolean.FALSE);
        ((InstrumentActivity) this.context).getSupportFragmentManager().rtsRj().eLbhX59K(R.id.fragment_container, bankMandateSubscriptionDetailsFragmentNewInstance, BankMandateSubscriptionDetailsFragment.TAG).oZ7qYn(null).qLLw0g();
        bankMandateSubscriptionDetailsFragmentNewInstance.setListener(this);
    }

    public void checkIfBankMandateFormOpen() {
        if (this.bankEMandateNewAcBinding.clBankMandateBankForm.getVisibility() != 0 || this.mandateAccountDetails != null) {
            onCloseClick();
            return;
        }
        setBottomSheetTitle(this.context.getResources().getString(R.string.pg_subs_e_nach_select_bank_text));
        if (this.adapter != null && DirectPaymentBL.getInstance().getSelectedMandateBank() != null) {
            this.adapter.notifyDataSetChanged();
        }
        hideEnterDetailsKeyboard();
        this.bankMandateViewModel.showBankSelectView();
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void clearAllSelection() {
        this.authType = "";
        if (SDKUtility.isSubscriptionAmountDeductionInfoApplicable()) {
            this.bankEMandateNewAcBinding.tvProceedDeductInfo.setVisibility(8);
        }
        this.bankMandateViewModel.hideAllViews();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        setSelected(false);
        clearAllSelection();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.bankMandateViewModel.updateProceedButtonState(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.bankMandateViewModel.updateProceedButtonState(false);
    }

    public PaytmBaseView getBankMandateView() {
        setGetFocus(false);
        BankEMandateNewAcBinding bankEMandateNewAcBindingBind = BankEMandateNewAcBinding.bind(SdkThemeUtils.inflateSafely(this.context, R.layout.bank_e_mandate_new_ac, null, false));
        this.bankEMandateNewAcBinding = bankEMandateNewAcBindingBind;
        this.view = bankEMandateNewAcBindingBind.getRoot();
        this.bankEMandateNewAcBinding.setBankMandateViewModel(this.bankMandateViewModel);
        DirectPaymentBL.getInstance().setMandateAuthModeEnabled();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void onCloseClick() {
        enableDisableAccessibility(Boolean.TRUE);
        sendBroadcast(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        PaytmBaseView.isOnceClicked = true;
        initView();
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void selectedView() {
        DirectPaymentBL.getInstance().closeOpnedView();
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        DirectPaymentBL.getInstance().setMandateFlowStage("bank_selection");
    }

    public PaytmBaseView getBankMandateView(VaiTyLF vaiTyLF, Class cls) {
        this.mImplViewModel = new KpPYc30(vaiTyLF).eszJ2B0a(cls);
        return getBankMandateView();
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

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void scrollTo(View view) {
    }

    @Override // net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener
    public void setAmount(String str) {
    }
}
