package net.one97.paytm.nativesdk.instruments.emi.view;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.StyleSpan;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.B7egvu;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.VaiTyLF;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import n61oxo9k.LksRT6;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.BankDetail;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionBanks;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator;
import net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener;
import net.one97.paytm.nativesdk.common.listeners.TransactionListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.databinding.EmiLayoutBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiCardListData;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emi.mapper.Mapper;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback;
import net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.DcEmiMobileNumberEligibilityCheckFragment;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.views.EmiItemWiseSubventionDetailsFragment;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel;
import net.one97.paytm.nativesdk.instruments.emi.banklist.EmiBankListFragment;
import net.one97.paytm.nativesdk.instruments.emi.banklist.EmiTenureListAsBankSelectionFragment;
import net.one97.paytm.nativesdk.instruments.emi.fragments.EmiFlowCardPaymentFragment;
import net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EMIBankSelectionListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.FetchCardDetailsListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.FetchConvenienceFeeForNoCvvCardCallback;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.BankFlowEmiSavedCardListFragment;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import p497q7.Kuh1mAB7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiView extends PGBaseView implements EmiClickListener, EMIBankSelectionListener, SavedCardPlanSelectionLister, IBankFlowCommunicator, FetchConvenienceFeeForNoCvvCardCallback, EmiBottomSheetToEmiViewCommunicator {
    private static final String TAG = "EmiView";
    private Runnable afterConvFeeFetchRun;
    private Set<Pair<String, String>> bankDcEmiEligibilityMap;
    private Dialog bankOffersProgressDialog;
    private EmiBankListFragment banksFragment;
    private EmiLayoutBinding emiLayoutBinding;
    private SingleLiveEvent<Boolean> emiProceedButtonProgressBarController;
    private EmiViewModel emiViewModel;
    protected FragmentManager fragmentManager;
    private boolean isBankFlow;
    private final ArrayList<BankData> mEmiBankList;
    private EmiSavedCardListAdapter mEmiSavedCardListAdapter;
    private Q5YIo mImplViewModel;
    private WeakReference<ProgressDialog> mProgressDialog;
    private NestedScrollView mRootScrollView;
    private List<EmiListNewCardModel> newCardList;
    private double platformFee;
    private BroadcastReceiver receiver;
    private SavedInstruments savedCardFromSavedCardView;
    private boolean showKfs;
    private boolean showLendingConsent;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.emi.view.EmiView$10, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass10 implements FetchCardDetailsListener {
        public AnonymousClass10() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCardDetailsFetched$0() {
            if (EmiView.this.mRootScrollView != null) {
                EmiView.this.mRootScrollView.scrollTo(0, EmiView.this.emiLayoutBinding.savedCardList.getTop());
            }
        }

        @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.FetchCardDetailsListener
        public void onCardDetailsFetched(FetchCardDetailsResponse fetchCardDetailsResponse, BinResponse binResponse, CardDetails cardDetails) {
            int iCheckIfCardExistAsSavedCard;
            if (binResponse == null && fetchCardDetailsResponse == null) {
                Toast.makeText(((PaytmBaseView) EmiView.this).context, ((PaytmBaseView) EmiView.this).context.getString(R.string.pg_something_went_wrong), 0).show();
                return;
            }
            try {
                if (!ViewKeyboardUtils.hideKeyboard((Activity) ((PaytmBaseView) EmiView.this).context)) {
                    ViewKeyboardUtils.hideKeyboard(EmiView.this.emiLayoutBinding.getRoot(), ((PaytmBaseView) EmiView.this).context);
                }
            } catch (Exception e10) {
                LogUtility.printStackTrace(EmiView.TAG, e10);
            }
            if (EmiView.this.mEmiSavedCardListAdapter != null && fetchCardDetailsResponse != null && (iCheckIfCardExistAsSavedCard = EmiView.this.mEmiSavedCardListAdapter.checkIfCardExistAsSavedCard(fetchCardDetailsResponse.getBody().getCardHash())) != -1) {
                EmiView.this.selectThisNewCard(iCheckIfCardExistAsSavedCard);
                return;
            }
            try {
                EmiView.this.setProceedButtonVisibility(false);
                BinDetail binDetail = binResponse.getBody().getBinDetail();
                cardDetails.setCardType(binDetail.getPaymentMode());
                String strRemoveSpaces = EmiView.this.emiViewModel.removeSpaces(EmiView.this.emiViewModel.cardNumber);
                BankData bankData = new BankData();
                bankData.setBankName(binDetail.getIssuingBank());
                bankData.setBankCode(binDetail.getIssuingBankCode());
                bankData.setCardType(binDetail.getPaymentMode());
                EmiListNewCardModel emiListNewCardModel = new EmiListNewCardModel(strRemoveSpaces, bankData, binResponse, fetchCardDetailsResponse, cardDetails);
                if (EmiView.this.isBankFlow) {
                    EmiView.this.emiLayoutBinding.containerBankList.setVisibility(8);
                    EmiView.this.emiViewModel.visibilitySavedCardListContainer.set(0);
                    EmiView.this.newCardList.add(emiListNewCardModel);
                    EmiView.this.showEmiAvailableSavedCards(true, true, null);
                } else {
                    EmiView.this.emiViewModel.visibilitySavedCardListContainer.set(0);
                    EmiView.this.newCardList.add(emiListNewCardModel);
                    EmiView.this.mEmiSavedCardListAdapter.addNewCard(emiListNewCardModel);
                }
                new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.lambda$onCardDetailsFetched$0();
                    }
                });
                EmiView.this.emiLayoutBinding.etCardNumber.setText("");
            } catch (Exception unused) {
                Toast.makeText(((PaytmBaseView) EmiView.this).context, ((PaytmBaseView) EmiView.this).context.getString(R.string.pg_something_went_wrong), 0).show();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum ViewState {
        INITIAL,
        BANK_SELECTION,
        BANK_SELECTED,
        BANK_SELECTED_FROM_LIST,
        SHOWING_TENURES_BY_BANK,
        SHOWING_BANK_FILTERED_CARD_LIST,
        SHOWING_BANK_LIST,
        FINAL
    }

    public EmiView(Context context, Instruments instruments, FragmentManager fragmentManager) {
        super(instruments, context);
        this.fragmentManager = null;
        this.mEmiSavedCardListAdapter = null;
        this.banksFragment = null;
        this.isBankFlow = false;
        this.mRootScrollView = null;
        this.savedCardFromSavedCardView = null;
        this.bankOffersProgressDialog = null;
        this.mProgressDialog = null;
        this.newCardList = new LinkedList();
        this.platformFee = 0.0d;
        this.emiProceedButtonProgressBarController = new SingleLiveEvent<>();
        this.mEmiBankList = new ArrayList<>();
        this.afterConvFeeFetchRun = null;
        this.showKfs = false;
        this.showLendingConsent = false;
        this.bankDcEmiEligibilityMap = new HashSet();
        this.receiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (SavedCardView.SAVED_CARD_SELECTED.equalsIgnoreCase(intent.getAction())) {
                    EmiView.this.emiViewModel.deSelectAddedCard();
                }
            }
        };
        this.context = context;
        this.fragmentManager = fragmentManager;
    }

    private void addBankListFragment() {
        if (this.banksFragment == null) {
            EmiBankListFragment emiBankListFragmentNewInstance = EmiBankListFragment.INSTANCE.newInstance(this.mEmiBankList);
            this.banksFragment = emiBankListFragmentNewInstance;
            emiBankListFragmentNewInstance.setOnBankSelectedListener(new EmiBankListFragment.OnBankSelectedListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.6
                @Override // net.one97.paytm.nativesdk.instruments.emi.banklist.EmiBankListFragment.OnBankSelectedListener
                public void onBankPaymodeSelected() {
                    EmiView.this.paymodeSelectionChanged(1);
                }

                @Override // net.one97.paytm.nativesdk.instruments.emi.banklist.EmiBankListFragment.OnBankSelectedListener
                public void onEmiBankSelected(BankData bankData) {
                    EmiView.this.onBankSelected(bankData, Boolean.TRUE);
                }

                @Override // net.one97.paytm.nativesdk.instruments.emi.banklist.EmiBankListFragment.OnBankSelectedListener
                public void onViewAllBanksClicked(ArrayList<BankData> arrayList) {
                    if (arrayList.size() > 0) {
                        EmiView.this.openSelectBankActivity(arrayList);
                    }
                }
            }, this);
            UvR31Td uvR31TdRtsRj = this.fragmentManager.rtsRj();
            uvR31TdRtsRj.aXYSYCVY(R.id.majorBankListFragmentContainer, this.banksFragment);
            uvR31TdRtsRj.qLLw0g();
        }
    }

    private void clearEMIPrevState() {
        this.emiViewModel.clearState();
    }

    private void closeBottomSheet() {
        Intent intent = new Intent();
        intent.setAction(SDKConstants.CLOSE_BOTTOMSHEET);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    private void disableWallet() {
        try {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.DESELECT_WALLET);
            aedbszp.MY3jR.aXYSYCVY(this.context).zDWsfFRp(intent);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    private List<Object> getAllSavedAndCachedCards() {
        ArrayList arrayList = new ArrayList();
        EmiSavedCardListAdapter emiSavedCardListAdapter = this.mEmiSavedCardListAdapter;
        if (emiSavedCardListAdapter != null) {
            Iterator<EmiCardListData> it2 = emiSavedCardListAdapter.getCardItemList().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().getCard());
            }
        }
        return arrayList;
    }

    private ArrayList<BankData> getEmiBankListFromPayOption(PayMethodType payMethodType) {
        ArrayList<BankData> arrayList = new ArrayList<>();
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(payMethodType);
        if (instrument != null && instrument.getPayChannelOptions() != null) {
            for (PayChannelOptions payChannelOptions : instrument.getPayChannelOptions()) {
                arrayList.add(mapEmiBank(payChannelOptions.getChannelCode(), payChannelOptions.getBankLogoUrl(), payChannelOptions.getChannelNameRegional(), payChannelOptions.getChannelNameRegional() + getCardTypeName(payChannelOptions.getEmiType()), payChannelOptions.getEmiType(), SDKConstants.STANDARD));
            }
        }
        return arrayList;
    }

    private SpannableStringBuilder getFeeSpannableString() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(this.context.getString(R.string.pg_emi_feeNote));
        spannableString.setSpan(new StyleSpan(1), 0, 5, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    private TransactionListener getPaymentTransactionListener() {
        return new TransactionListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.11
            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
            public void onProgressStart() {
                EmiView.super.onProgressStart();
            }

            @Override // net.one97.paytm.nativesdk.common.listeners.TransactionListener
            public void onProgressStop() {
                EmiView.super.onProgressStop();
            }
        };
    }

    private BankData getSavedCardBankData(SavedInstruments savedInstruments) {
        BankData bankData = new BankData();
        bankData.setType(savedInstruments.getSubventionType());
        bankData.setBankName(savedInstruments.getIssuingBank());
        bankData.setBankCode(savedInstruments.getIssuingBank());
        bankData.setCardType(savedInstruments.getCardDetails().getCardType());
        bankData.setBankNameToShow(savedInstruments.getDisplayName());
        return bankData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTotalPayableAmountBeforeAnyPlanSelection() {
        double platformFee = ConvenienceFeeController.getInstance().isConvenienceFeeEnabled() ? AmountFormatUtils.parseDouble(ConvenienceFeeController.getInstance().getTotalAmount()) : AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount());
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        if (verticalFeeUtility.isPlatformFeeApplicable()) {
            platformFee += verticalFeeUtility.getPlatformFee();
        }
        return String.valueOf(platformFee);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCardSelection(Object obj, int i10, boolean z10) {
        setBottomSheetTitle(this.context.getString(R.string.pg_select_option_emi_offers));
        if (obj instanceof SavedInstruments) {
            paymodeSelectionChanged(0);
            EmiViewModel emiViewModel = this.emiViewModel;
            emiViewModel.cardNumber = null;
            emiViewModel.setCardInfo(null);
            SavedInstruments savedInstruments = (SavedInstruments) obj;
            this.emiLayoutBinding.tvEnterCardNumber.setSelected(false);
            this.emiViewModel.setEmiSelectedSavedCard(savedInstruments);
            this.emiViewModel.setEmiDetails(getSavedCardBankData(savedInstruments));
            this.emiViewModel.buildPaymentIntent();
            this.emiViewModel.setCardInfo(this.emiViewModel.getEmiSelectedSavedCard().getCardDetails().getCardId() + "|| |");
            EmiViewModel emiViewModel2 = this.emiViewModel;
            emiViewModel2.isSavedCard = true;
            if (z10) {
                return;
            }
            emiViewModel2.callOfferApplyApi(emiViewModel2.buildPaymentOptionForSavedCardEmi(savedInstruments));
            return;
        }
        if (obj instanceof EmiListNewCardModel) {
            paymodeSelectionChanged(0);
            EmiListNewCardModel emiListNewCardModel = (EmiListNewCardModel) obj;
            EmiViewModel emiViewModel3 = this.emiViewModel;
            emiViewModel3.isSavedCard = false;
            emiViewModel3.setCardInfo("|" + emiListNewCardModel.getCardId() + "||");
            this.emiViewModel.setEmiSelectedNewCard(emiListNewCardModel);
            this.emiViewModel.setEmiDetails(emiListNewCardModel.getBankData());
            this.emiViewModel.buildPaymentIntent();
            if (z10) {
                return;
            }
            Dialog dialog = this.bankOffersProgressDialog;
            if (dialog != null) {
                dialog.dismiss();
                this.bankOffersProgressDialog = null;
            }
            Context context = this.context;
            this.bankOffersProgressDialog = DialogUtility.showProgressDialog(context, context.getString(R.string.pg_please_wait));
            EmiViewModel emiViewModel4 = this.emiViewModel;
            emiViewModel4.callOfferApplyApi(emiViewModel4.buildPaymentOptionForNewCardEmi(emiListNewCardModel));
        }
    }

    private void handleEmiBankSelection(BankData bankData, boolean z10, final Boolean bool) {
        EmiSavedCardListAdapter emiSavedCardListAdapter;
        this.emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_SELECT_CARD;
        if (bankData == null || !SDKConstants.ZEST_MONEY_CHANNEL_CODE.equalsIgnoreCase(bankData.getBankCode())) {
            this.emiViewModel.zestMoneyLayoutVisibility.set(8);
            this.emiViewModel.setZestMoneyTransaction(false);
            setProceedButtonVisibility(false);
            this.emiViewModel.callOfferDiscoveryApi(bankData, new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.GU39Hcg
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.eszJ2B0a.lambda$handleEmiBankSelection$8(bool, (Boolean) obj);
                }
            });
            if (!z10 || (emiSavedCardListAdapter = this.mEmiSavedCardListAdapter) == null) {
                return;
            }
            emiSavedCardListAdapter.anotherPaymodeSelected();
            return;
        }
        setProceedButtonVisibility(true);
        this.emiViewModel.setProceedBtnText(null);
        this.emiViewModel.updateProceedButtonState(true);
        this.emiViewModel.setZestMoneyTransaction(true);
        this.emiViewModel.visibilityEmiView.set(8);
        this.emiViewModel.visibilitySelectedPlan2.set(8);
        this.emiViewModel.zestMoneyLayoutVisibility.set(0);
        this.emiViewModel.invalidateNewCardSelection();
        this.emiViewModel.invalidateSavedCardSelection();
        setBottomSheetTitle(this.context.getString(R.string.pg_emi_confirm_plan));
        if (DirectPaymentBL.getInstance().getPaytmBaseView() != this) {
            DirectPaymentBL.getInstance().closeOpnedView();
            DirectPaymentBL.getInstance().setPaytmBaseView(this);
        }
        this.emiViewModel.setPaySecurelyText();
        com.paytm.utility.imagelib.VVpVRy.zPJpxWz(this.context).pIeOLUO0(bankData.getBankLogoUrl()).zPJpxWz(Integer.valueOf(R.drawable.ic_paytm_payments_bank)).oFBLnx7(this.emiLayoutBinding.ivBankIconZest);
        this.emiLayoutBinding.tvBankSelectedNameZest.setText(bankData.getBankNameRegional());
    }

    private void handleEmiChangeBankCardClick() {
        this.emiViewModel.changeBankCardClicked();
    }

    private void handleNewCardAdded() {
        if (this.emiViewModel.newCardValidate()) {
            this.emiViewModel.fetchCardDetails(new AnonymousClass10());
        } else {
            updateNewCardErrorUi(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getEmiView$0(CompoundButton compoundButton, boolean z10) {
        if (!z10) {
            setBottomSheetTitle(this.context.getString(R.string.pg_select_option_emi_offers));
            this.emiLayoutBinding.etCardNumber.clearFocus();
            return;
        }
        setBottomSheetTitle(this.context.getString(R.string.pg_select_option_emi_offers));
        this.emiViewModel.invalidateSavedCardSelection();
        EmiViewModel emiViewModel = this.emiViewModel;
        emiViewModel.cardNumber = null;
        emiViewModel.isSavedCard = false;
        emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_ADD_CARD;
        emiViewModel.visibilityAddAnotherCard.set(8);
        this.emiViewModel.visibilitySelectedPlan.set(8);
        this.emiViewModel.visibilityTnC.set(8);
        this.emiLayoutBinding.flAllListNbContainerEmi.removeAllViews();
        this.emiViewModel.visibilityContainer.set(0);
        this.emiLayoutBinding.newCardInputContainer.setVisibility(0);
        this.emiViewModel.setProceedBtnText(this.context.getString(R.string.pg_proceed_to_select_emi_plan));
        this.emiViewModel.updateProceedButtonState(false);
        setProceedButtonVisibility(true);
        ViewKeyboardUtils.showKeyboard(this.emiLayoutBinding.etCardNumber);
        if (!this.emiLayoutBinding.etCardNumber.hasFocus()) {
            this.emiLayoutBinding.etCardNumber.requestFocus();
        }
        paymodeSelectionChanged(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getEmiView$1(View view) {
        this.emiViewModel.zestMoneyLayoutVisibility.set(8);
        this.emiViewModel.setZestMoneyTransaction(false);
        this.emiViewModel.clearState();
        handleEmiChangeBankCardClick();
        openSelectBankActivity(this.mEmiBankList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getEmiView$2(View view, boolean z10) {
        if (z10) {
            return;
        }
        setProceedButtonVisibility(false);
        try {
            if (ViewKeyboardUtils.hideKeyboard((Activity) this.context)) {
                return;
            }
            ViewKeyboardUtils.hideKeyboard(this.emiLayoutBinding.emiView, this.context);
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getEmiView$3(View view) {
        setProceedButtonVisibility(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getEmiView$4(View view) {
        this.emiLayoutBinding.imgCardCross.setVisibility(8);
        this.emiLayoutBinding.etCardNumber.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEmiBankSelection$8(Boolean bool, Boolean bool2) {
        if (bool.booleanValue()) {
            EmiBankListFragment emiBankListFragment = this.banksFragment;
            if (emiBankListFragment != null) {
                emiBankListFragment.showProceedLoading(bool2.booleanValue());
                return;
            }
            return;
        }
        if (bool2.booleanValue()) {
            showProgressLoader();
        } else {
            hideProgressLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPlanSelected$9(Object obj, ResponseDataCarrier responseDataCarrier) {
        if (responseDataCarrier.getData() != null) {
            onPlanSelectedAfterApplyOffer(obj, (EmiDetailsModel) responseDataCarrier.getData());
        } else if (responseDataCarrier.errorMessage() != null) {
            Toast.makeText(this.context, responseDataCarrier.errorMessage(), 1).show();
        } else {
            Toast.makeText(this.context, "Something went wrong", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openAutoInstrument$5() {
        NestedScrollView nestedScrollView = this.mRootScrollView;
        if (nestedScrollView != null) {
            nestedScrollView.scrollTo(0, this.emiLayoutBinding.savedCardList.getTop());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$selectThisNewCard$7() {
        int bottom;
        View childAt = this.emiLayoutBinding.savedCardList.getChildAt(this.mEmiSavedCardListAdapter.getSelectedPosition());
        if (childAt == null || (bottom = childAt.getBottom()) <= 0) {
            return;
        }
        this.mRootScrollView.m7KrVcu(0, bottom);
    }

    private BankData mapEmiBank(String str, String str2, String str3, String str4, String str5, String str6) {
        return new BankData().setBankCode(str).setBankLogoUrl(str2).setBankName(str3).setBankNameToShow(str4).setCardType(str5).setType(str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBankSelectedAndUserEligible(BankData bankData, Boolean bool) {
        if (bankData == null) {
            this.isBankFlow = false;
            this.emiLayoutBinding.etCardNumber.setTag("");
            return;
        }
        this.emiViewModel.invalidateNewCardSelection();
        this.emiViewModel.invalidateSavedCardSelection();
        this.isBankFlow = true;
        clearEMIPrevState();
        handleEmiBankSelection(bankData, true, bool);
    }

    private void onPlanSelectedAfterApplyOffer(Object obj, EmiDetailsModel emiDetailsModel) {
        EmiListNewCardModel emiListNewCardModel;
        boolean z10;
        boolean zIsCvvRequired;
        this.emiViewModel.setInstantDiscount(emiDetailsModel.getBankOfferGratificationDiscountAmount());
        this.emiViewModel.setSelectedEmiPlan(emiDetailsModel);
        SavedInstruments savedInstruments = null;
        boolean z11 = true;
        if (obj instanceof SavedInstruments) {
            SavedInstruments savedInstruments2 = (SavedInstruments) obj;
            zIsCvvRequired = savedInstruments2.getCardDetails() != null ? savedInstruments2.getCardDetails().isCvvRequired() : true;
            this.emiViewModel.setEmiSelectedSavedCard(savedInstruments2);
            this.emiViewModel.setEmiDetails(getSavedCardBankData(savedInstruments2));
            savedInstruments = savedInstruments2;
            emiListNewCardModel = null;
        } else {
            if (!(obj instanceof EmiListNewCardModel)) {
                Toast.makeText(this.context, "No card is selected", 1).show();
                return;
            }
            emiListNewCardModel = (EmiListNewCardModel) obj;
            if (emiListNewCardModel.getFetchCardDetailsResponse() == null || emiListNewCardModel.getFetchCardDetailsResponse().getBody() == null || emiListNewCardModel.getFetchCardDetailsResponse().getBody().getCardDetails() == null || emiListNewCardModel.getFetchCardDetailsResponse().getBody().getCardDetails().getBinDetail() == null) {
                z10 = true;
            } else {
                z11 = Boolean.parseBoolean(emiListNewCardModel.getFetchCardDetailsResponse().getBody().getCardDetails().getBinDetail().getCvvRequired());
                z10 = Boolean.parseBoolean(emiListNewCardModel.getFetchCardDetailsResponse().getBody().getCardDetails().getBinDetail().getExpiryRequired());
            }
            this.emiViewModel.setEmiSelectedNewCard(emiListNewCardModel);
            this.emiViewModel.setEmiDetails(emiListNewCardModel.getBankData());
            boolean z12 = z10;
            zIsCvvRequired = z11;
            z11 = z12;
        }
        if (!zIsCvvRequired && (!(obj instanceof EmiListNewCardModel) || !z11)) {
            EmiViewModel emiViewModel = this.emiViewModel;
            emiViewModel.setPaymentIntents(emiViewModel.getPaymentIntent());
            this.emiViewModel.proceedToPay(new TransactionProcessor(this.context, getPaymentTransactionListener()));
        } else if (emiDetailsModel.isSubventionPlan()) {
            onEmiSubventionPlanSelected(savedInstruments, emiListNewCardModel, emiDetailsModel, zIsCvvRequired);
        } else {
            onStandardPlanSelected(savedInstruments, emiListNewCardModel, emiDetailsModel, zIsCvvRequired);
        }
    }

    private void onSavedCardSelected(int i10) {
        this.emiViewModel.getEmiSelectedSavedCard();
    }

    private void onStandardPlanSelected(SavedInstruments savedInstruments, EmiListNewCardModel emiListNewCardModel, EmiDetailsModel emiDetailsModel, boolean z10) {
        if ((savedInstruments != null || emiListNewCardModel != null) && emiDetailsModel != null) {
            updateSelectedViewV2(emiDetailsModel, false, savedInstruments, emiListNewCardModel, z10);
            return;
        }
        EmiViewModel emiViewModel = this.emiViewModel;
        if (emiViewModel.isSavedCard) {
            emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_SELECT_CARD;
        } else {
            emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_ADD_CARD;
        }
        if (emiDetailsModel == null) {
            emiViewModel.setProceedBtnText(this.context.getString(R.string.pg_select_emi_plan));
        }
        this.emiViewModel.updateProceedButtonState(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: openAllBankFragment, reason: merged with bridge method [inline-methods] */
    public void lambda$openSelectBankActivity$6(ArrayList<BankData> arrayList) {
        NetBankingProvidersFragment netBankingProvidersFragment = NetBankingProvidersFragment.getInstance(false, true, true, null);
        UvR31Td uvR31TdRtsRj = this.fragmentManager.rtsRj();
        uvR31TdRtsRj.oyaOvpOs(R.id.child_container, netBankingProvidersFragment);
        uvR31TdRtsRj.oZ7qYn(NetBankingProvidersFragment.class.getSimpleName());
        uvR31TdRtsRj.qLLw0g();
        netBankingProvidersFragment.setListener(this);
        netBankingProvidersFragment.setEmiListener(this);
        if (arrayList != null && arrayList.size() > 0) {
            netBankingProvidersFragment.setSubventionBankList(arrayList);
        }
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.EMI_BOTTOM_SHEET_BANKVIEW, ""));
        }
    }

    private void openInitialEMIScreenToChangePlan() {
        EmiViewModel emiViewModel;
        this.emiViewModel.visibilitySelectedPlan2.set(8);
        this.emiViewModel.visibilityEmiView.set(0);
        setProceedButtonVisibility(false);
        if (!this.isBankFlow || (emiViewModel = this.emiViewModel) == null || emiViewModel.getSelectedBankData() == null) {
            setBottomSheetTitle(this.context.getString(R.string.pg_select_option_emi_offers));
        } else {
            BankData selectedBankData = this.emiViewModel.getSelectedBankData();
            setBottomSheetTitle(this.context.getString(R.string.pg_enter_bank_card_details, TextUtils.isEmpty(selectedBankData.getBankNameToShow()) ? selectedBankData.getBankName() : selectedBankData.getBankNameToShow()));
        }
        if (this.isBankFlow) {
            openAutoInstrument(false);
        } else if (this.mEmiSavedCardListAdapter != null) {
            try {
                this.emiLayoutBinding.savedCardList.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.5
                    @Override // java.lang.Runnable
                    public void run() {
                        int top;
                        View childAt = EmiView.this.emiLayoutBinding.savedCardList.getChildAt(EmiView.this.mEmiSavedCardListAdapter.getSelectedPosition());
                        if (childAt == null || (top = (childAt.getTop() + childAt.getBottom()) / 2) <= 0) {
                            return;
                        }
                        EmiView.this.mRootScrollView.m7KrVcu(0, top);
                    }
                }, 500L);
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
    }

    private void openItemBreakupListFragment(EmiDetailsModel emiDetailsModel) {
        openItemBreakupListFragment(emiDetailsModel, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void paymodeSelectionChanged(int i10) {
        if (i10 == 0) {
            this.emiLayoutBinding.tvEnterCardNumber.setChecked(false);
            this.emiViewModel.invalidateBankSelection();
            EmiBankListFragment emiBankListFragment = this.banksFragment;
            if (emiBankListFragment != null) {
                emiBankListFragment.deselectSelectedBank();
            }
            setProceedButtonVisibility(false);
            return;
        }
        if (i10 == 1) {
            EmiSavedCardListAdapter emiSavedCardListAdapter = this.mEmiSavedCardListAdapter;
            if (emiSavedCardListAdapter != null) {
                emiSavedCardListAdapter.anotherPaymodeSelected();
            }
            this.emiLayoutBinding.tvEnterCardNumber.setChecked(false);
            this.emiViewModel.newCardNumberText.set("");
            return;
        }
        if (i10 != 2) {
            return;
        }
        if ("BANK_FLOW".equals(this.emiLayoutBinding.etCardNumber.getTag())) {
            EmiSavedCardListAdapter emiSavedCardListAdapter2 = this.mEmiSavedCardListAdapter;
            if (emiSavedCardListAdapter2 != null) {
                emiSavedCardListAdapter2.anotherPaymodeSelected();
                return;
            }
            return;
        }
        EmiSavedCardListAdapter emiSavedCardListAdapter3 = this.mEmiSavedCardListAdapter;
        if (emiSavedCardListAdapter3 != null) {
            emiSavedCardListAdapter3.anotherPaymodeSelected();
        }
        this.emiViewModel.invalidateBankSelection();
        EmiBankListFragment emiBankListFragment2 = this.banksFragment;
        if (emiBankListFragment2 != null) {
            emiBankListFragment2.deselectSelectedBank();
        }
    }

    private void prepareInitialScreen() {
        EmiViewModel emiViewModel = this.emiViewModel;
        emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_SELECT_CARD;
        emiViewModel.visibilityContainer.set(8);
        this.emiViewModel.visibilityEmiView.set(0);
        this.emiViewModel.zestMoneyLayoutVisibility.set(8);
        setProceedButtonVisibility(false);
        if (DirectPaymentBL.getInstance().isPaytmWalletChecked() && (this.emiViewModel.isHybridDisabled() || this.emiViewModel.isEmiHybridDisabled())) {
            showHybridEmiErrorMessage();
            disableWallet();
        } else if (DirectPaymentBL.getInstance().isPaytmWalletChecked() && SDKConstants.BAJAJ_FINSERVER_CHANNEL_CODE.equalsIgnoreCase(this.emiViewModel.getEmiChannelCode())) {
            showHybridEmiErrorMessage();
            disableWallet();
        }
        addBankListFragment();
        showEmiAvailableSavedCards(false, false, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottomSheetTitle(String str) {
        ((GridBottomSheetViewModel) this.mImplViewModel).setTitleText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEmiAvailableSavedCards(boolean z10, boolean z11, Boolean bool) {
        int size;
        boolean zBooleanValue;
        if (z10 && TextUtils.isEmpty(this.emiViewModel.getEmiChannelCode())) {
            return;
        }
        ArrayList<SavedInstruments> savedInstruments = null;
        DirectPaymentBL.getInstance().setLastSelectedEmiSavedView(null);
        LinkedList linkedList = new LinkedList();
        if (DirectPaymentBL.getInstance().isWalletAmountSufficientToPay()) {
            savedInstruments = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getMerchantPayOption().getSavedInstruments();
        } else if ("ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getSelectedPaymentMode())) {
            CJPayMethodResponse cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse.getBody() != null && cjPayMethodResponse.getBody().getAddMoneyPayOption() != null && cjPayMethodResponse.getBody().getAddMoneyPayOption().getSavedInstruments() != null) {
                savedInstruments = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getAddMoneyPayOption().getSavedInstruments();
            }
        } else {
            CJPayMethodResponse cjPayMethodResponse2 = DirectPaymentBL.getInstance().getCjPayMethodResponse();
            if (cjPayMethodResponse2.getBody() != null && cjPayMethodResponse2.getBody().getMerchantPayOption() != null && cjPayMethodResponse2.getBody().getMerchantPayOption().getSavedInstruments() != null) {
                savedInstruments = DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getMerchantPayOption().getSavedInstruments();
            }
        }
        new Instruments();
        ArrayList arrayList = new ArrayList();
        if (savedInstruments != null) {
            size = 0;
            for (int i10 = 0; i10 < savedInstruments.size(); i10++) {
                try {
                    if (this.isBankFlow) {
                        if (this.emiViewModel.getEmiChannelCode().equalsIgnoreCase(savedInstruments.get(i10).getIssuingBank()) && this.emiViewModel.getSelectedBankData() != null && this.emiViewModel.getSelectedBankData().getCardType().equalsIgnoreCase(savedInstruments.get(i10).getCardDetails().getCardType()) && savedInstruments.get(i10).isEmiAvailable()) {
                            arrayList.add(savedInstruments.get(i10));
                            size++;
                        }
                    } else if (savedInstruments.get(i10).isEmiAvailable()) {
                        arrayList.add(savedInstruments.get(i10));
                        size++;
                    }
                } catch (Exception e10) {
                    LogUtility.e("EMI_VIEW", "Exception while adding emi enabled saved card in list in emi view");
                    LogUtility.printStackTrace(TAG, e10);
                }
            }
        } else {
            size = 0;
        }
        List<EmiListNewCardModel> list = this.newCardList;
        if (list != null && list.size() > 0) {
            try {
                if (this.isBankFlow) {
                    for (EmiListNewCardModel emiListNewCardModel : this.newCardList) {
                        if (this.emiViewModel.getEmiChannelCode().equalsIgnoreCase(emiListNewCardModel.getBankData().getBankCode())) {
                            linkedList.add(emiListNewCardModel);
                            size++;
                        }
                    }
                } else {
                    linkedList.addAll(this.newCardList);
                    size += this.newCardList.size();
                }
            } catch (Exception e11) {
                LogUtility.printStackTrace(TAG, e11);
            }
        }
        if (size != 0 || this.isBankFlow) {
            SavedInstruments savedInstruments2 = this.savedCardFromSavedCardView;
            if (savedInstruments2 == null || !arrayList.contains(savedInstruments2)) {
                zBooleanValue = false;
            } else {
                arrayList.remove(this.savedCardFromSavedCardView);
                arrayList.add(0, this.savedCardFromSavedCardView);
                this.emiViewModel.visibilitySavedCardListContainer.set(0);
                zBooleanValue = bool != null ? bool.booleanValue() : true;
            }
            EmiSavedCardListAdapter emiSavedCardListAdapter = this.mEmiSavedCardListAdapter;
            if (emiSavedCardListAdapter != null) {
                emiSavedCardListAdapter.setPreSelectFirstCard(zBooleanValue);
                this.mEmiSavedCardListAdapter.setSavedCardsList(arrayList, linkedList, z11);
                this.emiViewModel.visibilitySavedCardListContainer.set(0);
                this.emiViewModel.visibilityTnC.set(0);
                this.emiViewModel.visibilityAddAnotherCard.set(0);
            }
            if (arrayList.size() == 0 && linkedList.size() == 0) {
                this.emiViewModel.visibilitySavedCardListContainer.set(8);
            }
        } else {
            this.emiViewModel.visibilitySavedCardListContainer.set(8);
        }
        this.emiViewModel.visibilityEmiView.set(0);
    }

    private void showHybridEmiErrorMessage() {
        String string;
        String string2;
        String emiChannelName = this.emiViewModel.getEmiChannelName();
        if (TextUtils.isEmpty(emiChannelName)) {
            string = this.context.getString(R.string.pg_native_paytm_wallet_channel_error, "EMI");
            string2 = "";
        } else {
            string2 = this.context.getString(R.string.pg_native_channel_selected, emiChannelName);
            string = this.context.getString(R.string.pg_native_paytm_wallet_channel_error, emiChannelName);
        }
        ViewKeyboardUtils.showErrorInSnackBar(this.context, string2, string, true);
    }

    private void takeCardNumberInputForSelectedBank() {
        this.emiLayoutBinding.imgCardCross.performClick();
        this.emiLayoutBinding.etCardNumber.setTag("BANK_FLOW");
        this.emiLayoutBinding.containerBankList.setVisibility(8);
        this.emiViewModel.visibilitySavedCardListContainer.set(8);
        this.emiLayoutBinding.newCardInputContainer.requestFocus();
        this.emiLayoutBinding.etCardNumber.requestFocus();
    }

    private void updateSelectedViewV2(EmiDetailsModel emiDetailsModel, boolean z10, SavedInstruments savedInstruments, EmiListNewCardModel emiListNewCardModel, boolean z11) {
        if (emiDetailsModel == null) {
            Toast.makeText(this.context, "No Plan selected", 1).show();
            return;
        }
        onProgressStop();
        this.emiViewModel.visibilityEmiView.set(8);
        if (savedInstruments != null) {
            addFragment(EmiFlowCardPaymentFragment.INSTANCE.getInstanceForSavedCard(savedInstruments, emiDetailsModel, this.emiViewModel, this.mImplViewModel, this), EmiFlowCardPaymentFragment.class.getSimpleName());
        } else if (emiListNewCardModel != null) {
            addFragment(EmiFlowCardPaymentFragment.INSTANCE.getInstanceForNewCard(emiListNewCardModel, emiDetailsModel, this.emiViewModel, this.mImplViewModel, this), EmiFlowCardPaymentFragment.class.getSimpleName());
        }
    }

    public void addFragment(Fragment fragment, String str) {
        UvR31Td uvR31TdRtsRj = this.fragmentManager.rtsRj();
        uvR31TdRtsRj.sMxPLer(R.anim.enter_from_right, R.anim.exit_to_right);
        uvR31TdRtsRj.oyaOvpOs(R.id.child_container, fragment);
        uvR31TdRtsRj.oZ7qYn(str);
        uvR31TdRtsRj.qLLw0g();
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void addFragmentEmibankFlow(Fragment fragment, String str) {
        addFragment(fragment, str);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void changeCardUi(boolean z10) {
        updateNewCardErrorUi(z10);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public int checkIfCardIsAlreadyAddedAsNewCard(String str) {
        EmiSavedCardListAdapter emiSavedCardListAdapter = this.mEmiSavedCardListAdapter;
        if (emiSavedCardListAdapter != null) {
            return emiSavedCardListAdapter.checkIfCardIsAddedAsNewCard(str);
        }
        return -1;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        this.emiViewModel.deselectView();
        setSelected(false);
        DirectPaymentBL.getInstance().setLastSelectedEmiSavedView(null);
        clearEMIPrevState();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        this.emiViewModel.updateProceedButtonState(true);
    }

    public void editTextSpeechAccessibility(final String str) {
        B7egvu.iQPti(this.emiLayoutBinding.etCardNumber, new androidx.core.view.MY3jR() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.7
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
                lksRT6.fDw2PHn(str.replaceAll(".(?!$)", "$0 "));
                ViewKeyboardUtils.setEditTextMaxLength((EditText) view, 30);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        this.emiViewModel.updateProceedButtonState(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.FetchConvenienceFeeForNoCvvCardCallback
    public void fetchConvenienceFee(double d10, final Object obj, UnifiedOfferBody unifiedOfferBody, final String str) {
        this.mEmiSavedCardListAdapter.startConvFeeLoading(obj, str);
        this.emiViewModel.fetchConvenienceFee(d10, unifiedOfferBody, new ConvenienceFeeFetchListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.12
            @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener
            public void onConvenienceFeeError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
                if (EmiView.this.mEmiSavedCardListAdapter != null) {
                    EmiView.this.mEmiSavedCardListAdapter.errorFetchingConvFee(obj, str, true);
                    EmiView.this.mEmiSavedCardListAdapter.stopConvFeeLoading(obj, str);
                }
            }

            @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener
            public void onConvenienceFeeFetched(double d11) {
                if (EmiView.this.mEmiSavedCardListAdapter != null) {
                    EmiView.this.mEmiSavedCardListAdapter.setConvenienceFee(obj, str, d11);
                    EmiView.this.mEmiSavedCardListAdapter.stopConvFeeLoading(obj, str);
                }
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public String getBin6() {
        if (this.emiViewModel.getEmiSelectedSavedCard() != null && this.emiViewModel.getEmiSelectedSavedCard().getCardDetails() != null && this.emiViewModel.getEmiSelectedSavedCard().getCardDetails().getBin() != null) {
            return this.emiViewModel.getEmiSelectedSavedCard().getCardDetails().getBin();
        }
        if (CardEmiUtils.hasAValidBin(this.emiViewModel.getEmiSelectedNewCard())) {
            return this.emiViewModel.getEmiSelectedNewCard().getBinResponse().getBody().getBinDetail().getBin();
        }
        if (TextUtils.isEmpty(this.emiViewModel.cardNumber)) {
            return "";
        }
        EmiViewModel emiViewModel = this.emiViewModel;
        return emiViewModel.getCardDetail(emiViewModel.cardNumber).getFirstSixDigit();
    }

    public PaytmBaseView getEmiView() {
        this.emiLayoutBinding = (EmiLayoutBinding) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(this.context), R.layout.emi_layout, null, false);
        setGetFocus(false);
        EmiViewModel emiViewModel = new EmiViewModel(this.context, this);
        this.emiViewModel = emiViewModel;
        this.emiLayoutBinding.setEmiViewModel(emiViewModel);
        this.view = this.emiLayoutBinding.getRoot();
        this.platformFee = this.emiViewModel.getUpdatedPlatformFee();
        this.emiLayoutBinding.tvEnterCardNumber.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.Lx1jI
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.lambda$getEmiView$0(compoundButton, z10);
            }
        });
        this.emiLayoutBinding.tvChangeBankZest.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$getEmiView$1(view);
            }
        });
        this.emiLayoutBinding.etCardNumber.addTextChangedListener(new TextWatcher() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                EmiView.this.editTextSpeechAccessibility(editable.toString());
                EmiView.this.updateNewCardErrorUi(false);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                if (charSequence.toString().length() > 0) {
                    EmiView.this.emiLayoutBinding.imgCardCross.setVisibility(0);
                    if (ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
                        EmiView.this.emiLayoutBinding.tvConvFeeApplyLabelNewCard.setVisibility(0);
                        return;
                    }
                    return;
                }
                EmiView.this.emiLayoutBinding.imgCardCross.setVisibility(8);
                if (EmiView.this.emiLayoutBinding.tvConvFeeApplyLabelNewCard.getVisibility() == 0) {
                    EmiView.this.emiLayoutBinding.tvConvFeeApplyLabelNewCard.setVisibility(8);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        });
        this.emiLayoutBinding.etCardNumber.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.VVpVRy
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                this.njNibPNp.lambda$getEmiView$2(view, z10);
            }
        });
        this.emiLayoutBinding.etCardNumber.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (1 != motionEvent.getAction() || EmiView.this.emiLayoutBinding.tvEnterCardNumber.isChecked()) {
                    return false;
                }
                EmiView.this.emiLayoutBinding.tvEnterCardNumber.setChecked(true);
                return false;
            }
        });
        this.emiLayoutBinding.etCardNumber.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$getEmiView$3(view);
            }
        });
        this.emiLayoutBinding.imgCardCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.lambda$getEmiView$4(view);
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SavedCardView.SAVED_CARD_SELECTED);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).eLbhX59K(this.receiver, intentFilter);
        this.mEmiSavedCardListAdapter = new EmiSavedCardListAdapter(new EmiSavedCardListAdapter.CardSelectionChangeListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.4
            /* JADX WARN: Code duplicated, block: B:14:0x004e  */
            /* JADX WARN: Code duplicated, block: B:20:0x0082  */
            @Override // net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter.CardSelectionChangeListener
            public void onCardSelected(final Object obj, final int i10, final boolean z10) {
                String bankCode;
                String bankNameRegional;
                boolean z11 = true;
                if (obj instanceof SavedInstruments) {
                    SavedInstruments savedInstruments = (SavedInstruments) obj;
                    if ("DEBIT_CARD".equalsIgnoreCase(savedInstruments.getCardDetails().getCardType())) {
                        bankCode = savedInstruments.getIssuingBank();
                        bankNameRegional = savedInstruments.getBankNameRegional();
                    } else {
                        bankCode = null;
                        bankNameRegional = null;
                        z11 = false;
                    }
                } else if (obj instanceof EmiListNewCardModel) {
                    EmiListNewCardModel emiListNewCardModel = (EmiListNewCardModel) obj;
                    if (emiListNewCardModel.getCardDetails() == null || !"DEBIT_CARD".equalsIgnoreCase(emiListNewCardModel.getCardDetails().getCardType())) {
                        bankCode = null;
                        bankNameRegional = null;
                        z11 = false;
                    } else {
                        bankCode = emiListNewCardModel.getBankData().getBankCode();
                        bankNameRegional = emiListNewCardModel.getBankData().getBankNameRegional();
                    }
                } else {
                    bankCode = null;
                    bankNameRegional = null;
                    z11 = false;
                }
                if (!z11 || bankCode == null) {
                    EmiView.this.handleCardSelection(obj, i10, z10);
                } else {
                    DcEmiMobileNumberEligibilityCheckFragment.Companion companion = DcEmiMobileNumberEligibilityCheckFragment.INSTANCE;
                    if (companion.checkUserEligibilityFromCachedData(bankCode)) {
                        EmiView.this.handleCardSelection(obj, i10, z10);
                    } else {
                        companion.newInstance(bankCode, bankNameRegional, EmiView.this.getTotalPayableAmountBeforeAnyPlanSelection(), new DcEmiMobileEligibilityCheckCallback() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.4.1
                            @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                            public void onNumberIsEligible(String str, androidx.fragment.app.VVpVRy vVpVRy) {
                                vVpVRy.dismiss();
                                EmiView.this.handleCardSelection(obj, i10, z10);
                            }

                            @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                            public void onNumberIsNotEligible(String str, androidx.fragment.app.VVpVRy vVpVRy) {
                            }
                        }).show(((AppCompatActivity) ((PaytmBaseView) EmiView.this).context).getSupportFragmentManager(), DcEmiMobileNumberEligibilityCheckFragment.class.getSimpleName());
                    }
                }
                EmiView.this.setProceedButtonVisibility(false);
            }

            @Override // net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter.CardSelectionChangeListener
            public void onPayModeSelectionChanged() {
                EmiView.this.paymodeSelectionChanged(0);
            }
        }, this, this, this);
        this.emiLayoutBinding.savedCardList.setHasFixedSize(false);
        this.emiLayoutBinding.savedCardList.setLayoutManager(new LinearLayoutManager(this.context));
        this.emiLayoutBinding.savedCardList.setAdapter(this.mEmiSavedCardListAdapter);
        HashSet hashSet = new HashSet();
        List<EmiSubventionBanks> emiBanks = ExtensionsKt.getEmiBanks(DirectPaymentBL.getInstance().getCjPayMethodResponse());
        if (emiBanks == null || emiBanks.size() <= 0) {
            this.mEmiBankList.addAll(getEmiBankListFromPayOption(PayMethodType.EMI));
            this.mEmiBankList.addAll(getEmiBankListFromPayOption(PayMethodType.EMI_CARDLESS));
            return this;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (EmiSubventionBanks emiSubventionBanks : emiBanks) {
            for (BankDetail bankDetail : emiSubventionBanks.getBankDetails()) {
                try {
                    String bankName = bankDetail.getBankName() + " " + bankDetail.getCardType().getCardLabel();
                    if (Objects.equals(bankDetail.getCardType().getCardType(), SDKConstants.NBFC)) {
                        bankName = bankDetail.getBankName();
                    }
                    try {
                        BankData bankDataMapEmiBank = mapEmiBank(bankDetail.getBankCode(), bankDetail.getBankLogoUrl(), bankDetail.getBankName(), bankName, bankDetail.getCardType().getCardType(), emiSubventionBanks.getType());
                        if (!hashSet.contains(emiSubventionBanks.getType())) {
                            bankDataMapEmiBank.setTitle();
                            hashSet.add(emiSubventionBanks.getType());
                        }
                        if (SDKConstants.SUBVENTION.equalsIgnoreCase(emiSubventionBanks.getType())) {
                            arrayList.add(bankDataMapEmiBank);
                        } else if (RMYshdd.uuvkRtawVIQs.equalsIgnoreCase(emiSubventionBanks.getType())) {
                            arrayList2.add(bankDataMapEmiBank);
                        }
                    } catch (Exception e10) {
                        e = e10;
                        LogUtility.e(TAG, Kuh1mAB7.eszJ2B0a(e));
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
        }
        this.mEmiBankList.addAll(arrayList);
        this.mEmiBankList.addAll(arrayList2);
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public String getSavedCardType() {
        return this.emiViewModel.getEmiSelectedSavedCard() != null ? this.emiViewModel.getEmiSelectedSavedCard().getChannelCode() : "";
    }

    public final void hideLoader() {
        WeakReference<ProgressDialog> weakReference = this.mProgressDialog;
        if (weakReference == null || weakReference.get() == null || !this.mProgressDialog.get().isShowing() || getContext() == null) {
            return;
        }
        try {
            this.mProgressDialog.get().dismiss();
            this.mProgressDialog = null;
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void hideLoaderEmiBankFlow() {
        hideLoader();
        this.emiProceedButtonProgressBarController.postValue(Boolean.FALSE);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void hidePaymentsLoader() {
        onProgressStop();
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void hideProgressLoader() {
        hideLoader();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public boolean isEmiHybridDisabled() {
        return this.emiViewModel.isEmiHybridDisabled();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public boolean isHybridDisabled() {
        return this.emiViewModel.isHybridDisabled();
    }

    public boolean isTenureSelected() {
        return this.emiViewModel.getSelectedEmiPlan() != null;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onActivityResult(int i10, int i11, Intent intent) {
        PaytmSDKRequestClient.ApiResponseError apiResponseError;
        super.onActivityResult(i10, i11, intent);
        if (i11 != 0 || intent == null || (apiResponseError = (PaytmSDKRequestClient.ApiResponseError) intent.getSerializableExtra(EMIConstants.AUTH_ERROR)) == null) {
            return;
        }
        SDKUtility.handleVerticalError(apiResponseError, this.context);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onBankOffersFetched(UnifiedOfferBody unifiedOfferBody) {
        int positionOf;
        Dialog dialog = this.bankOffersProgressDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.bankOffersProgressDialog = null;
        }
        if (this.mEmiSavedCardListAdapter != null) {
            SavedInstruments emiSelectedSavedCard = this.emiViewModel.getEmiSelectedSavedCard();
            EmiListNewCardModel emiSelectedNewCard = this.emiViewModel.getEmiSelectedNewCard();
            if (emiSelectedSavedCard != null) {
                positionOf = this.mEmiSavedCardListAdapter.getPositionOf(emiSelectedSavedCard);
            } else {
                positionOf = emiSelectedNewCard != null ? this.mEmiSavedCardListAdapter.getPositionOf(emiSelectedNewCard) : -1;
            }
            if (positionOf != -1) {
                this.mEmiSavedCardListAdapter.updateEmiPlansListOfSelectedCard(positionOf, Mapper.INSTANCE.map(unifiedOfferBody, false), this.emiViewModel.getPaymentIntent());
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EMIBankSelectionListener
    public void onBankSelected(final BankData bankData, final Boolean bool) {
        if (bankData != null && "DEBIT_CARD".equalsIgnoreCase(bankData.getCardType())) {
            DcEmiMobileNumberEligibilityCheckFragment.Companion companion = DcEmiMobileNumberEligibilityCheckFragment.INSTANCE;
            if (!companion.checkUserEligibilityFromCachedData(bankData.getBankCode())) {
                companion.newInstance(bankData.getBankCode(), bankData.getBankNameRegional(), getTotalPayableAmountBeforeAnyPlanSelection(), new DcEmiMobileEligibilityCheckCallback() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.8
                    @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                    public void onNumberIsEligible(String str, androidx.fragment.app.VVpVRy vVpVRy) {
                        vVpVRy.dismiss();
                        EmiView.this.onBankSelectedAndUserEligible(bankData, bool);
                    }

                    @Override // net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners.DcEmiMobileEligibilityCheckCallback
                    public void onNumberIsNotEligible(String str, androidx.fragment.app.VVpVRy vVpVRy) {
                    }
                }).show(((AppCompatActivity) this.context).getSupportFragmentManager(), DcEmiMobileNumberEligibilityCheckFragment.class.getSimpleName());
                return;
            }
        }
        onBankSelectedAndUserEligible(bankData, bool);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onConvenienceFeeFetchError() {
        Dialog dialog = this.bankOffersProgressDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.bankOffersProgressDialog = null;
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onConvenienceFeeFetched() {
        Dialog dialog = this.bankOffersProgressDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.bankOffersProgressDialog = null;
        }
        Runnable runnable = this.afterConvFeeFetchRun;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void onCrossClicked() {
        FragmentManager fragmentManager = this.fragmentManager;
        int i10 = R.id.child_container;
        Fragment fragmentYRhi0ouT = fragmentManager.yRhi0ouT(i10);
        if (!(fragmentYRhi0ouT instanceof EmiTenureListAsBankSelectionFragment) && !(fragmentYRhi0ouT instanceof EmiFlowCardPaymentFragment) && !(fragmentYRhi0ouT instanceof BankFlowEmiSavedCardListFragment) && !(fragmentYRhi0ouT instanceof NetBankingProvidersFragment) && !(fragmentYRhi0ouT instanceof EmiItemWiseSubventionDetailsFragment)) {
            closeBottomSheet();
            return;
        }
        this.fragmentManager.k3b39g5();
        if (this.fragmentManager.yRhi0ouT(i10) != null) {
            this.emiViewModel.visibilityEmiView.set(8);
            showProceedButton(false, false);
        } else {
            onViewSelected();
            this.emiViewModel.visibilityEmiView.set(0);
            showProceedButton(false, false);
            setBottomSheetTitle(this.context.getString(R.string.pg_select_option_emi_offers));
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        this.emiViewModel.clearChargesAndOffer();
        ApiSession.getInstance().setPaymentOffer(this.emiViewModel.buildPaymentOption(), null);
        this.emiViewModel.setProceedBtnText(null);
        EmiViewModel emiViewModel = this.emiViewModel;
        emiViewModel.multiEmiNetAmount = null;
        emiViewModel.updateProceedButtonState(false);
        ApiSession.getInstance().invalidateSubventionCache();
        DirectPaymentBL.getInstance().setInitialSavedCardForEmi(null);
        Context context = this.context;
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).osx7Pl0E(this.receiver);
        }
        super.onDestroy();
    }

    public void onEmiSubventionPlanSelected(SavedInstruments savedInstruments, EmiListNewCardModel emiListNewCardModel, EmiDetailsModel emiDetailsModel, boolean z10) {
        if (emiDetailsModel == null) {
            EmiViewModel emiViewModel = this.emiViewModel;
            if (emiViewModel.isSavedCard) {
                emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_SELECT_CARD;
                return;
            } else {
                emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_ADD_CARD;
                return;
            }
        }
        String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(emiDetailsModel.getPayableAmount());
        this.emiViewModel.setCurrentEmiPlanId(emiDetailsModel.getPlanId());
        this.emiViewModel.setPaySecurelyText(strPriceWithDecimal);
        this.emiViewModel.setPaySecurelyText();
        AmountFormatUtils.priceWithDecimal(emiDetailsModel.getEffectiveAmount().doubleValue());
        updateSelectedViewV2(emiDetailsModel, emiDetailsModel.isSubventionPlan(), savedInstruments, emiListNewCardModel, z10);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void onErrorOccurred(String str) {
        Context context = this.context;
        if (TextUtils.isEmpty(str)) {
            str = this.context.getString(R.string.pg_promo_something_went_wrong);
        }
        DialogUtility.showDialog(context, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.HicDZW
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator
    public void onItemBreakupInfoClicked(EmiDetailsModel emiDetailsModel) {
        openItemBreakupListFragment(emiDetailsModel);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onOfferApplyResponseFetched(ResponseDataCarrier<List<EmiDetailsModel>> responseDataCarrier) {
        int positionOf;
        Dialog dialog = this.bankOffersProgressDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.bankOffersProgressDialog = null;
        }
        if (responseDataCarrier.hasError() || responseDataCarrier.getData() == null) {
            onErrorOccurred(responseDataCarrier.errorMessage());
            return;
        }
        if (this.mEmiSavedCardListAdapter != null) {
            SavedInstruments emiSelectedSavedCard = this.emiViewModel.getEmiSelectedSavedCard();
            EmiListNewCardModel emiSelectedNewCard = this.emiViewModel.getEmiSelectedNewCard();
            if (emiSelectedSavedCard != null) {
                positionOf = this.mEmiSavedCardListAdapter.getPositionOf(emiSelectedSavedCard);
            } else {
                positionOf = emiSelectedNewCard != null ? this.mEmiSavedCardListAdapter.getPositionOf(emiSelectedNewCard) : -1;
            }
            if (positionOf != -1) {
                this.mEmiSavedCardListAdapter.updateEmiPlansListOfSelectedCard(positionOf, responseDataCarrier.getData(), this.emiViewModel.getPaymentIntent());
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onOfferDiscoveryResponseFetched(BankData bankData, ResponseDataCarrier<List<EmiDetailsModel>> responseDataCarrier) {
        if (responseDataCarrier.hasError() || responseDataCarrier.getData() == null) {
            if (responseDataCarrier.isErrorHandled()) {
                return;
            }
            onErrorOccurred(responseDataCarrier.errorMessage());
        } else {
            if (responseDataCarrier.getData().isEmpty()) {
                return;
            }
            showBankWiseTenureBottomSheet(bankData, bankData.getBankNameToShow(), responseDataCarrier.getData());
        }
    }

    @Override // net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister
    public void onPlanSelected(final Object obj, EmiDetailsModel emiDetailsModel) {
        Tenure tenure = emiDetailsModel.getTenureDetails() != null ? emiDetailsModel.getTenureDetails().getTenure() : null;
        this.emiViewModel.callOfferApplyApiWithSelectedOffer(obj instanceof SavedInstruments ? this.emiViewModel.buildPaymentOptionForSelectedTenure((SavedInstruments) obj, tenure) : this.emiViewModel.buildPaymentOptionForSelectedTenure((EmiListNewCardModel) obj, tenure), emiDetailsModel, new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.N1vNRFSd
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                this.eszJ2B0a.lambda$onPlanSelected$9(obj, (ResponseDataCarrier) obj2);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        Fragment fragmentYRhi0ouT = this.fragmentManager.yRhi0ouT(R.id.child_container);
        if ((fragmentYRhi0ouT instanceof BankFlowEmiSavedCardListFragment) || (fragmentYRhi0ouT instanceof EmiFlowCardPaymentFragment)) {
            return;
        }
        if (this.emiViewModel.getZestMoneyTransaction()) {
            this.emiViewModel.proceedToPay(proceedButtonInfo.getTransactionProcessor());
        } else if (this.emiLayoutBinding.tvEnterCardNumber.isChecked()) {
            handleNewCardAdded();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStart() {
        if (this.mEmiSavedCardListAdapter != null) {
            SavedInstruments emiSelectedSavedCard = this.emiViewModel.getEmiSelectedSavedCard();
            EmiListNewCardModel emiSelectedNewCard = this.emiViewModel.getEmiSelectedNewCard();
            if (emiSelectedSavedCard != null) {
                this.mEmiSavedCardListAdapter.startButtonLoading(emiSelectedSavedCard);
            } else if (emiSelectedNewCard != null) {
                this.mEmiSavedCardListAdapter.startButtonLoading(emiSelectedNewCard);
            }
        }
        this.emiProceedButtonProgressBarController.postValue(Boolean.TRUE);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.common.listeners.TransactionListener
    public void onProgressStop() {
        if (this.mEmiSavedCardListAdapter != null) {
            SavedInstruments emiSelectedSavedCard = this.emiViewModel.getEmiSelectedSavedCard();
            EmiListNewCardModel emiSelectedNewCard = this.emiViewModel.getEmiSelectedNewCard();
            if (emiSelectedSavedCard != null) {
                this.mEmiSavedCardListAdapter.stopButtonLoading(emiSelectedSavedCard);
            } else if (emiSelectedNewCard != null) {
                this.mEmiSavedCardListAdapter.stopButtonLoading(emiSelectedNewCard);
            }
        }
        this.emiProceedButtonProgressBarController.postValue(Boolean.FALSE);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onTenureFailure(String str, String str2) {
        Toast.makeText(this.context, str + ": " + str2, 1).show();
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onViewSelected() {
        if (DirectPaymentBL.getInstance().isPaytmWalletChecked() && (this.emiViewModel.isHybridDisabled() || this.emiViewModel.isEmiHybridDisabled())) {
            showHybridEmiErrorMessage();
            disableWallet();
        }
        DirectPaymentBL.getInstance().closeOpnedView();
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean z10) {
        this.savedCardFromSavedCardView = DirectPaymentBL.getInstance().getInitialSavedCardForEmi();
        this.emiViewModel.emiClicked();
        PaytmBaseView.isOnceClicked = true;
        setSelected(true);
        prepareInitialScreen();
        setBottomSheetTitle(this.context.getString(R.string.pg_select_option_emi_offers));
        if (this.savedCardFromSavedCardView == null || !z10) {
            this.emiLayoutBinding.tvEnterCardNumber.setChecked(true);
            this.emiLayoutBinding.tvEnterCardNumber.setSelected(true);
            ViewKeyboardUtils.showKeyboard(this.emiLayoutBinding.etCardNumber);
            setProceedButtonVisibility(true);
        } else {
            setProceedButtonVisibility(false);
        }
        if (this.savedCardFromSavedCardView == null || !z10) {
            return;
        }
        new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$openAutoInstrument$5();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.OpenItemBreakupBottomSheetListener
    public void openItemInfoBottomSheet(EmiDetailsModel emiDetailsModel, boolean z10, boolean z11) {
        openItemBreakupListFragment(emiDetailsModel, z10, z11);
    }

    public void openSelectBankActivity(final ArrayList<BankData> arrayList) {
        if (arrayList.size() > 0) {
            setProceedButtonVisibility(false);
        }
        setBottomSheetTitle(this.context.getString(R.string.pg_emi_title));
        this.emiLayoutBinding.etCardNumber.clearFocus();
        this.emiViewModel.visibilityEmiView.set(8);
        EmiViewModel emiViewModel = this.emiViewModel;
        emiViewModel.currentEMIViewSate = EmiViewModel.EmiViewState.VIEW_SELECT_BANK;
        emiViewModel.updateProceedButtonState(false);
        if (arrayList.size() > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$openSelectBankActivity$6(arrayList);
                }
            }, 200L);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void popBackStack() {
        onCrossClicked();
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void proceedForPayment(SavedInstruments savedInstruments, EmiDetailsModel emiDetailsModel) {
        this.emiViewModel.setEmiSelectedSavedCard(savedInstruments);
        this.emiViewModel.setSelectedEmiPlan(emiDetailsModel);
        proceedForPayment();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        this.emiViewModel.refreshLayout();
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void selectThisNewCard(int i10) {
        EmiSavedCardListAdapter emiSavedCardListAdapter = this.mEmiSavedCardListAdapter;
        if (emiSavedCardListAdapter != null) {
            emiSavedCardListAdapter.onItemSelected(i10, false);
            this.emiLayoutBinding.etCardNumber.setText("");
            try {
                this.emiLayoutBinding.savedCardList.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.W7Cnq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.lambda$selectThisNewCard$7();
                    }
                }, 500L);
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.BottomSheetTitleChangeListener
    public void setBottomSheetTitleFromFragments(String str) {
        setBottomSheetTitle(str);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EMIBankSelectionListener
    public void setBottomSheetTitleNBProvider(String str) {
        setBottomSheetTitle(str);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void setProceedButtonVisibility(boolean z10) {
        super.setProceedButtonVisibility(z10);
    }

    public void setRootScrollView(NestedScrollView nestedScrollView) {
        this.mRootScrollView = nestedScrollView;
    }

    public void showBankWiseTenureBottomSheet(final BankData bankData, String str, List<EmiDetailsModel> list) {
        this.emiViewModel.visibilityEmiView.set(8);
        this.emiViewModel.updateProceedButtonState(false);
        this.isBankFlow = true;
        this.emiViewModel.setEmiDetails(bankData);
        addFragment(EmiTenureListAsBankSelectionFragment.INSTANCE.newInstance(str, bankData, new ArrayList<>(list), new OnPlanSelectionListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.view.EmiView.9
            @Override // net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener
            public void onPlanSelected(EmiDetailsModel emiDetailsModel, int i10) {
                if (emiDetailsModel != null) {
                    EmiView.this.emiViewModel.updateProceedButtonState(false);
                    EmiView.this.emiViewModel.setSelectedEmiPlan(emiDetailsModel);
                    if (CardEmiUtils.getEmiEnabledCardListOfBank(bankData.getBankCode(), bankData.getCardType()).isEmpty()) {
                        EmiView emiView = EmiView.this;
                        emiView.setBottomSheetTitle(emiView.getContext().getString(R.string.pg_new_card_title_emi_view_new));
                        EmiView.this.addFragment(EmiFlowCardPaymentFragment.INSTANCE.getInstanceForNewCard(emiDetailsModel, EmiView.this.emiViewModel, EmiView.this.mImplViewModel, EmiView.this), EmiFlowCardPaymentFragment.class.getSimpleName());
                        return;
                    }
                    EmiView emiView2 = EmiView.this;
                    emiView2.setBottomSheetTitle(emiView2.getContext().getString(R.string.pg_select_from_saved_cards));
                    BankFlowEmiSavedCardListFragment.Companion companion = BankFlowEmiSavedCardListFragment.INSTANCE;
                    BankData bankData2 = bankData;
                    EmiViewModel emiViewModel = EmiView.this.emiViewModel;
                    Q5YIo q5YIo = EmiView.this.mImplViewModel;
                    EmiView emiView3 = EmiView.this;
                    EmiView.this.addFragment(companion.newInstance(bankData2, emiDetailsModel, emiViewModel, q5YIo, emiView3, emiView3.emiProceedButtonProgressBarController, null), BankFlowEmiSavedCardListFragment.class.getSimpleName());
                }
            }
        }, this, this), EmiTenureListAsBankSelectionFragment.class.getSimpleName());
    }

    public final void showLoader() {
        WeakReference<ProgressDialog> weakReference = this.mProgressDialog;
        if (weakReference == null || weakReference.get() == null || !this.mProgressDialog.get().isShowing()) {
            WeakReference<ProgressDialog> weakReference2 = new WeakReference<>(DialogUtility.createProgressDialog(getContext()));
            this.mProgressDialog = weakReference2;
            try {
                weakReference2.get().setIndeterminateDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.promo_custom_progress_bar));
                this.mProgressDialog.get().setMessage(getContext().getString(R.string.pg_please_wait_progress_msg));
                this.mProgressDialog.get().setCancelable(false);
                this.mProgressDialog.get().setCanceledOnTouchOutside(false);
                this.mProgressDialog.get().show();
                DialogUtility.applyProgressDialogTheme(this.mProgressDialog.get());
            } catch (IllegalArgumentException e10) {
                LogUtility.printStackTrace(TAG, e10);
            } catch (Exception unused) {
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void showLoaderEmiBankFlow() {
        showLoader();
        this.emiProceedButtonProgressBarController.postValue(Boolean.TRUE);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void showProceedButton(boolean z10, boolean z11) {
        setProceedButtonVisibility(z10);
        this.emiViewModel.setProceedBtnText(null);
        this.emiViewModel.setPaySecurelyText();
        if (this.emiViewModel.getSelectedEmiPlan() != null) {
            EmiViewModel emiViewModel = this.emiViewModel;
            emiViewModel.updateProceedButtonEmiAmount(z11, emiViewModel.getSelectedEmiPlan().getPayableAmount());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void showProgressLoader() {
        showLoader();
    }

    public void updateNewCardErrorUi(boolean z10) {
        updateNewCardErrorUi(z10, this.context.getResources().getString(R.string.pg_enter_valid_card_number));
    }

    private void openItemBreakupListFragment(EmiDetailsModel emiDetailsModel, boolean z10, boolean z11) {
        if (emiDetailsModel == null || this.context == null) {
            return;
        }
        EmiItemWiseSubventionDetailsFragment.INSTANCE.newInstance(emiDetailsModel, this, z10, z11).show(((AppCompatActivity) this.context).getSupportFragmentManager(), EmiItemWiseSubventionDetailsFragment.class.getSimpleName());
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void changeCardUi(boolean z10, String str) {
        updateNewCardErrorUi(z10, str);
    }

    public void updateNewCardErrorUi(boolean z10, String str) {
        if (!z10) {
            this.emiLayoutBinding.tvErrorCardNumber.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.context.getResources().getString(R.string.pg_enter_valid_card_number);
        }
        this.emiLayoutBinding.tvErrorCardNumber.setVisibility(0);
        this.emiLayoutBinding.tvErrorCardNumber.setText(str);
        this.emiLayoutBinding.tvErrorCardNumber.setContentDescription(SDKUtility.wordInAString(str, "EMI"));
    }

    private String getCardTypeName(String str) {
        str.getClass();
        if (!str.equals(jGfEYZZVjlBl.sWMYsBK)) {
            if (!str.equals("CREDIT_CARD")) {
                return "";
            }
            return " Credit Card";
        }
        return " Debit Card";
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator
    public void proceedForPayment(EmiListNewCardModel emiListNewCardModel, EmiDetailsModel emiDetailsModel) {
        this.emiViewModel.setEmiSelectedNewCard(emiListNewCardModel);
        this.emiViewModel.setSelectedEmiPlan(emiDetailsModel);
        proceedForPayment();
    }

    private void proceedForPayment() {
        this.emiViewModel.proceedToPay(new TransactionProcessor(this.context, getPaymentTransactionListener()));
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void onTenureSuccess(String str) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener
    public void showAnimation(boolean z10) {
    }

    public PaytmBaseView getEmiView(VaiTyLF vaiTyLF, Class cls) {
        this.mImplViewModel = new KpPYc30(vaiTyLF).eszJ2B0a(cls);
        return getEmiView();
    }
}
