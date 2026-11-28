package net.one97.paytm.nativesdk.bank_mandate.view;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.utility.imagelib.VVpVRy;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.MandateAccountDetails;
import net.one97.paytm.nativesdk.bank_mandate.listeners.MandateViewActionListener;
import net.one97.paytm.nativesdk.bank_mandate.viewModel.BankMandateSubDetailsViewModel;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonState;
import net.one97.paytm.nativesdk.databinding.FragmentBankMandateSubDetailsBinding;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankMandateSubscriptionDetailsFragment extends p562sd.HicDZW implements BaseViewActions, TransactionListener {
    private static final String MANDATE = "MANDATE";
    public static final String TAG = "BankMandateSubscriptionDetailsFragment";
    private BankMandateSubDetailsViewModel bankMandateSubDetailsViewModel;
    private FragmentBankMandateSubDetailsBinding lytBankMandateSubDetailsBinding;
    private MandateViewActionListener mListener;
    private MandateAccountDetails mandateAccountDetails;
    private TransactionProcessingBottomSheet transactionProcessingBottomSheet = null;

    private String displayAuthTextMessage(String str) {
        str.getClass();
        switch (str) {
            case "PAN":
                return requireContext().getResources().getText(R.string.pg_mandate_pan_customer_id_message).toString();
            case "DEBIT_CARD":
                return requireContext().getResources().getText(R.string.pg_mandate_debit_card_message).toString();
            case "AADHAR":
                return requireContext().getResources().getText(R.string.pg_mandate_aadhaar_message).toString();
            case "NET_BANKING":
                return requireContext().getResources().getText(R.string.pg_mandate_net_banking_message).toString();
            default:
                return "";
        }
    }

    public static BankMandateSubscriptionDetailsFragment getInstance() {
        return new BankMandateSubscriptionDetailsFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        this.bankMandateSubDetailsViewModel.startTransaction(getActivity(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        onBackPressed();
    }

    public static BankMandateSubscriptionDetailsFragment newInstance(MandateAccountDetails mandateAccountDetails) {
        BankMandateSubscriptionDetailsFragment bankMandateSubscriptionDetailsFragment = new BankMandateSubscriptionDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(MANDATE, mandateAccountDetails);
        bankMandateSubscriptionDetailsFragment.setArguments(bundle);
        return bankMandateSubscriptionDetailsFragment;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public boolean checkValidatePromoText(boolean z10) {
        ChargesAndOfferDetailView chargesAndOfferDetailView = this.lytBankMandateSubDetailsBinding.llChangesAndOfferDetail;
        return chargesAndOfferDetailView != null && chargesAndOfferDetailView.checkValidatePromoText(z10);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void clearChargesAndOffer() {
        ChargesAndOfferDetailView chargesAndOfferDetailView = this.lytBankMandateSubDetailsBinding.llChangesAndOfferDetail;
        if (chargesAndOfferDetailView != null) {
            chargesAndOfferDetailView.clear();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.lytBankMandateSubDetailsBinding.lnrProceedMandate.setEnabled(false);
        this.lytBankMandateSubDetailsBinding.btnConfirm.setEnabled(false);
        this.lytBankMandateSubDetailsBinding.btnConfirm.setClickable(false);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.lytBankMandateSubDetailsBinding.lnrProceedMandate.setEnabled(true);
        this.lytBankMandateSubDetailsBinding.btnConfirm.setEnabled(true);
        this.lytBankMandateSubDetailsBinding.btnConfirm.setClickable(true);
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void fetchChargesAndOffer() {
        ChargesAndOfferDetailView chargesAndOfferDetailView = this.lytBankMandateSubDetailsBinding.llChangesAndOfferDetail;
        if (chargesAndOfferDetailView != null) {
            chargesAndOfferDetailView.refresh();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public boolean getViewSelected() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewKeyboardUtils.hideKeyboard(getActivity());
    }

    public void onBackPressed() {
        this.mListener.onCloseClick();
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (supportFragmentManager == null) {
            return;
        }
        supportFragmentManager.fJF5ikJ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.mandateAccountDetails = (MandateAccountDetails) getArguments().getSerializable(MANDATE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.lytBankMandateSubDetailsBinding = (FragmentBankMandateSubDetailsBinding) androidx.databinding.W7Cnq5.oZ7qYn(getLayoutInflater(), R.layout.fragment_bank_mandate_sub_details, null, false);
        BankMandateSubDetailsViewModel bankMandateSubDetailsViewModel = new BankMandateSubDetailsViewModel(getActivity(), this.mandateAccountDetails, this);
        this.bankMandateSubDetailsViewModel = bankMandateSubDetailsViewModel;
        this.lytBankMandateSubDetailsBinding.setBankMandateSubDetailsViewModel(bankMandateSubDetailsViewModel);
        ChargesAndOfferDetailView.ChargesAndOfferDataListener changesAndOfferDataListener = this.bankMandateSubDetailsViewModel.getChangesAndOfferDataListener();
        if (changesAndOfferDataListener == null) {
            this.lytBankMandateSubDetailsBinding.llChangesAndOfferDetail.setVisibility(8);
        } else {
            this.lytBankMandateSubDetailsBinding.llChangesAndOfferDetail.initialize(changesAndOfferDataListener, null);
            this.lytBankMandateSubDetailsBinding.llChangesAndOfferDetail.refresh();
        }
        MandateAccountDetails mandateAccountDetails = this.mandateAccountDetails;
        if (mandateAccountDetails != null && mandateAccountDetails.getIconUrl() != null) {
            VVpVRy.zPJpxWz(getActivity()).pIeOLUO0(this.mandateAccountDetails.getIconUrl()).oFBLnx7(this.lytBankMandateSubDetailsBinding.ivBankSubLogo);
            if (DirectPaymentBL.getInstance().isMandateAuthModeEnabled() && !this.mandateAccountDetails.getAuthType().isEmpty()) {
                this.lytBankMandateSubDetailsBinding.tvAuthTypeDesc.setVisibility(0);
                this.lytBankMandateSubDetailsBinding.tvAuthTypeDesc.setText(displayAuthTextMessage(this.mandateAccountDetails.getAuthType()));
            }
        }
        this.lytBankMandateSubDetailsBinding.btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreateView$0(view);
            }
        });
        this.lytBankMandateSubDetailsBinding.ivCloseSubsDetails.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.bank_mandate.view.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$onCreateView$1(view);
            }
        });
        DirectPaymentBL.getInstance().setMandateFlowStage("bank_confirm");
        return this.lytBankMandateSubDetailsBinding.getRoot();
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStart() {
        if (getActivity() != null) {
            TransactionProcessingBottomSheet transactionProcessingBottomSheet = new TransactionProcessingBottomSheet();
            this.transactionProcessingBottomSheet = transactionProcessingBottomSheet;
            transactionProcessingBottomSheet.show(getActivity().getSupportFragmentManager(), TransactionProcessingBottomSheet.class.getSimpleName());
        } else {
            LottieAnimationView lottieAnimationView = this.lytBankMandateSubDetailsBinding.ltvLoading;
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("Payments-Loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
            disableProceedButton();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStop() {
        TransactionProcessingBottomSheet transactionProcessingBottomSheet = this.transactionProcessingBottomSheet;
        if (transactionProcessingBottomSheet != null) {
            transactionProcessingBottomSheet.dismissAllowingStateLoss();
            return;
        }
        LottieAnimationView lottieAnimationView = this.lytBankMandateSubDetailsBinding.ltvLoading;
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.clearAnimation();
        enableProceedButton();
    }

    public void setListener(MandateViewActionListener mandateViewActionListener) {
        this.mListener = mandateViewActionListener;
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void updateBottomSheetHeader() {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void isViewSelected(boolean z10) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void registerBroadcastReceiver(BroadcastReceiver broadcastReceiver) {
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void updateProceedButtonState(ProceedButtonState proceedButtonState) {
    }
}
