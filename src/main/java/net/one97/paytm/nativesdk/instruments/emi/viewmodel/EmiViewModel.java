package net.one97.paytm.nativesdk.instruments.emi.viewmodel;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.HicDZW;
import androidx.databinding.JQAVH;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.ZKBAd;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.Utils.ValidationUtils;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.ItemOfferDetail;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.BankOfferHelper;
import net.one97.paytm.nativesdk.common.helpers.ConvenienceFeeHelper;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.helpers.OfferHelper;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.CardPaymentIntentData;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.SuperCashOffer;
import net.one97.paytm.nativesdk.common.model.applyOffer.ApplyOfferResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.TenureDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;
import net.one97.paytm.nativesdk.emi.mapper.Mapper;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheetParent;
import net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EmiClickListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.FetchCardDetailsListener;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.PaymentInstrument;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiViewModel extends BaseViewModel {
    private final SingleLiveEvent<ResponseDataCarrier<EmiDetailsModel>> _singleEmiDetailsModelLiveData;
    public JQAVH addedTotalAmountText;
    public String bankCode;
    public String bankName;
    public String bankNameRegional;
    private BankOfferHelper bankOfferHelper;
    public String bin6;
    private Integer binLength;
    public JQAVH cardImageUrl;
    public ObservableInt cardImageVisibility;
    private String cardInfo;
    public String cardNumber;
    public AfGFIA cardNumberFocus;
    private int cardSizeMinimum;
    private int cardSizeShouldBe;
    private Context context;
    private ConvenienceFeeHelper convenienceFeeHelper;
    public EmiViewState currentEMIViewSate;
    private String currentEmiPlanId;
    private int currentEmiSubventionPosition;
    public ObservableInt defaultCardImage;
    private BankData emiBankData;
    public JQAVH emiDisplayName;
    private ArrayList<ItemOfferDetail> emiItemOfferDetails;
    private String emiPlanBody;
    private EmiDetailsBottomSheetParent emiSubventionBS;
    public String finalPaymentOfferString;
    public boolean isCoFTConsentGiven;
    public boolean isEligibleForCoFT;
    private boolean isFetchBinProcessing;
    public boolean isSavedCard;
    public boolean isToSaveCard;
    private boolean isZestMoneyTransaction;
    private EmiClickListener listener;
    private double loanAmount;
    public JQAVH lowSuccessRateText;
    public ObservableInt lowSuccessRateVisibility;
    private ConvenienceFeeFetchListener mConvenienceFeeFetchListener;
    public Double multiEmiNetAmount;
    public JQAVH newCardNumberText;
    public String newCardType;
    private PaymentModes paymentModes;
    public ObservableInt progressBarVisibility;
    private EmiDetailsModel selectedEmiPlan;
    private EmiListNewCardModel selectedNewCardForEmi;
    private SavedInstruments selectedSavedCardForEmi;
    public final ZKBAd singleEmiDetailsModelLiveData;
    public ObservableInt visibilityAddAnotherCard;
    public ObservableInt visibilityContainer;
    public ObservableInt visibilityEmiView;
    public ObservableInt visibilityNewCard;
    public ObservableInt visibilitySavedCardContainer;
    public ObservableInt visibilitySavedCardListContainer;
    public ObservableInt visibilitySelectedPlan;
    public ObservableInt visibilitySelectedPlan2;
    public ObservableInt visibilityTnC;
    public ObservableInt zestMoneyLayoutVisibility;

    /* JADX INFO: compiled from: Obfuscated */
    public enum EmiViewState {
        VIEW_SELECT_BANK,
        VIEW_SELECT_CARD,
        VIEW_ADD_CARD,
        VIEW_SELECT_EMI_PLAN,
        VIEW_CONFIRM_EMI_PLAN
    }

    public EmiViewModel(Context context, EmiClickListener emiClickListener) {
        super(context, emiClickListener);
        this.visibilityTnC = new ObservableInt(8);
        this.visibilityAddAnotherCard = new ObservableInt(8);
        this.visibilityNewCard = new ObservableInt(8);
        this.visibilitySelectedPlan = new ObservableInt(8);
        this.visibilitySelectedPlan2 = new ObservableInt(8);
        this.visibilitySavedCardContainer = new ObservableInt(8);
        this.visibilityEmiView = new ObservableInt(0);
        this.visibilityContainer = new ObservableInt(8);
        this.progressBarVisibility = new ObservableInt(8);
        this.zestMoneyLayoutVisibility = new ObservableInt(8);
        this.visibilitySavedCardListContainer = new ObservableInt(0);
        this.cardImageVisibility = new ObservableInt(4);
        this.lowSuccessRateVisibility = new ObservableInt(8);
        this.lowSuccessRateText = new JQAVH("");
        this.cardImageUrl = new JQAVH((HicDZW[]) null);
        this.newCardNumberText = new JQAVH("");
        this.defaultCardImage = new ObservableInt(-1);
        this.addedTotalAmountText = new JQAVH("");
        this.currentEMIViewSate = EmiViewState.VIEW_SELECT_BANK;
        this.isZestMoneyTransaction = false;
        this.isToSaveCard = false;
        this.emiSubventionBS = null;
        this.emiItemOfferDetails = null;
        this.newCardType = null;
        this.cardSizeShouldBe = 0;
        this.cardSizeMinimum = 0;
        this.bankCode = "";
        this.bankName = "";
        this.bankNameRegional = "";
        this.bin6 = "";
        this.isSavedCard = false;
        this.selectedSavedCardForEmi = null;
        this.selectedNewCardForEmi = null;
        this.isEligibleForCoFT = false;
        this.isCoFTConsentGiven = false;
        this.binLength = 9;
        this.selectedEmiPlan = null;
        SingleLiveEvent<ResponseDataCarrier<EmiDetailsModel>> singleLiveEvent = new SingleLiveEvent<>();
        this._singleEmiDetailsModelLiveData = singleLiveEvent;
        this.singleEmiDetailsModelLiveData = singleLiveEvent;
        this.listener = emiClickListener;
        this.context = context;
        this.isEmiView = true;
        this.isMultiEmiFlow = DirectPaymentBL.getInstance().isMultiItemEmiFlow();
        PaymentModes instrument = DirectPaymentBL.getInstance().getInstrument(PayMethodType.EMI);
        this.paymentModes = instrument;
        if (instrument != null) {
            this.emiDisplayName = new JQAVH(instrument.getDisplayName());
        }
        AfGFIA afGFIA = new AfGFIA();
        this.cardNumberFocus = afGFIA;
        afGFIA.setValue(Boolean.TRUE);
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_COFT_BIN_DIGIT_LENGTH);
        this.binLength = num;
        if (num == null) {
            this.binLength = 9;
        }
    }

    private void buildPaymentIntentNewCard(ArrayList<String> arrayList, ArrayList<String> arrayList2, CardPaymentIntentData cardPaymentIntentData, BinResponse binResponse, String str) {
        arrayList2.add(binResponse.getBody().getBinDetail().getIssuingBankCode());
        arrayList.add(binResponse.getBody().getBinDetail().getChannelCode());
        cardPaymentIntentData.setBin6(binResponse.getBody().getBinDetail().getBin());
        cardPaymentIntentData.setPrepaidCard(binResponse.getBody().isPrepaidCard());
        if (removeSpaces(str).length() >= 9) {
            cardPaymentIntentData.setBin9(removeSpaces(str).substring(0, 9));
        }
        cardPaymentIntentData.setCorporateCard(CardEmiUtils.checkIfCorporateCard(binResponse.getBody().getSupportedCardSubTypes()));
        CardDetails cardDetail = getCardDetail(str);
        if (cardDetail != null) {
            cardPaymentIntentData.setBin8(cardDetail.getFirstEightDigit());
        }
        arrayList2.add(getEmiChannelCode());
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent((binResponse.getBody() == null || binResponse.getBody().getBinDetail() == null) ? "" : CardEmiUtils.getEmiTypeBasedOnCardType(binResponse.getBody().getBinDetail().getPaymentMode()), arrayList, arrayList2, cardPaymentIntentData, getEmiType(), Double.valueOf(getTotalInstantDiscount()), null);
    }

    private void buildPaymentIntentSavedCard(ArrayList<String> arrayList, ArrayList<String> arrayList2, CardPaymentIntentData cardPaymentIntentData, SavedInstruments savedInstruments) {
        arrayList.add(this.selectedSavedCardForEmi.getChannelCode());
        cardPaymentIntentData.setBin6(this.selectedSavedCardForEmi.getCardDetails().getFirstSixDigit());
        cardPaymentIntentData.setBin8(this.selectedSavedCardForEmi.getCardDetails().getFirstEightDigit());
        cardPaymentIntentData.setSavedInstrumentId(this.selectedSavedCardForEmi.getCardDetails().getCardId());
        cardPaymentIntentData.setPrepaidCard(this.selectedSavedCardForEmi.isPrepaidCard());
        cardPaymentIntentData.setCorporateCard(this.selectedSavedCardForEmi.isCorporateCard());
        arrayList2.add(getEmiChannelCode());
        this.paymentIntents = ConvenienceFeeController.getInstance().buildPaymentIntent((savedInstruments == null || savedInstruments.getCardDetails() == null || savedInstruments.getCardDetails().getCardType() == null) ? "" : CardEmiUtils.getEmiTypeBasedOnCardType(savedInstruments.getCardDetails().getCardType()), arrayList, arrayList2, cardPaymentIntentData, getEmiType(), Double.valueOf(getTotalInstantDiscount()), null);
    }

    private void fetchBinDetails(final String str) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.N1vNRFSd
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        final BinResponse binResposne = ApiSession.getInstance().getBinResposne(str);
        if (binResposne != null) {
            new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$fetchBinDetails$1(str, binResposne);
                }
            });
        } else if (NetworkUrlUtils.isNetworkAvailable(this.context) && !this.isFetchBinProcessing) {
            this.isFetchBinProcessing = true;
            NativeSDKRepository.INSTANCE.getInstance().fetchBinDetails(str, new NativeSDKRepository.Callback<BinResponse>() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.1
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, BinResponse binResponse) {
                    EmiViewModel.this.isFetchBinProcessing = false;
                    try {
                        EmiViewModel.this.listener.changeCardUi(true, binResponse != null ? binResponse.getBody().getErrorMessage() : EmiViewModel.this.context.getString(R.string.pg_error_fetching_bin_details));
                    } catch (Exception unused) {
                        EmiViewModel.this.listener.changeCardUi(true, EmiViewModel.this.context.getString(R.string.pg_error_fetching_bin_details));
                    }
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(BinResponse binResponse) {
                    EmiViewModel.this.isFetchBinProcessing = false;
                    EmiViewModel.this.lambda$fetchBinDetails$1(str, binResponse);
                }
            });
        }
    }

    private String getBankCode(EmiListNewCardModel emiListNewCardModel) {
        return (emiListNewCardModel == null || emiListNewCardModel.getCardDetails() == null) ? "" : emiListNewCardModel.getBankData().getBankCode();
    }

    private BankOfferHelper getBankOfferHelper() {
        if (this.bankOfferHelper == null) {
            this.bankOfferHelper = new BankOfferHelper(getChangesAndOfferDataListener(), new OfferHelper.OnOfferCallback() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.4
                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onError() {
                    if (EmiViewModel.this.listener != null) {
                        EmiViewModel.this.listener.onBankOffersFetched(null);
                    }
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onSuccess(UnifiedOfferBody unifiedOfferBody) {
                    if (unifiedOfferBody != null) {
                        if (OfferPromoUtils.isOfferValid(unifiedOfferBody.getUnifiedOffer())) {
                            if (EmiViewModel.this.listener != null) {
                                EmiViewModel.this.listener.onBankOffersFetched(unifiedOfferBody);
                            }
                        } else if (EmiViewModel.this.listener != null) {
                            EmiViewModel.this.listener.onBankOffersFetched(null);
                        }
                    }
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onSuccessPaymentOffer(ApplyPromoResponse.PaymentOffer paymentOffer) {
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onSuccessSuperCashOffer(SuperCashOffer.Offer offer) {
                }
            });
        }
        return this.bankOfferHelper;
    }

    private BinResponse getCardCorrespondingBinResponse(String str) {
        String strRemoveSpaces = removeSpaces(str);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strRemoveSpaces) || strRemoveSpaces.length() < this.binLength.intValue()) {
            return null;
        }
        BinResponse binResposne = ApiSession.getInstance().getBinResposne(strRemoveSpaces.substring(0, this.binLength.intValue()));
        return binResposne == null ? ApiSession.getInstance().getBinResposne(strRemoveSpaces) : binResposne;
    }

    private String getCardInfo() {
        return this.cardInfo;
    }

    private ConvenienceFeeHelper getConvenienceFeeHelper() {
        if (this.convenienceFeeHelper == null) {
            this.convenienceFeeHelper = new ConvenienceFeeHelper(getChangesAndOfferDataListener(), new ConvenienceFeeHelper.OnConvenienceFeeCallback() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.5
                @Override // net.one97.paytm.nativesdk.common.helpers.ConvenienceFeeHelper.OnConvenienceFeeCallback
                public void onError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
                    if (apiResponseError == null) {
                        apiResponseError = new PaytmSDKRequestClient.ApiResponseError();
                        apiResponseError.setStatusCode(0);
                    }
                    apiResponseError.setErrorMsg(EmiViewModel.this.context.getString(R.string.pg_something_went_wrong));
                    apiResponseError.setErrorTitle(EmiViewModel.this.getString(R.string.pg_network_error_title));
                    SDKUtility.handleVerticalError(apiResponseError, EmiViewModel.this.context);
                    if (EmiViewModel.this.mConvenienceFeeFetchListener != null) {
                        EmiViewModel.this.mConvenienceFeeFetchListener.onConvenienceFeeError(apiResponseError);
                        EmiViewModel.this.mConvenienceFeeFetchListener = null;
                    } else if (EmiViewModel.this.listener != null) {
                        EmiViewModel.this.listener.onConvenienceFeeFetchError();
                    }
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.ConvenienceFeeHelper.OnConvenienceFeeCallback
                public void onSuccess(ArrayList<PaymentIntent> arrayList, Object obj) {
                    EmiViewModel.this.convFeeFetchSuccess(arrayList);
                }
            });
        }
        return this.convenienceFeeHelper;
    }

    private String getIssuingCardNetwork() {
        SavedInstruments savedInstruments = this.selectedSavedCardForEmi;
        if (savedInstruments != null) {
            return savedInstruments.getChannelCode();
        }
        EmiListNewCardModel emiListNewCardModel = this.selectedNewCardForEmi;
        if (emiListNewCardModel == null || emiListNewCardModel.getBinResponse() == null || this.selectedNewCardForEmi.getBinResponse().getBody() == null || this.selectedNewCardForEmi.getBinResponse().getBody().getBinDetail() == null || this.selectedNewCardForEmi.getBinResponse().getBody().getBinDetail().getChannelCode() == null) {
            return "";
        }
        this.selectedNewCardForEmi.getBinResponse().getBody().getBinDetail().getChannelCode();
        return "";
    }

    private void handleFullCardEntered() {
        if (isCardNumberInvalid()) {
            return;
        }
        this.cardNumberFocus.postValue(Boolean.FALSE);
        fetchCardDetails(null);
    }

    private void handleZestMoneyTransaction(TransactionProcessor transactionProcessor) {
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_EMI, this.isSavedCard ? SDKConstants.GA_KEY_SAVED_CARDS : SDKConstants.GA_KEY_NEW);
        HashMap map = new HashMap();
        map.put("mid", MerchantBL.getMerchantInstance().getMid());
        map.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
        map.put("channelId", "WAP");
        map.put("txnToken", MerchantBL.getMerchantInstance().getToken());
        map.put("authMode", "3D");
        map.put("paymentMode", "EMI");
        map.put("channelCode", SDKConstants.ZEST_MONEY_CHANNEL_CODE);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            map.put("emiType", SDKConstants.NBFC);
        } else {
            map.put(PayUtility.EMI_TYPE, SDKConstants.NBFC);
        }
        map.put("isEmi", "true");
        map.put("paymentFlow", PaymentCalcUtils.getFlowTypeWallet());
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), map);
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_EMI);
        paymentInstrument.setGaPaymentMode(SDKConstants.GA_KEY_NEW);
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.CARD);
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.startTransaction();
    }

    private void hideEmiView() {
        clearState();
        this.visibilityTnC.set(8);
    }

    private void showErrorDialog(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.context.getString(R.string.pg_something_went_wrong);
        }
        DialogUtility.showDialog(this.context, str, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.W7Cnq5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        });
    }

    private ApplyPromoRequest.PaymentOption updatePaymentOptionWithSelectedTenure(ApplyPromoRequest.PaymentOption paymentOption, Tenure tenure) {
        if (paymentOption != null && tenure != null) {
            paymentOption.setTenure(tenure);
        }
        return paymentOption;
    }

    public ApplyPromoRequest.PaymentOption buildBasicPaymentOptionForEmi(String str, String str2, String str3) {
        return CardEmiUtils.buildBasicPaymentOptionsForEmi(str, str2, str3, MerchantBL.getMerchantInstance().getAmount(), 0);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void buildPaymentIntent() {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        CardPaymentIntentData cardPaymentIntentData = new CardPaymentIntentData();
        cardPaymentIntentData.setCardHash(getCardHash());
        cardPaymentIntentData.setBin6(this.listener.getBin6());
        SavedInstruments savedInstruments = this.selectedSavedCardForEmi;
        if (savedInstruments != null) {
            buildPaymentIntentSavedCard(arrayList, arrayList2, cardPaymentIntentData, savedInstruments);
            return;
        }
        EmiListNewCardModel emiListNewCardModel = this.selectedNewCardForEmi;
        if (emiListNewCardModel != null && emiListNewCardModel.getBinResponse().getBody() != null && this.selectedNewCardForEmi.getBinResponse().getBody().getBinDetail() != null) {
            buildPaymentIntentNewCard(arrayList, arrayList2, cardPaymentIntentData, this.selectedNewCardForEmi.getBinResponse(), this.selectedNewCardForEmi.getCardId());
            return;
        }
        if (TextUtils.isEmpty(this.cardNumber) || removeSpaces(this.cardNumber) == null || removeSpaces(this.cardNumber).length() < this.binLength.intValue()) {
            return;
        }
        BinResponse binResposne = ApiSession.getInstance().getBinResposne(removeSpaces(this.cardNumber).substring(0, this.binLength.intValue()));
        if (binResposne == null || binResposne.getBody() == null || binResposne.getBody().getBinDetail() == null) {
            return;
        }
        buildPaymentIntentNewCard(arrayList, arrayList2, cardPaymentIntentData, binResposne, this.cardNumber);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    @Deprecated
    public ApplyPromoRequest.PaymentOption buildPaymentOption() {
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setTransactionAmount(MerchantBL.getMerchantInstance().getAmount());
        SavedInstruments savedInstruments = this.selectedSavedCardForEmi;
        if (savedInstruments != null) {
            return buildPaymentOptionForSavedCardEmi(savedInstruments);
        }
        EmiListNewCardModel emiListNewCardModel = this.selectedNewCardForEmi;
        if (emiListNewCardModel != null) {
            return buildPaymentOptionForNewCardEmi(emiListNewCardModel);
        }
        return getSelectedBankData() != null ? buildPaymentOptionForBank(getSelectedBankData()) : paymentOption;
    }

    public ApplyPromoRequest.PaymentOption buildPaymentOptionForBank(BankData bankData) {
        return buildBasicPaymentOptionForEmi(getEmiType(bankData), getBankCode(bankData), null);
    }

    public ApplyPromoRequest.PaymentOption buildPaymentOptionForNewCardEmi(EmiListNewCardModel emiListNewCardModel) {
        ApplyPromoRequest.PaymentOption paymentOptionBuildBasicPaymentOptionForEmi = buildBasicPaymentOptionForEmi(getEmiType(emiListNewCardModel), getBankCode(emiListNewCardModel), getIssuingCardNetwork(emiListNewCardModel));
        if (emiListNewCardModel != null) {
            paymentOptionBuildBasicPaymentOptionForEmi.setCardNo(removeSpaces(emiListNewCardModel.getCardId()));
        }
        return paymentOptionBuildBasicPaymentOptionForEmi;
    }

    public ApplyPromoRequest.PaymentOption buildPaymentOptionForSavedCardEmi(SavedInstruments savedInstruments) {
        return CardEmiUtils.buildPaymentOptionForSavedCardEmi(savedInstruments, MerchantBL.getMerchantInstance().getAmount(), 0);
    }

    public ApplyPromoRequest.PaymentOption buildPaymentOptionForSelectedTenure(SavedInstruments savedInstruments, Tenure tenure) {
        return updatePaymentOptionWithSelectedTenure(buildPaymentOptionForSavedCardEmi(savedInstruments), tenure);
    }

    public void callOfferApplyApi(ApplyPromoRequest.PaymentOption paymentOption) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.RFQ3AA8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        ArrayList<ApplyPromoRequest.PaymentOption> arrayList = new ArrayList<>();
        arrayList.add(paymentOption);
        EmiClickListener emiClickListener = this.listener;
        if (emiClickListener != null) {
            emiClickListener.showProgressLoader();
        }
        NativeSDKRepository.INSTANCE.getInstance().applyOffer(true, arrayList, MerchantBL.getMerchantInstance().getAppInvokePromoCode(), null, new NativeSDKRepository.Callback<ApplyOfferResponse>() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.8
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, ApplyOfferResponse applyOfferResponse) {
                if (EmiViewModel.this.listener != null) {
                    EmiViewModel.this.listener.hideProgressLoader();
                    if (applyOfferResponse == null || applyOfferResponse.getBody() == null || !Boolean.FALSE.equals(applyOfferResponse.getBody().getShowErrorMessage())) {
                        EmiViewModel.this.listener.onOfferApplyResponseFetched(new ResponseDataCarrier<>((applyOfferResponse == null || applyOfferResponse.getBody() == null || applyOfferResponse.getBody().getResultInfo() == null || TextUtils.isEmpty(applyOfferResponse.getBody().getResultInfo().getResultMsg())) ? EmiViewModel.this.context.getString(R.string.pg_promo_something_went_wrong) : applyOfferResponse.getBody().getResultInfo().getResultMsg()));
                    } else {
                        EmiViewModel.this.listener.onOfferApplyResponseFetched(new ResponseDataCarrier<>(true));
                    }
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ApplyOfferResponse applyOfferResponse) {
                if (EmiViewModel.this.listener != null) {
                    EmiViewModel.this.listener.hideProgressLoader();
                    if (applyOfferResponse != null && applyOfferResponse.getBody() != null) {
                        if (applyOfferResponse.getBody().getPaymentDetails() != null && applyOfferResponse.getBody().getPaymentDetails().size() > 0) {
                            List<EmiDetailsModel> map = Mapper.INSTANCE.map(new UnifiedOfferBody(applyOfferResponse.getBody().getUnifiedOffersToken(), applyOfferResponse.getBody().getPaymentDetails()), false);
                            if (map.size() > 0) {
                                EmiViewModel.this.listener.onOfferApplyResponseFetched(new ResponseDataCarrier<>(map));
                                return;
                            }
                        }
                        if (applyOfferResponse.getBody().getResultInfo() != null && !TextUtils.isEmpty(applyOfferResponse.getBody().getResultInfo().getResultMsg())) {
                            EmiViewModel.this.listener.onOfferApplyResponseFetched(new ResponseDataCarrier<>(applyOfferResponse.getBody().getResultInfo().getResultMsg()));
                            return;
                        }
                    }
                    EmiViewModel.this.listener.onOfferApplyResponseFetched(new ResponseDataCarrier<>());
                }
            }
        });
    }

    public void callOfferApplyApiWithSelectedOffer(ApplyPromoRequest.PaymentOption paymentOption, final EmiDetailsModel emiDetailsModel, final Consumer<ResponseDataCarrier<EmiDetailsModel>> consumer) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            if (consumer != null) {
                consumer.accept(new ResponseDataCarrier<>(true));
                return;
            }
            return;
        }
        ArrayList<ApplyPromoRequest.PaymentOption> arrayList = new ArrayList<>();
        arrayList.add(paymentOption);
        EmiClickListener emiClickListener = this.listener;
        if (emiClickListener != null) {
            emiClickListener.showProgressLoader();
        }
        NativeSDKRepository.INSTANCE.getInstance().applyOffer(true, arrayList, MerchantBL.getMerchantInstance().getAppInvokePromoCode(), emiDetailsModel, new NativeSDKRepository.Callback<ApplyOfferResponse>() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.7
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, ApplyOfferResponse applyOfferResponse) {
                if (EmiViewModel.this.listener != null) {
                    EmiViewModel.this.listener.hideProgressLoader();
                }
                String string = (applyOfferResponse == null || applyOfferResponse.getBody() == null || applyOfferResponse.getBody().getResultInfo() == null || TextUtils.isEmpty(applyOfferResponse.getBody().getResultInfo().getResultMsg())) ? EmiViewModel.this.context.getString(R.string.pg_promo_something_went_wrong) : applyOfferResponse.getBody().getResultInfo().getResultMsg();
                Consumer consumer2 = consumer;
                if (consumer2 != null) {
                    consumer2.accept(new ResponseDataCarrier(string));
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ApplyOfferResponse applyOfferResponse) {
                if (EmiViewModel.this.listener != null) {
                    EmiViewModel.this.listener.hideProgressLoader();
                }
                if (applyOfferResponse != null && applyOfferResponse.getBody() != null && applyOfferResponse.getBody().getPaymentDetails() != null && !applyOfferResponse.getBody().getPaymentDetails().isEmpty() && consumer != null) {
                    if (applyOfferResponse.getBody().getPaymentDetails() != null && !applyOfferResponse.getBody().getPaymentDetails().isEmpty()) {
                        List<EmiDetailsModel> map = Mapper.INSTANCE.map(new UnifiedOfferBody(applyOfferResponse.getBody().getUnifiedOffersToken(), applyOfferResponse.getBody().getPaymentDetails()), false);
                        if (!map.isEmpty()) {
                            for (EmiDetailsModel emiDetailsModel2 : map) {
                                if (emiDetailsModel.getPlanId().equalsIgnoreCase(emiDetailsModel2.getPlanId())) {
                                    consumer.accept(new ResponseDataCarrier(emiDetailsModel2));
                                    return;
                                }
                            }
                            consumer.accept(new ResponseDataCarrier(EmiViewModel.this.context.getString(R.string.pg_promo_something_went_wrong)));
                            return;
                        }
                    }
                    if (applyOfferResponse.getBody().getResultInfo() != null && !TextUtils.isEmpty(applyOfferResponse.getBody().getResultInfo().getResultMsg())) {
                        consumer.accept(new ResponseDataCarrier(applyOfferResponse.getBody().getResultInfo().getResultMsg()));
                        return;
                    }
                }
                Consumer consumer2 = consumer;
                if (consumer2 != null) {
                    consumer2.accept(new ResponseDataCarrier());
                }
            }
        });
    }

    public void callOfferDiscoveryApi(final BankData bankData, final Consumer<Boolean> consumer) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.LNd998w
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        if (bankData == null) {
            return;
        }
        consumer.accept(Boolean.TRUE);
        final ArrayList arrayList = new ArrayList();
        ApplyPromoRequest.PaymentOption paymentOption = new ApplyPromoRequest.PaymentOption();
        paymentOption.setPayMethod("EMI");
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        paymentOption.setApplySubvention(OfferPromoUtils.applySubvention());
        arrayList.add(paymentOption);
        ApplyPromoRequest.PaymentOption paymentOption2 = new ApplyPromoRequest.PaymentOption();
        paymentOption2.setPayMethod(SDKConstants.EMI_DC);
        paymentOption2.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        paymentOption2.setApplySubvention(OfferPromoUtils.applySubvention());
        arrayList.add(paymentOption2);
        ApplyPromoRequest.PaymentOption paymentOption3 = new ApplyPromoRequest.PaymentOption();
        paymentOption3.setPayMethod(SDKConstants.EMI_CARDLESS);
        paymentOption3.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        paymentOption3.setApplySubvention(OfferPromoUtils.applySubvention());
        arrayList.add(paymentOption3);
        NativeSDKRepository.INSTANCE.getInstance().callOfferDiscoveryApi(arrayList, new NativeSDKRepository.Callback<ApplyOfferResponse>() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.6
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError volleyError, ApplyOfferResponse applyOfferResponse) {
                if (EmiViewModel.this.listener == null || EmiViewModel.this.context == null) {
                    return;
                }
                Consumer consumer2 = consumer;
                Boolean bool = Boolean.FALSE;
                consumer2.accept(bool);
                EmiViewModel.this.listener.hideProgressLoader();
                if (applyOfferResponse != null && applyOfferResponse.getBody() != null && bool.equals(applyOfferResponse.getBody().getShowErrorMessage())) {
                    EmiViewModel.this.listener.onOfferDiscoveryResponseFetched(bankData, new ResponseDataCarrier<>(true));
                    return;
                }
                if (applyOfferResponse == null || applyOfferResponse.getBody() == null || !Boolean.TRUE.equals(applyOfferResponse.getBody().getShowErrorMessage())) {
                    if (applyOfferResponse == null) {
                        EmiViewModel.this.listener.onOfferDiscoveryResponseFetched(bankData, new ResponseDataCarrier<>(EmiViewModel.this.context.getString(R.string.pg_promo_something_went_wrong)));
                    }
                } else if (applyOfferResponse.getBody().getResultInfo() != null) {
                    EmiViewModel.this.listener.onOfferDiscoveryResponseFetched(bankData, new ResponseDataCarrier<>(applyOfferResponse.getBody().getResultInfo().getResultMsgRegional()));
                }
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ApplyOfferResponse applyOfferResponse) {
                UnifiedOffer next;
                if (EmiViewModel.this.listener == null || EmiViewModel.this.context == null) {
                    return;
                }
                consumer.accept(Boolean.FALSE);
                if (applyOfferResponse == null || applyOfferResponse.getBody() == null || applyOfferResponse.getBody().getPaymentDetails() == null || applyOfferResponse.getBody().getPaymentDetails().size() <= 0) {
                    if (applyOfferResponse == null || applyOfferResponse.getBody() == null) {
                        return;
                    }
                    if (Boolean.TRUE.equals(applyOfferResponse.getBody().getShowErrorMessage())) {
                        EmiViewModel.this.listener.onOfferDiscoveryResponseFetched(bankData, new ResponseDataCarrier<>((applyOfferResponse.getBody().getResultInfo() == null || TextUtils.isEmpty(applyOfferResponse.getBody().getResultInfo().getResultMsg())) ? "" : applyOfferResponse.getBody().getResultInfo().getResultMsgRegional()));
                        return;
                    } else {
                        EmiViewModel.this.listener.onOfferDiscoveryResponseFetched(bankData, new ResponseDataCarrier<>(EmiViewModel.this.context.getString(R.string.pg_promo_something_went_wrong)));
                        return;
                    }
                }
                UnifiedOfferBody unifiedOfferBody = new UnifiedOfferBody(applyOfferResponse.getBody().getUnifiedOffersToken(), applyOfferResponse.getBody().getPaymentDetails());
                List<EmiDetailsModel> listMapDiscovery = Mapper.INSTANCE.mapDiscovery(unifiedOfferBody, true, true, bankData.getBankCode(), CardEmiUtils.getEmiTypeBasedOnCardType(bankData.getCardType()));
                if (!listMapDiscovery.isEmpty()) {
                    ApiSession.getInstance().cacheOfferDiscoveryResponse(arrayList, applyOfferResponse);
                    EmiViewModel.this.setEmiDetails(bankData);
                    EmiViewModel.this.listener.onOfferDiscoveryResponseFetched(bankData, new ResponseDataCarrier<>(listMapDiscovery));
                    return;
                }
                Iterator<UnifiedOffer> it2 = unifiedOfferBody.getUnifiedOffer().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!bankData.getBankCode().equalsIgnoreCase(next.getIssuingBank()));
                if (next == null || next.getError() == null || !Boolean.TRUE.equals(next.getError().getShowErrorMessage())) {
                    return;
                }
                EmiViewModel.this.listener.onOfferDiscoveryResponseFetched(bankData, new ResponseDataCarrier<>(next.getError().getErrorMessage()));
            }
        });
    }

    public void cardNumberBeforeTextChange(Editable editable) {
        String strRemoveSpaces = removeSpaces(this.cardNumber);
        String string = editable.toString();
        this.cardNumber = string;
        String strRemoveSpaces2 = removeSpaces(string);
        if (strRemoveSpaces2.length() == this.binLength.intValue() || ((strRemoveSpaces2.length() > this.binLength.intValue() && TextUtils.isEmpty(this.newCardType)) || (strRemoveSpaces != null && strRemoveSpaces.length() > this.binLength.intValue() && strRemoveSpaces2.length() > this.binLength.intValue() && !strRemoveSpaces2.substring(0, this.binLength.intValue() - 1).equals(strRemoveSpaces.substring(0, this.binLength.intValue() - 1))))) {
            fetchBinDetails(strRemoveSpaces2.substring(0, this.binLength.intValue()));
        }
        if (getCardCorrespondingBinResponse(this.cardNumber) != null) {
            int i10 = this.cardSizeMinimum;
            if (i10 <= 0) {
                i10 = this.cardSizeShouldBe;
            }
            if (this.cardNumber.trim().length() <= this.cardSizeShouldBe && this.cardNumber.trim().length() >= i10 && this.cardNumber.trim().length() <= this.cardSizeShouldBe) {
                handleFullCardEntered();
            }
        } else if (this.cardNumber.trim().length() >= 16) {
            this.listener.changeCardUi(true);
        }
        if (strRemoveSpaces2.length() < this.binLength.intValue()) {
            this.newCardType = null;
            this.cardImageVisibility.set(4);
            this.cardImageUrl.set(null);
            this.defaultCardImage.set(-1);
            this.cardSizeShouldBe = 0;
            this.cardSizeMinimum = 0;
            clearChargesAndOffer();
            this.isFetchBinProcessing = false;
        }
    }

    public void changeBankCardClicked() {
        this.visibilitySelectedPlan.set(8);
        this.selectedEmiPlan = null;
        this.emiPlanBody = null;
    }

    public void clearState() {
        if (this.currentEMIViewSate == EmiViewState.VIEW_CONFIRM_EMI_PLAN) {
            return;
        }
        this.visibilitySavedCardContainer.set(8);
        this.visibilityNewCard.set(8);
        this.visibilitySelectedPlan.set(8);
        this.emiBankData = null;
        this.selectedEmiPlan = null;
        this.emiPlanBody = null;
        this.paymentIntents = null;
        this.cardInfo = null;
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes != null) {
            paymentModes.setHybridPaymentOffer(null);
            this.paymentModes.setPaymentOffer(null);
        }
        setPaySecurelyText();
        setAddedTotalAmountText(null);
    }

    public void convFeeFetchSuccess(ArrayList<PaymentIntent> arrayList) {
        double convFee = 0.0d;
        if (arrayList != null) {
            for (PaymentIntent paymentIntent : arrayList) {
                convFee += paymentIntent.getConvFee();
                if (!GTMLoader.getBoolean(SDKConstants.KEY_IS_PF_CF_SPLIT_ENABLED, false)) {
                    convFee += paymentIntent.getPlatformFee();
                }
            }
        }
        setConvenienceFee(VerticalFeeUtility.INSTANCE.getPlatformFee() + convFee);
        ConvenienceFeeFetchListener convenienceFeeFetchListener = this.mConvenienceFeeFetchListener;
        if (convenienceFeeFetchListener != null) {
            convenienceFeeFetchListener.onConvenienceFeeFetched(convFee);
            this.mConvenienceFeeFetchListener = null;
        } else {
            EmiClickListener emiClickListener = this.listener;
            if (emiClickListener != null) {
                emiClickListener.onConvenienceFeeFetched();
            }
        }
    }

    public void deSelectAddedCard() {
        this.visibilitySelectedPlan.set(8);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void deselectView() {
        this.isSelected = false;
        hideEmiView();
        setPaySecurelyText();
        this.currentEmiPlanId = null;
    }

    public void emiClicked() {
        if (DirectPaymentBL.getInstance().lastInsufficuentAmountError != null) {
            DirectPaymentBL.getInstance().lastInsufficuentAmountError.set("");
        }
        this.listener.onViewSelected();
        this.isSelected = true;
        PayUtility.sendDefaultPaymodeGAEvent();
        PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_NEW);
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_CLICKED, "EMI", "YES"));
            if (DirectPaymentBL.getInstance().getPaymentFlowAvailable().equals("ADDANDPAY") && DirectPaymentBL.getInstance().isPaytmWalletChecked()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams(SDKConstants.AI_PAYMODE_ADDANDPAY_CLICKED, "EMI"));
            }
        }
        setPaySecurelyText();
    }

    public void fetchCardDetails(final FetchCardDetailsListener fetchCardDetailsListener) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            DialogUtility.showNoInternetDialog(this.context, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        if (TextUtils.isEmpty(this.cardNumber)) {
            return;
        }
        int iCheckIfCardIsAlreadyAddedAsNewCard = this.listener.checkIfCardIsAlreadyAddedAsNewCard(removeSpaces(this.cardNumber));
        if (iCheckIfCardIsAlreadyAddedAsNewCard != -1) {
            this.listener.selectThisNewCard(iCheckIfCardIsAlreadyAddedAsNewCard);
            return;
        }
        final FetchCardDetailsResponse cardDetailsResponse = ApiSession.getInstance().getCardDetailsResponse(this.cardNumber);
        final BinResponse cardCorrespondingBinResponse = getCardCorrespondingBinResponse(this.cardNumber);
        if (cardDetailsResponse != null && CardEmiUtils.isEmiAvailable(cardCorrespondingBinResponse)) {
            new Handler().post(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.2
                @Override // java.lang.Runnable
                public void run() {
                    FetchCardDetailsListener fetchCardDetailsListener2 = fetchCardDetailsListener;
                    if (fetchCardDetailsListener2 != null) {
                        FetchCardDetailsResponse fetchCardDetailsResponse = cardDetailsResponse;
                        BinResponse binResponse = cardCorrespondingBinResponse;
                        EmiViewModel emiViewModel = EmiViewModel.this;
                        fetchCardDetailsListener2.onCardDetailsFetched(fetchCardDetailsResponse, binResponse, emiViewModel.getCardDetailObject(emiViewModel.cardNumber));
                    }
                }
            });
        } else {
            this.listener.disableProceedButton();
            NativeSDKRepository.INSTANCE.getInstance().fetchCardDetails(true, this.cardNumber, new NativeSDKRepository.Callback<FetchCardDetailsResponse>() { // from class: net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel.3
                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onErrorResponse(VolleyError volleyError, FetchCardDetailsResponse fetchCardDetailsResponse) {
                    BinResponse binResponse;
                    EmiViewModel.this.listener.enableProceedButton();
                    FetchCardDetailsListener fetchCardDetailsListener2 = fetchCardDetailsListener;
                    if (fetchCardDetailsListener2 == null || (binResponse = cardCorrespondingBinResponse) == null) {
                        return;
                    }
                    EmiViewModel emiViewModel = EmiViewModel.this;
                    fetchCardDetailsListener2.onCardDetailsFetched(null, binResponse, emiViewModel.getCardDetailObject(emiViewModel.cardNumber));
                }

                @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
                public void onResponse(FetchCardDetailsResponse fetchCardDetailsResponse) {
                    EmiViewModel.this.listener.enableProceedButton();
                    EmiViewModel.this.handleFetchCardDetailsResponse(fetchCardDetailsResponse, fetchCardDetailsListener);
                }
            });
        }
    }

    public void fetchConvenienceFee(double d10, UnifiedOfferBody unifiedOfferBody) {
        if (ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
            String convFeeCachingKey = getConvFeeCachingKey(getCardHash(), d10, this.bankCode);
            Object verifyResponseModel = ConvenienceFeeController.getInstance().getVerifyResponseModel(convFeeCachingKey);
            if (!(verifyResponseModel instanceof PaytmSDKRequestClient.VerifyResponseData)) {
                getConvenienceFeeHelper().fetchConvenienceFee(Double.valueOf(d10), true, convFeeCachingKey, unifiedOfferBody);
                return;
            } else {
                PaytmSDKRequestClient.VerifyResponseData verifyResponseData = (PaytmSDKRequestClient.VerifyResponseData) verifyResponseModel;
                convFeeFetchSuccess(ConvenienceFeeController.getInstance().setConvFeeResponse(verifyResponseData.getConvFeeResponse(), getPaymentIntent(), verifyResponseData));
                return;
            }
        }
        ConvenienceFeeFetchListener convenienceFeeFetchListener = this.mConvenienceFeeFetchListener;
        if (convenienceFeeFetchListener != null) {
            convenienceFeeFetchListener.onConvenienceFeeFetched(0.0d);
            return;
        }
        EmiClickListener emiClickListener = this.listener;
        if (emiClickListener != null) {
            emiClickListener.onConvenienceFeeFetched();
        }
    }

    public String getBinOfSelectedCard() {
        FetchCardDetailsResponse cardDetailsResponse;
        try {
            SavedInstruments savedInstruments = this.selectedSavedCardForEmi;
            if (savedInstruments != null) {
                return savedInstruments.getCardDetails().getBin();
            }
            EmiListNewCardModel emiListNewCardModel = this.selectedNewCardForEmi;
            if (emiListNewCardModel != null) {
                return emiListNewCardModel.getBinResponse().getBody().getBinDetail().getBin();
            }
            if (!TextUtils.isEmpty(this.cardNumber) || (cardDetailsResponse = ApiSession.getInstance().getCardDetailsResponse(this.cardNumber)) == null || cardDetailsResponse.getBody() == null) {
                return null;
            }
            return cardDetailsResponse.getBody().getCardDetails().getBinDetail().getBin();
        } catch (Exception unused) {
            return null;
        }
    }

    public CardDetails getCardDetail(String str) {
        return getCardDetailObject(str);
    }

    public CardDetails getCardDetailObject(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 6) {
            return null;
        }
        CardDetails cardDetails = new CardDetails();
        String strReplace = str.replace(SDKConstants.cardNumberSpace.toString(), "");
        if (strReplace.length() < 6) {
            return null;
        }
        cardDetails.setFirstSixDigit(strReplace.substring(0, 6));
        cardDetails.setLastFourDigit(strReplace.substring(strReplace.length() - 4));
        BinResponse cardCorrespondingBinResponse = getCardCorrespondingBinResponse(str);
        if (cardCorrespondingBinResponse != null && cardCorrespondingBinResponse.getBody() != null && cardCorrespondingBinResponse.getBody().getBinDetail() != null) {
            cardDetails.setEmiType(cardCorrespondingBinResponse.getBody().getBinDetail().getPaymentMode());
            cardDetails.setCardType(cardCorrespondingBinResponse.getBody().getBinDetail().getPaymentMode());
        }
        return cardDetails;
    }

    public String getCardHash() {
        FetchCardDetailsResponse cardDetailsResponse;
        try {
            SavedInstruments savedInstruments = this.selectedSavedCardForEmi;
            if (savedInstruments != null) {
                return savedInstruments.getCardDetails().getCardHash();
            }
            EmiListNewCardModel emiListNewCardModel = this.selectedNewCardForEmi;
            if (emiListNewCardModel != null) {
                return emiListNewCardModel.getFetchCardDetailsResponse().getBody().getCardHash();
            }
            if (!TextUtils.isEmpty(this.cardNumber) || (cardDetailsResponse = ApiSession.getInstance().getCardDetailsResponse(this.cardNumber)) == null || cardDetailsResponse.getBody() == null) {
                return null;
            }
            return cardDetailsResponse.getBody().getCardHash();
        } catch (Exception unused) {
            return null;
        }
    }

    public String getConvFeeCachingKey(String str, double d10, String str2) {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (d10 > 0.0d) {
            sb2.append(d10);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(str2);
        }
        return sb2.toString();
    }

    public String getEmiChannelCode() {
        BankData bankData = this.emiBankData;
        return bankData == null ? "" : bankData.getBankCode();
    }

    public String getEmiChannelIconUrl() {
        BankData bankData = this.emiBankData;
        return bankData == null ? "" : bankData.getBankLogoUrl();
    }

    public String getEmiChannelName() {
        BankData bankData = this.emiBankData;
        return bankData == null ? "" : bankData.getBankName();
    }

    public String getEmiChannelNameRegional() {
        BankData bankData = this.emiBankData;
        return bankData == null ? "" : bankData.getBankNameRegional();
    }

    public EmiListNewCardModel getEmiSelectedNewCard() {
        return this.selectedNewCardForEmi;
    }

    public SavedInstruments getEmiSelectedSavedCard() {
        return this.selectedSavedCardForEmi;
    }

    public String getEmiType() {
        SavedInstruments savedInstruments = this.selectedSavedCardForEmi;
        if (savedInstruments != null) {
            return savedInstruments.getCardDetails().getCardType();
        }
        EmiListNewCardModel emiListNewCardModel = this.selectedNewCardForEmi;
        if (emiListNewCardModel != null && emiListNewCardModel.getCardDetails() != null) {
            return this.selectedNewCardForEmi.getCardDetails().getCardType();
        }
        BankData bankData = this.emiBankData;
        return bankData != null ? bankData.getCardType() : "";
    }

    public double getLoanAmount() {
        return this.loanAmount;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public String getPayMethod() {
        return PayMethodType.EMI.name();
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public ArrayList<PaymentIntent> getPaymentIntent() {
        buildPaymentIntent();
        return this.paymentIntents;
    }

    public BankData getSelectedBankData() {
        return this.emiBankData;
    }

    public String getSelectedBankName() {
        BankData bankData = this.emiBankData;
        if (bankData != null) {
            return bankData.getBankName();
        }
        return null;
    }

    public EmiDetailsModel getSelectedEmiPlan() {
        return this.selectedEmiPlan;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public double getTotalInstantDiscount() {
        EmiDetailsModel emiDetailsModel = this.selectedEmiPlan;
        if (emiDetailsModel != null && emiDetailsModel.getBankOfferGratificationDiscountAmount() > 0.0d) {
            return this.selectedEmiPlan.getBankOfferGratificationDiscountAmount();
        }
        return 0.0d;
    }

    public boolean getZestMoneyTransaction() {
        return this.isZestMoneyTransaction;
    }

    public void handleFetchCardDetailsResponse(FetchCardDetailsResponse fetchCardDetailsResponse, FetchCardDetailsListener fetchCardDetailsListener) {
        List<String> list;
        if (fetchCardDetailsResponse == null || fetchCardDetailsResponse.getBody() == null) {
            this.listener.changeCardUi(true, this.context.getString(R.string.pg_card_details_error));
            this.listener.disableProceedButton();
            return;
        }
        String cardHash = fetchCardDetailsResponse.getBody().getCardHash();
        this.cardInfo = "|" + removeSpaces(this.cardNumber) + "||";
        CardDetails cardDetailObject = getCardDetailObject(this.cardNumber);
        BinResponse cardCorrespondingBinResponse = getCardCorrespondingBinResponse(this.cardNumber);
        if (fetchCardDetailsResponse.getBody().getCardDetails() == null || !CardEmiUtils.isEmiAvailable(cardCorrespondingBinResponse)) {
            this.listener.changeCardUi(true, this.context.getString(R.string.pg_emi_not_available_card));
            return;
        }
        ApiSession.getInstance().setCardDetailsResponse(this.cardNumber, fetchCardDetailsResponse);
        if (fetchCardDetailsResponse.getBody().getCardDetails().getBinDetail() != null) {
            BinDetail binDetail = fetchCardDetailsResponse.getBody().getCardDetails().getBinDetail();
            if (!TextUtils.isEmpty(binDetail.getChannelName()) && !PaytmSDK.getmEnabledPayModeMap().isEmpty() && (list = PaytmSDK.getmEnabledPayModeMap().get("CCDC")) != null && !list.isEmpty() && list.contains(binDetail.getChannelName())) {
                ApiSession.getInstance().setCardDetailsResponse(this.cardNumber, null);
                this.listener.changeCardUi(true, this.context.getString(R.string.pg_invalid_card));
                return;
            }
        }
        if (MerchantBL.getMerchantInstance().getAOAMerchant()) {
            return;
        }
        if (TextUtils.isEmpty(cardHash)) {
            ApiSession.getInstance().setCardDetailsResponse(this.cardNumber, null);
            this.listener.changeCardUi(true, this.context.getString(R.string.pg_card_details_error));
        } else {
            ApiSession.getInstance().setCardDetailsResponse(this.cardNumber, fetchCardDetailsResponse);
            if (fetchCardDetailsListener != null) {
                fetchCardDetailsListener.onCardDetailsFetched(fetchCardDetailsResponse, cardCorrespondingBinResponse, cardDetailObject);
            }
        }
    }

    public void invalidateBankSelection() {
        this.emiBankData = null;
    }

    public void invalidateNewCardSelection() {
        this.selectedNewCardForEmi = null;
    }

    public void invalidateSavedCardSelection() {
        this.selectedSavedCardForEmi = null;
    }

    public boolean isCardNumberInvalid() {
        String str = this.cardNumber;
        if (str == null || str.length() <= 0) {
            this.listener.changeCardUi(true);
            return true;
        }
        BinResponse cardCorrespondingBinResponse = getCardCorrespondingBinResponse(this.cardNumber);
        if (cardCorrespondingBinResponse == null || cardCorrespondingBinResponse.getBody() == null || cardCorrespondingBinResponse.getBody().getBinDetail() == null) {
            this.listener.changeCardUi(true);
            return true;
        }
        if (CardEmiUtils.isCardNumberLengthValid(this.cardNumber, this.cardSizeShouldBe, this.cardSizeMinimum)) {
            return false;
        }
        this.listener.changeCardUi(true);
        return true;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isEmiHybridDisabled() {
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes != null) {
            return paymentModes.isEmiHybridDisabled();
        }
        return false;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public boolean isHybridDisabled() {
        PaymentModes paymentModes = this.paymentModes;
        if (paymentModes != null) {
            return paymentModes.isHybridDisabled() || TextUtils.isEmpty(DirectPaymentBL.getInstance().getHybridModeForInstrument(PayMethodType.EMI.name()));
        }
        return false;
    }

    public boolean newCardValidate() {
        if (isCardNumberInvalid()) {
            return false;
        }
        if (!TextUtils.isEmpty(this.newCardType)) {
            SDKConstants.BAJAJ.equalsIgnoreCase(this.newCardType);
        }
        return true;
    }

    public void nullifyConvenienceFeeListener() {
        this.mConvenienceFeeFetchListener = null;
    }

    /* JADX INFO: renamed from: onBinResponseApi, reason: merged with bridge method [inline-methods] */
    public void lambda$fetchBinDetails$1(String str, BinResponse binResponse) {
        this.listener.changeCardUi(false);
        if (binResponse == null || binResponse.getBody() == null) {
            this.lowSuccessRateVisibility.set(8);
        } else {
            if (binResponse.getBody() != null && binResponse.getBody().getResultInfo() != null && binResponse.getBody().getResultInfo().getResultStatus() != null && (binResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("F") || binResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("U"))) {
                this.listener.changeCardUi(true, binResponse.getBody().getResultInfo().getResultMsgRegional());
                return;
            }
            if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && binResponse.getBody() != null && binResponse.getBody() != null && binResponse.getBody().getResultInfo() != null && binResponse.getBody().getResultInfo().getResultStatus() != null && binResponse.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("S") && !binResponse.getBody().getIsSubscriptionAvailable()) {
                this.listener.changeCardUi(true, binResponse.getBody().getErrorMessageRegional());
                return;
            }
            if (binResponse.getBody() != null && binResponse.getBody().getEmiAvailable() == null && !binResponse.getBody().getEmiAvailable().booleanValue()) {
                String errorMessage = binResponse.getBody().getErrorMessage();
                if (TextUtils.isEmpty(errorMessage)) {
                    errorMessage = this.context.getString(R.string.pg_emi_not_available_card);
                }
                this.listener.changeCardUi(true, errorMessage);
                return;
            }
            BankData bankData = this.emiBankData;
            String string = "";
            if (bankData != null && !TextUtils.isEmpty(bankData.getCardType()) && !this.emiBankData.getCardType().equalsIgnoreCase(binResponse.getBody().getBinDetail().getPaymentMode())) {
                if (binResponse.getBody().getBinDetail().getPaymentMode().equalsIgnoreCase("DEBIT_CARD")) {
                    string = this.context.getString(R.string.pg_native_card_number_debit_card_error);
                } else if (binResponse.getBody().getBinDetail().getPaymentMode().equalsIgnoreCase("CREDIT_CARD")) {
                    string = this.context.getString(R.string.pg_native_card_number_credit_card_error);
                } else if (binResponse.getBody().getBinDetail().getPaymentMode().equalsIgnoreCase(SDKConstants.NBFC)) {
                    string = this.context.getString(R.string.pg_native_card_number_nbfc_error);
                }
                this.listener.changeCardUi(true, string);
                return;
            }
            BankData bankData2 = this.emiBankData;
            if (bankData2 != null && !TextUtils.isEmpty(bankData2.getBankCode()) && !this.emiBankData.getBankCode().equalsIgnoreCase(binResponse.getBody().getBinDetail().getIssuingBankCode())) {
                this.listener.changeCardUi(true, this.context.getString(R.string.pg_different_bank_error));
                return;
            }
            ApiSession.getInstance().setBinResponse(str, binResponse);
            if (binResponse.getBody().getBinDetail() != null) {
                this.newCardType = binResponse.getBody().getBinDetail().getChannelCode();
            }
            if (binResponse.getBody().getHasLowSuccessRate() == null || !binResponse.getBody().getHasLowSuccessRate().getStatus()) {
                this.lowSuccessRateVisibility.set(8);
            } else {
                this.lowSuccessRateVisibility.set(0);
                if (TextUtils.isEmpty(binResponse.getBody().getHasLowSuccessRate().getMsg())) {
                    this.lowSuccessRateText.set(this.context.getString(R.string.pg_low_success_rate));
                } else {
                    this.lowSuccessRateText.set(binResponse.getBody().getHasLowSuccessRate().getMsgRegional());
                }
            }
            int cardImage = (binResponse.getBody() == null || binResponse.getBody().getBinDetail() == null || binResponse.getBody().getBinDetail().getChannelCode() == null || TextUtils.isEmpty(binResponse.getBody().getBinDetail().getChannelCode())) ? -1 : CardEmiUtils.getCardImage(binResponse.getBody().getBinDetail().getChannelCode());
            this.cardImageVisibility.set(0);
            if (cardImage != -1) {
                this.defaultCardImage.set(cardImage);
            } else {
                this.cardImageUrl.set(binResponse.getBody().getIconUrl());
            }
            this.bankCode = binResponse.getBody().getBinDetail().getIssuingBankCode();
            this.bankName = binResponse.getBody().getBinDetail().getIssuingBank();
            this.bankNameRegional = binResponse.getBody().getBinDetail().getIssuingBankRegional();
            this.cardSizeShouldBe = Integer.parseInt(binResponse.getBody().getBinDetail().getCardNumberMaxLength());
            String cardNumberMinLength = binResponse.getBody().getBinDetail().getCardNumberMinLength();
            this.cardSizeMinimum = (cardNumberMinLength == null || cardNumberMinLength.isEmpty()) ? this.cardSizeShouldBe : Integer.parseInt(cardNumberMinLength);
            if (this.cardNumber.length() >= 7) {
                this.bin6 = this.cardNumber.replace(SDKConstants.cardNumberSpace.toString(), "").substring(0, 6);
            }
        }
        updateProceedButtonState(false);
    }

    public void onNewCardCrossClicked(View view) {
        this.newCardNumberText.set("");
        this.listener.changeCardUi(false);
        this.newCardType = null;
        this.cardNumber = null;
        this.bankCode = "";
        this.bankName = "";
        this.bankNameRegional = "";
        this.defaultCardImage.set(-1);
        this.cardImageUrl.set(null);
        this.newCardNumberText.set(null);
        this.cardImageVisibility.set(4);
        clearChargesAndOffer();
    }

    public void proceedToPay(TransactionProcessor transactionProcessor) {
        if (!NetworkUrlUtils.isNetworkAvailable(this.context)) {
            Context context = this.context;
            Toast.makeText(context, context.getResources().getString(R.string.pg_internet_not_available), 0).show();
            return;
        }
        if (this.isZestMoneyTransaction) {
            handleZestMoneyTransaction(transactionProcessor);
            return;
        }
        if (this.selectedEmiPlan == null) {
            Context context2 = this.context;
            Toast.makeText(context2, context2.getResources().getString(R.string.pg_select_emi_plan), 0).show();
            return;
        }
        String cardInfo = getCardInfo();
        if (SDKUtility.isAppInvokeFlow()) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getEventParams("pay_button_clicked", "EMI"));
        }
        if (checkValidatePromoText()) {
            return;
        }
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isWalletChecked() && !ValidationUtils.isPaytmOtpValidated(this.context)) {
            return;
        }
        PayUtility.sendPayClickedGAEvent(SDKConstants.GA_KEY_EMI, this.isSavedCard ? SDKConstants.GA_KEY_SAVED_CARDS : SDKConstants.GA_KEY_NEW);
        goForTransaction(cardInfo, this.selectedEmiPlan.getPlanId(), transactionProcessor);
    }

    public void refreshLayout() {
        this.paymentIntents = null;
        if (this.selectedEmiPlan != null) {
            changeBankCardClicked();
        }
    }

    public String removeSpaces(String str) {
        if (str != null) {
            return str.replace(String.valueOf(SDKConstants.cardNumberSpace), "");
        }
        return null;
    }

    public void setAddedTotalAmountText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.addedTotalAmountText.set("");
        } else {
            this.addedTotalAmountText.set(str);
        }
    }

    public void setCardInfo(String str) {
        this.cardInfo = str;
    }

    public void setCurrentEmiPlanId(String str) {
        this.currentEmiPlanId = str;
    }

    public void setCurrentEmiPlanPosition(int i10) {
        this.currentEmiSubventionPosition = i10;
    }

    public void setEmiDetails(BankData bankData) {
        this.emiBankData = bankData;
        this.bankCode = bankData.getBankCode();
        this.bankName = bankData.getBankName();
        this.bankNameRegional = bankData.getBankNameRegional();
    }

    public void setEmiItemOfferDetails(ArrayList<ItemOfferDetail> arrayList) {
        this.emiItemOfferDetails = arrayList;
    }

    public void setEmiResponseData(String str) {
        this.emiPlanBody = str;
    }

    public void setEmiSelectedNewCard(EmiListNewCardModel emiListNewCardModel) {
        this.selectedNewCardForEmi = emiListNewCardModel;
        this.selectedSavedCardForEmi = null;
    }

    public void setEmiSelectedSavedCard(SavedInstruments savedInstruments) {
        this.selectedSavedCardForEmi = savedInstruments;
        this.selectedNewCardForEmi = null;
    }

    public void setLoanAmount(double d10) {
        this.loanAmount = d10;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void setPaySecurelyText() {
        EmiDetailsModel emiDetailsModel = this.selectedEmiPlan;
        if (emiDetailsModel == null) {
            super.setPaySecurelyText();
        } else {
            this.paySecurelyText.set(PaymentCalcUtils.getNetEmiPaySecurelyText(this.context, emiDetailsModel.getPayableAmount(), getInstrumentConvenienceFee()));
            updateProceedButtonState(false);
        }
    }

    public void setPaymentIntents(ArrayList<PaymentIntent> arrayList) {
        ArrayList<PaymentIntent> arrayList2 = new ArrayList<>();
        this.paymentIntents = arrayList2;
        arrayList2.addAll(arrayList);
    }

    public void setSelectedEmiPlan(EmiDetailsModel emiDetailsModel) {
        this.selectedEmiPlan = emiDetailsModel;
    }

    public void setZestMoneyTransaction(boolean z10) {
        this.isZestMoneyTransaction = z10;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void updateProceedButtonEmiAmount(boolean z10, double d10) {
        Double dValueOf = Double.valueOf(d10);
        this.multiEmiNetAmount = dValueOf;
        super.updateProceedButtonEmiAmount(z10, dValueOf.doubleValue());
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void updateProceedButtonState(boolean z10) {
        Double d10 = this.multiEmiNetAmount;
        if (d10 != null) {
            updateProceedButtonEmiAmount(z10, d10.doubleValue());
        } else {
            super.updateProceedButtonState(z10);
        }
    }

    private void goForTransaction(String str, String str2, TransactionProcessor transactionProcessor) {
        TenureDetail next;
        String strName = PayMethodType.EMI.name();
        if (YiyAhAFssd.emcgjFCevSjUWLL.equals(getEmiType())) {
            strName = SDKConstants.EMI_CARDLESS;
        }
        HashMap<String, String> emiTransactionParam = PayUtility.getEmiTransactionParam(null, strName, str, this.isToSaveCard ? "1" : "0", str2, CardEmiUtils.getEligibleMobileNumberForDcEmi(this.emiBankData.getBankCode(), getEmiType()), false);
        if (DirectPaymentBL.getInstance().isNativeJsonRequestSupported()) {
            emiTransactionParam.put("emiType", getEmiType());
        } else {
            emiTransactionParam.put(PayUtility.EMI_TYPE, getEmiType());
        }
        emiTransactionParam.put("channelCode", this.emiBankData.getBankCode());
        PaymentInstrument paymentInstrument = new PaymentInstrument(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId(), NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getProcessTranscationUrl(MerchantBL.getMerchantInstance().getMid(), MerchantBL.getMerchantInstance().getOrderId())), emiTransactionParam);
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSimplifiedUnifiedOffers() != null) {
            DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSimplifiedUnifiedOffers().getItems();
        }
        if (isNativeJsonFlowEnabled()) {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE_PLUS);
        } else {
            paymentInstrument.setGaFlowType(SDKConstants.GA_NATIVE);
        }
        paymentInstrument.setGaPaymentMethod(SDKConstants.GA_KEY_EMI);
        paymentInstrument.setGaPaymentMode(this.isSavedCard ? SDKConstants.GA_KEY_SAVED_CARDS : SDKConstants.GA_KEY_NEW);
        paymentInstrument.setAddNewCardFlow(this.selectedNewCardForEmi != null);
        transactionProcessor.setEligibleForCoFT(this.isEligibleForCoFT);
        transactionProcessor.setCoFTConsentGiven(this.isCoFTConsentGiven);
        paymentInstrument.setAddNewCardFlow(getEmiSelectedNewCard() != null);
        transactionProcessor.setPaymentInstruments(paymentInstrument);
        transactionProcessor.setPaymentType(BaseViewModel.PaymentType.CARD);
        EmiDetailsModel emiDetailsModel = this.selectedEmiPlan;
        if (emiDetailsModel != null) {
            UnifiedOfferBody unifiedOffersBody = emiDetailsModel.getUnifiedOffersBody();
            if (unifiedOffersBody.getUnifiedOffersToken() != null && !unifiedOffersBody.getUnifiedOffersToken().isEmpty() && unifiedOffersBody.getUnifiedOffer() != null && !unifiedOffersBody.getUnifiedOffer().isEmpty() && !TextUtils.isEmpty(str2)) {
                List<TenureDetail> tenureDetails = unifiedOffersBody.getUnifiedOffer().get(0).getTenureDetails();
                if (tenureDetails != null && !tenureDetails.isEmpty()) {
                    Iterator<TenureDetail> it2 = tenureDetails.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!str2.equalsIgnoreCase(next.getPlanId()));
                } else {
                    next = null;
                    break;
                }
                if (next != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    unifiedOffersBody.getUnifiedOffer().get(0).setTenureDetails(arrayList);
                    transactionProcessor.setUnifiedOfferBody(unifiedOffersBody);
                }
            }
        }
        transactionProcessor.setPaymentIntent(getUpdatedPaymentIntent(true));
        transactionProcessor.setEmiPlanData(this.emiPlanBody);
        transactionProcessor.startTransaction();
    }

    public ApplyPromoRequest.PaymentOption buildPaymentOptionForSelectedTenure(EmiListNewCardModel emiListNewCardModel, Tenure tenure) {
        return updatePaymentOptionWithSelectedTenure(buildPaymentOptionForNewCardEmi(emiListNewCardModel), tenure);
    }

    private String getBankCode(BankData bankData) {
        if (bankData != null) {
            return bankData.getBankCode();
        }
        return "";
    }

    public void setPaySecurelyText(String str) {
        this.multiEmiNetAmount = Double.valueOf(AmountFormatUtils.parseDouble(str));
        setPaySecurelyText();
    }

    private String getIssuingCardNetwork(EmiListNewCardModel emiListNewCardModel) {
        if (emiListNewCardModel != null && emiListNewCardModel.getBinResponse() != null && emiListNewCardModel.getBinResponse().getBody() != null && emiListNewCardModel.getBinResponse().getBody().getBinDetail() != null && emiListNewCardModel.getBinResponse().getBody().getBinDetail().getChannelCode() != null) {
            return emiListNewCardModel.getBinResponse().getBody().getBinDetail().getChannelCode();
        }
        return "";
    }

    private String getEmiType(EmiListNewCardModel emiListNewCardModel) {
        if (emiListNewCardModel != null && emiListNewCardModel.getCardDetails() != null) {
            return CardEmiUtils.getEmiTypeBasedOnCardType(emiListNewCardModel.getCardDetails().getCardType());
        }
        return "";
    }

    private String getEmiType(BankData bankData) {
        if (bankData != null) {
            return CardEmiUtils.getEmiTypeBasedOnCardType(bankData.getCardType());
        }
        return "";
    }

    public void fetchConvenienceFee(double d10, UnifiedOfferBody unifiedOfferBody, ConvenienceFeeFetchListener convenienceFeeFetchListener) {
        this.mConvenienceFeeFetchListener = convenienceFeeFetchListener;
        fetchConvenienceFee(d10, unifiedOfferBody);
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel
    public void completeTransaction(AppCompatActivity appCompatActivity) {
    }
}
