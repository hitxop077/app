package net.one97.paytm.nativesdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.CryptoIdUtils;
import net.one97.paytm.nativesdk.Utils.GAEventUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.aio.emi_subvention.IAIOSubventionProvider;
import net.one97.paytm.nativesdk.app.DeferredCheckoutCallbackListener;
import net.one97.paytm.nativesdk.app.OnOrderCreatedListener;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.BankMandatePTCModel;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.MandateAccountDetails;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupPayOptionsPriorities;
import net.one97.paytm.nativesdk.common.model.GroupPriority;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.MerchantDetails;
import net.one97.paytm.nativesdk.common.model.MerchantPayOption;
import net.one97.paytm.nativesdk.common.model.NativePostpaidEligibilityResponse;
import net.one97.paytm.nativesdk.common.model.PayChannelOptions;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.model.RiskConvFeeModel;
import net.one97.paytm.nativesdk.common.model.RiskConvenienceFeeItem;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.SelectedInstrument;
import net.one97.paytm.nativesdk.common.model.StoreCashBalanceInfo;
import net.one97.paytm.nativesdk.common.model.SuperCashOffer;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.EmiChannelInfo;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.OneClickTransactionInfo;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.listeners.PostpaidLocationListner;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.paytm.nativesdk.instruments.upicollect.models.UpiOptionsModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.UpiProfile;
import net.one97.paytm.nativesdk.instruments.wallet.view.WalletView;
import net.one97.paytm.nativesdk.interfaces.CommonReviewViewListener;
import net.one97.paytm.nativesdk.linkPayments.LocationEventsListener;
import net.one97.paytm.nativesdk.orflow.interfaces.OrFlowCallbackListener;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.nativesdk.paymethods.views.fragments.PGOverlay;
import net.one97.paytm.nativesdk.savedCardProfile.models.SavedCardVault;
import net.one97.paytm.nativesdk.trace.NativeSdkLoadTimeTrace;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class DirectPaymentBL {
    private static DirectPaymentBL _instance;
    private String accRefId;
    private BankMandatePTCModel bankMandatePTCModel;
    private Pair<String, String> bhimUpiLimitInfo;
    private String childOrderId;
    private CJPayMethodResponse cjPayMethodResponse;
    private CommonReviewViewListener commonReviewViewListener;
    private String customerId;
    private String defaultInstrumentOnPriority;
    private PaytmBaseView defaultPaymentInstrument;
    private DeferredCheckoutCallbackListener deferredCheckoutCallbackListener;
    private EmiChannelInfo emiViewSelectedEmiChannelInfo;
    private HashMap<String, Object> extraParamsFromSdk;
    private HashMap<String, Object> extraParamsPTC;
    private HashMap<String, Object> gtmStringValues;
    private String headerLabelText;
    private boolean isAndFlowEnabled;
    private boolean isBankOffersAvailable;
    private boolean isDefferedCheckoutEnabled;
    private boolean isLinkEMIFlow;
    private boolean isLinkPaymentFlow;
    private boolean isPPSignupSuccessEventToBeSent;
    private boolean isPaytmOptionExists;
    private boolean isPaytmWalletChecked;
    private boolean isPennyDropFlow;
    private boolean isPermissionAsked;
    private boolean isPostpaidOnBoardingFlow;
    private boolean isReactivated;
    private boolean isReactivationFlow;
    private boolean isSingleInstrumentFlow;
    private boolean isTransactionResponseRequired;
    private boolean isWalletChecked;
    public boolean isWalletDisbledDueToBalance;
    private boolean isWalletInactiveForNewUserFlow;
    private String lastFour;
    public androidx.databinding.JQAVH lastInsufficuentAmountError;
    private SavedCardView lastSelectedEmiSavedView;
    private LocationEventsListener mLocationEventsListener;
    private String mPromoCodeBankOfferAI;
    private String mandateFlowStage;
    private OneClickTransactionInfo oneClickTransactionInfo;
    private OrFlowCallbackListener orFlowCallbackListener;
    private OnOrderCreatedListener orderCreatedListener;
    private PaytmBaseView paytmBaseView;
    private String paytmEmiAdvanceAmount;
    private String paytmEmiPlanId;
    private PGOverlay.PGOverlayCallback pgOverlayCallback;
    private PostpaidLocationListner postpaidLocationListner;
    private String priorityUpiAccount;
    private ArrayList<String> reasonList;
    private PaytmSDKRequestClient requestClient;
    private String requestId;
    private List<RiskConvFeeModel> riskConvFeeModel;
    private String sdkName;
    private String sdkVersion;
    private SelectedInstrument selectedInstrument;
    private String selectedMandateBank;
    private String selectedPaymentMode;
    private Server server;
    private by9d0b1.AAnYcst setPinMtactivityResultLauncher;
    private SimplifiedUnifiedOffers.PromoDetails simplifiedPaymentsOffer;
    private ISubventionProvider subventionProvider;
    private String timeStampAtHashGeneration;
    private String transcationStatusResponse;
    public Long txnStartTimestamp;
    private Pair<String, String> upiCCLimitInfo;
    private Pair<String, String> upiCreditLineLimitInfo;
    private Pair<String, String> upiLiteLimitInfo;
    private by9d0b1.AAnYcst upiOnBoardingActivityResultLauncher;
    private UpiOptionsModel upiOptionsModel;
    private Pair<String, String> upiPPILimitInfo;
    private NativePostpaidEligibilityResponse upiPostpaidEligibility;
    private UpiProfile upiProfile;
    private String verticalName;
    private boolean visaOneClickEnabledGTM;
    private String walletPreferredFlow;
    private boolean isFetchPayCallRequired = true;
    private double emiMin = 0.0d;
    private double emiMax = 0.0d;
    private boolean isAddMoney = false;
    private boolean isPromoCodeExist = false;
    private String langCode = SDKConstants.GA_LABEL_ENG_LANG;
    private boolean isUpiOnBoarded = false;
    private boolean isFromSubscriptionBottomSheet = false;
    private boolean isMandateAuthModeEnabled = false;
    private boolean isCoftCardBSFlow = false;
    public boolean isShowMoreInstrumentClicked = false;
    private int headerBottomY = 0;
    private int proceedButtonTopY = 0;
    private boolean isWalletInDisabledCategory = false;
    private Boolean isDefaultPaymodeEventTriggered = Boolean.FALSE;
    private String bankOtpPageVertical = null;
    private HashMap<String, Pair<PaytmBaseView, String>> paymentOptionChangedHashMap = new HashMap<String, Pair<PaytmBaseView, String>>() { // from class: net.one97.paytm.nativesdk.DirectPaymentBL.1
        {
            put(SDKConstants.SOURCE_PAYMENT_INSTRUMENT, new Pair(null, ""));
            put(SDKConstants.DESTINATION_PAYMENT_INSTRUMENT, new Pair(null, ""));
        }
    };
    public boolean isPaymentOptionChangedInitialized = false;
    private int arqcFetchErrorCount = 0;
    private int syncErrorCount = 0;
    private boolean isLinkPaymentFromJSCheckout = false;
    private boolean isDeviceBindingInitiated = false;
    private boolean isSecurityShieldVerifiedForPostpaid = false;
    private boolean isFromNewDebitCreditCard = false;
    private boolean isRupayCreditCard = false;
    private boolean isPostpaidDeviceBindingInitiated = false;
    private boolean deviceBindingExistForPostpaid = true;
    private boolean deviceBindingExist = true;
    private boolean isOverAllUpiLimitExhaust = false;
    private String latitude = "";
    private String longitude = "";
    private boolean isPostPaidGeolocationFlow = false;
    private List<PaymentOffer> paymentOffers = null;
    private long timeOfEnteringPGPage = 0;
    private boolean backPressedOnPGPage = false;
    private boolean isPaytmOtpValidated = false;
    private final HashMap<String, RiskConvenienceFeeItem> riskConvenienceFeeItemHashMap = new HashMap<>();
    private boolean isOpeningAuto = true;
    private boolean isToCreateOrderPaytmSdk = false;
    private boolean isMultiItemEmiFlow = false;
    private boolean isNativePlusEnable = false;
    private String gender = null;
    private String paymentFlowBankOffer = "NONE";
    private boolean isCustSdkUpiPush = false;
    private String custSdkVersion = "1.0.6";
    private int onusSheetPeekHeight = IntCompanionObject.MAX_VALUE;
    private SavedInstruments initialSavedCardForEmi = null;
    private boolean isNeedToAddOneRupee = false;
    private boolean isNeedToUpdateHeader = false;
    private boolean isSubscriptionFirstSelected = true;
    private boolean isSubsCriptionFlow = false;
    private boolean shouldContinueReactivation = true;
    private boolean isTransactionProcessing = false;
    private boolean coftConsentPopUpOpened = false;
    private boolean isPGOverlayFlow = false;
    private double storeCashRedeemPoints = 0.0d;
    private boolean isStaticQrFlow = false;
    private HashMap<String, HashSet<String>> offerSupportedPayModeWithBankCode = null;
    private boolean isAutoPopUPForOfferListShown = false;
    private PaymentOffer pgDealsOverlayFlowOfferSelected = null;
    private boolean isPaytmIntentSupported = false;
    private boolean isHashGeneratedForPostpaidTransaction = false;
    private boolean isWalletReactivationFailed = false;
    private SavedCardVault savedCardVault = SavedCardVault.OCL;
    private boolean isPluginTransaction = false;
    private boolean isTwoFaEventSent = false;
    public ArrayList<String> groupPriorityList = new ArrayList<>(Arrays.asList(Constants.KEY_PAYTM_FEATURED, Constants.KEY_UPI_LINKED_BANK_ACCOUNTS, Constants.KEY_PAYTM_INTENT, "Saved Cards", Constants.KEY_ENACH_LINKED_BANK_ACCOUNTS));
    private TransactionProcessor currentTransactionProcessor = null;

    public static /* synthetic */ boolean aXYSYCVY(PaymentModes paymentModes) {
        return paymentModes.getLrnDetails() != null && paymentModes.getLrnDetails().getVpaBankAccountDetail() == null;
    }

    private boolean arePayChannelOptionsEmpty(PaymentModes paymentModes) {
        return paymentModes.getPayChannelOptions() == null || paymentModes.getPayChannelOptions().size() == 0;
    }

    private void buildRiskConvenienceFeeMap() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null || this.cjPayMethodResponse.getBody().getRiskConvenienceFee() == null) {
            return;
        }
        for (RiskConvenienceFeeItem riskConvenienceFeeItem : this.cjPayMethodResponse.getBody().getRiskConvenienceFee()) {
            this.riskConvenienceFeeItemHashMap.put(riskConvenienceFeeItem.getPayMethod(), riskConvenienceFeeItem);
        }
    }

    public static /* synthetic */ boolean eLbhX59K(PaymentModes paymentModes) {
        return paymentModes.getLrnDetails() != null && paymentModes.getLrnDetails().getVpaBankAccountDetail() == null;
    }

    public static /* synthetic */ boolean eszJ2B0a(PaymentModes paymentModes) {
        return paymentModes.getLrnDetails() != null && paymentModes.getLrnDetails().getVpaBankAccountDetail() == null;
    }

    public static synchronized DirectPaymentBL getInstance() {
        try {
            if (_instance == null) {
                _instance = new DirectPaymentBL();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return _instance;
    }

    public static Map<String, Integer> getUpiAppsOrderMap() {
        HashMap map = new HashMap();
        String string = GTMLoader.getString(SDKConstants.KEY_UPI_APP_ORDER_LIST);
        if (string != null && !string.isEmpty()) {
            String[] strArrSplit = string.split(",");
            int length = strArrSplit.length;
            for (int i10 = 0; i10 < length; i10++) {
                String strTrim = strArrSplit[i10].toLowerCase().trim();
                if (!strTrim.isEmpty()) {
                    map.put(strTrim, Integer.valueOf(length - i10));
                }
            }
        }
        return map;
    }

    public static List<String> getVpaTagList() {
        if (getInstance().isSubsCriptionFlow()) {
            String string = GTMLoader.getString(SDKConstants.KEY_SUBS_VPA_SUGGESTIONS_LIST);
            return (string == null || string.isEmpty()) ? Arrays.asList(new String[0]) : Arrays.asList(string.split(","));
        }
        String string2 = GTMLoader.getString("walletVpaSuggestionsList");
        return (string2 == null || string2.isEmpty()) ? Arrays.asList(new String[0]) : Arrays.asList(string2.split(","));
    }

    private void initializeStoreCashValue() {
        PaymentModes instrument = getInstance().getInstrument(PayMethodType.STORE_CASH);
        StoreCashBalanceInfo storeCashBalanceInfo = (instrument == null || instrument.getPayChannelOptions() == null || instrument.getPayChannelOptions().size() <= 0 || instrument.getPayChannelOptions().get(0).getStoreCashBalanceInfo() == null) ? null : instrument.getPayChannelOptions().get(0).getStoreCashBalanceInfo();
        if (storeCashBalanceInfo == null || storeCashBalanceInfo.getRedeemDetails() == null || storeCashBalanceInfo.getRedeemDetails().getAmount() == null || storeCashBalanceInfo.getRedeemDetails().getAmount().getValue() == null) {
            return;
        }
        this.storeCashRedeemPoints = Double.parseDouble(storeCashBalanceInfo.getRedeemDetails().getAmount().getValue());
    }

    private void initializeWalletPrefferedFlow() {
        PaymentModes instrument = getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey());
        if (instrument == null || instrument.getPreferredFlow() == null) {
            return;
        }
        getInstance().setWalletPreferredFlow(instrument.getPreferredFlow());
        this.walletPreferredFlow = instrument.getPreferredFlow();
    }

    private boolean isBalanceInfoEmpty(PayChannelOptions payChannelOptions) {
        return payChannelOptions.getBalanceInfo() == null || payChannelOptions.getBalanceInfo().getAccountBalance() == null;
    }

    public static boolean isWalletReactivateFlow() {
        return getInstance().isWalletChecked && getInstance().isReactivationFlow && !getInstance().isReactivated && getInstance().isShouldContinueReactivation();
    }

    private void setPaymentModesForGroupedMerchantPayOption(GroupedMerchantPayOption groupedMerchantPayOption) {
        ArrayList<PaymentModes> arrayList = new ArrayList<>();
        if (groupedMerchantPayOption.getPaytmFeatured() != null) {
            arrayList.addAll(groupedMerchantPayOption.getPaytmFeatured());
        }
        if (groupedMerchantPayOption.getOtherOptions() != null) {
            arrayList.addAll(groupedMerchantPayOption.getOtherOptions());
        }
        groupedMerchantPayOption.setPaymentModes(arrayList);
    }

    public static /* synthetic */ boolean zDWsfFRp(PaymentModes paymentModes) {
        return paymentModes.getLrnDetails() != null && paymentModes.getLrnDetails().getVpaBankAccountDetail() == null;
    }

    public int autoSubmitCustomerIdControlPercentage() {
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_AUTO_SUBMIT_NATIVE_OTP_CUST_PERCENTAGE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public void backwardCompatibilityForFPOv2(CJPayMethodResponse cJPayMethodResponse) {
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null) {
            return;
        }
        GroupedMerchantPayOption groupedMerchantPayOption = cJPayMethodResponse.getBody().getGroupedMerchantPayOption();
        GroupedMerchantPayOption merchantPayOption = cJPayMethodResponse.getBody().getMerchantPayOption();
        if (groupedMerchantPayOption != null) {
            setPaymentModesForGroupedMerchantPayOption(groupedMerchantPayOption);
            cJPayMethodResponse.getBody().setMerchantPayOption(groupedMerchantPayOption);
        } else if (merchantPayOption != null && merchantPayOption.getPaymentModes() != null) {
            ArrayList<PaymentModes> arrayList = new ArrayList<>();
            ArrayList<PaymentModes> arrayList2 = new ArrayList<>();
            for (PaymentModes paymentModes : merchantPayOption.getPaymentModes()) {
                if (paymentModes.getPaymentMode() == null || !(paymentModes.getPaymentMode().equalsIgnoreCase(PayMethodType.PAYTM_DIGITAL_CREDIT.name()) || paymentModes.getPaymentMode().equalsIgnoreCase(PayMethodType.BALANCE.name()) || paymentModes.getPaymentMode().equalsIgnoreCase(PayMethodType.PPBL.name()) || paymentModes.getPaymentMode().equalsIgnoreCase(PayMethodType.PAYTM_EMI.name()))) {
                    arrayList2.add(paymentModes);
                } else {
                    arrayList.add(paymentModes);
                }
                merchantPayOption.setPaytmFeatured(arrayList);
                merchantPayOption.setOtherOptions(arrayList2);
            }
        }
        GroupedMerchantPayOption groupedAddMoneyPayOption = cJPayMethodResponse.getBody().getGroupedAddMoneyPayOption();
        GroupedMerchantPayOption addMoneyPayOption = cJPayMethodResponse.getBody().getAddMoneyPayOption();
        if (groupedAddMoneyPayOption != null) {
            setPaymentModesForGroupedMerchantPayOption(groupedAddMoneyPayOption);
            cJPayMethodResponse.getBody().setAddMoneyPayOption(groupedAddMoneyPayOption);
            return;
        }
        if (addMoneyPayOption == null || addMoneyPayOption.getPaymentModes() == null) {
            return;
        }
        ArrayList<PaymentModes> arrayList3 = new ArrayList<>();
        ArrayList<PaymentModes> arrayList4 = new ArrayList<>();
        for (PaymentModes paymentModes2 : addMoneyPayOption.getPaymentModes()) {
            if (paymentModes2.getPaymentMode() == null || !(paymentModes2.getPaymentMode().equalsIgnoreCase(PayMethodType.PAYTM_DIGITAL_CREDIT.name()) || paymentModes2.getPaymentMode().equalsIgnoreCase(PayMethodType.BALANCE.name()) || paymentModes2.getPaymentMode().equalsIgnoreCase(PayMethodType.PPBL.name()) || paymentModes2.getPaymentMode().equalsIgnoreCase(PayMethodType.PAYTM_EMI.name()))) {
                arrayList4.add(paymentModes2);
            } else {
                arrayList3.add(paymentModes2);
            }
            addMoneyPayOption.setPaytmFeatured(arrayList3);
            addMoneyPayOption.setOtherOptions(arrayList4);
        }
    }

    public void clearInstance() {
        this.cjPayMethodResponse = null;
        this.paytmBaseView = null;
        this.selectedInstrument = null;
        this.transcationStatusResponse = null;
        this.lastInsufficuentAmountError = null;
        this.subventionProvider = null;
        this.requestClient = null;
        _instance = null;
        GAEventUtils.INSTANCE.clearAll();
    }

    public void clearOffers() {
        this.paymentOffers = null;
    }

    public void closeOpnedView() {
        PaytmBaseView paytmBaseView = this.paytmBaseView;
        if (paytmBaseView != null) {
            if (!(paytmBaseView instanceof WalletView) || (getInstance().isSubsCriptionFlow && !getInstance().isPaytmOtpValidated)) {
                this.paytmBaseView.setSelected(false);
            }
            this.paytmBaseView.closeView();
            getInstance().setPgDealsOverlayFlowOfferSelected(null);
        }
    }

    public boolean containBothSupportedPaymentFlow() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        return (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null || this.cjPayMethodResponse.getBody().getSupportedPaymentFlows() == null || this.cjPayMethodResponse.getBody().getSupportedPaymentFlows().size() <= 0 || this.cjPayMethodResponse.getBody().getSupportedPaymentFlows().size() <= 1) ? false : true;
    }

    public void fetchAndStoreOffers(CJPayMethodResponse cJPayMethodResponse) {
        this.paymentOffers = OfferPromoUtils.getFlattenUnifiedOffer((cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null) ? null : cJPayMethodResponse.getBody().getUnifiedOffers());
    }

    public String formatUpiAccountNumber(String str) {
        if (str == null || str.length() < 4) {
            return null;
        }
        return str.length() == 4 ? str : str.substring(str.length() - 4);
    }

    public void generateRequestId() {
        this.requestId = CryptoIdUtils.generateRequestId();
    }

    public String getAccRefId() {
        return this.accRefId;
    }

    public PaymentModes getAddMoneyInstrument(PayMethodType payMethodType) {
        ArrayList<PaymentModes> paymentModes;
        MerchantPayOption addMoneyPayMethod = getAddMoneyPayMethod();
        if (addMoneyPayMethod == null || (paymentModes = addMoneyPayMethod.getPaymentModes()) == null) {
            return null;
        }
        for (PaymentModes paymentModes2 : paymentModes) {
            if (paymentModes2.getPaymentMode().equals(payMethodType.name()) && !arePayChannelOptionsEmpty(paymentModes2)) {
                return paymentModes2;
            }
        }
        return null;
    }

    public ArrayList<PaymentModes> getAddMoneyModes() {
        MerchantPayOption addMoneyPayMethod = getAddMoneyPayMethod();
        if (addMoneyPayMethod != null) {
            return addMoneyPayMethod.getPaymentModes();
        }
        return null;
    }

    public MerchantPayOption getAddMoneyPayMethod() {
        Body body;
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || (body = cJPayMethodResponse.getBody()) == null) {
            return null;
        }
        return body.getAddMoneyPayOption();
    }

    public MerchantDetails getAddNPayMerchantDetails() {
        try {
            return this.cjPayMethodResponse.getBody().getAddMoneyMerchantDetails();
        } catch (Exception unused) {
            return null;
        }
    }

    public double getAmountWithRiskFee(String str, double d10) {
        RiskConvenienceFeeItem riskConvenienceFeeItem;
        return (getInstance().isRiskConvenienceFeeApplied(str) && (riskConvenienceFeeItem = getRiskConvenienceFeeItem(str)) != null) ? d10 + ((AmountFormatUtils.parseDouble(riskConvenienceFeeItem.getFeePercent()) * d10) / 100.0d) : d10;
    }

    public int getArqcFetchErrorCount() {
        return this.arqcFetchErrorCount;
    }

    public BankMandatePTCModel getBankMandatePTCModel() {
        return this.bankMandatePTCModel;
    }

    public String getBankName() {
        SelectedInstrument selectedInstrument = this.selectedInstrument;
        return (selectedInstrument == null || selectedInstrument.getSecondaryName() == null) ? "" : this.selectedInstrument.getSecondaryName();
    }

    public String getBankOtpPageVertical() {
        return this.bankOtpPageVertical;
    }

    public Pair<String, String> getBhimUpiLimitInfoRemainingLimit() {
        return this.bhimUpiLimitInfo;
    }

    public String getChildOrderId() {
        return this.childOrderId;
    }

    public CJPayMethodResponse getCjPayMethodResponse() {
        return this.cjPayMethodResponse;
    }

    public boolean getCoftConsentPopUpOpened() {
        return this.coftConsentPopUpOpened;
    }

    public CommonReviewViewListener getCommonReviewViewListener() {
        return this.commonReviewViewListener;
    }

    public TransactionProcessor getCurrentTransactionProcessor() {
        return this.currentTransactionProcessor;
    }

    public String getCustSdkVersion() {
        return this.custSdkVersion;
    }

    public String getCustomerId() {
        String str = this.customerId;
        return str == null ? p497q7.LNd998w.gOqrBax(PaytmSDK.getAppContext()) : str;
    }

    public String getDefaultInstrumentOnPriority() {
        return this.defaultInstrumentOnPriority;
    }

    public PaytmBaseView getDefaultPaymentInstrument() {
        return this.defaultPaymentInstrument;
    }

    public DeferredCheckoutCallbackListener getDeferredCheckoutCallbackListener() {
        return this.deferredCheckoutCallbackListener;
    }

    public String getDifferentialAmount() {
        double d10 = parseDouble(getInstrumentBalance(PaymentModeUtils.getWalletPaymodeKey()));
        return MerchantBL.getMerchantInstance().getWithoutDoubleAmount(parseDouble(MerchantBL.getMerchantInstance().getAmount().replace(",", "")) - d10);
    }

    public double getEmiMax() {
        return this.emiMax;
    }

    public double getEmiMin() {
        return this.emiMin;
    }

    public EmiChannelInfo getEmiViewSelectedEmiChannelInfo() {
        return this.emiViewSelectedEmiChannelInfo;
    }

    public HashMap<String, Object> getExtraParamsFromSdk() {
        return this.extraParamsFromSdk;
    }

    public HashMap<String, Object> getExtraParamsPTC() {
        return this.extraParamsPTC;
    }

    public boolean getFromSubscriptionBottomSheet() {
        return this.isFromSubscriptionBottomSheet;
    }

    public String getGender() {
        return this.gender;
    }

    public HashMap<String, Object> getGtmStringValues() {
        return this.gtmStringValues;
    }

    public int getHeaderBottomY() {
        return this.headerBottomY;
    }

    public String getHeaderLabelText() {
        return this.headerLabelText;
    }

    public String getHybridModeForInstrument(String str) {
        PaymentModes instrument = getInstance().getInstrument(str);
        return (instrument == null || instrument.getHybridMode() == null) ? "" : instrument.getHybridMode();
    }

    public SavedInstruments getInitialSavedCardForEmi() {
        return this.initialSavedCardForEmi;
    }

    public PaymentModes getInstrument(PayMethodType payMethodType) {
        ArrayList<PaymentModes> paymentModes;
        payMethodType.name();
        MerchantPayOption merchantPayMethod = getMerchantPayMethod();
        if (merchantPayMethod == null || (paymentModes = merchantPayMethod.getPaymentModes()) == null) {
            return null;
        }
        for (PaymentModes paymentModes2 : paymentModes) {
            if (paymentModes2.getPaymentMode().equals(payMethodType.name())) {
                return paymentModes2;
            }
        }
        return null;
    }

    public String getInstrumentBalance(PayMethodType payMethodType) {
        ArrayList<PaymentModes> paymentModes;
        MerchantPayOption merchantPayMethod = getMerchantPayMethod();
        if (payMethodType != null && merchantPayMethod != null && (paymentModes = merchantPayMethod.getPaymentModes()) != null) {
            for (PaymentModes paymentModes2 : paymentModes) {
                if (paymentModes2.getPaymentMode().equals(payMethodType.name()) && !arePayChannelOptionsEmpty(paymentModes2)) {
                    PayChannelOptions payChannelOptions = paymentModes2.getPayChannelOptions().get(0);
                    if (!isBalanceInfoEmpty(payChannelOptions)) {
                        return payChannelOptions.getBalanceInfo().getAccountBalance().getValue();
                    }
                }
            }
        }
        return null;
    }

    public String getInstrumentName(String str) {
        ArrayList<PaymentModes> paymentModes;
        MerchantPayOption merchantPayMethod = getMerchantPayMethod();
        if (merchantPayMethod == null || (paymentModes = merchantPayMethod.getPaymentModes()) == null) {
            return null;
        }
        for (PaymentModes paymentModes2 : paymentModes) {
            if (paymentModes2.getPaymentMode().equals(str) && !arePayChannelOptionsEmpty(paymentModes2)) {
                return paymentModes2.getDisplayNameRegional();
            }
        }
        return null;
    }

    public Boolean getIsDefaultPaymodeEventTriggered() {
        return this.isDefaultPaymodeEventTriggered;
    }

    public boolean getIsNewDebitCreditCard() {
        return this.isFromNewDebitCreditCard;
    }

    public String getItineraryDisplayURL() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null || this.cjPayMethodResponse.getBody().getCashierAdditionalInfo() == null || this.cjPayMethodResponse.getBody().getCashierAdditionalInfo().getItineraryDisplayURL() == null || TextUtils.isEmpty(this.cjPayMethodResponse.getBody().getCashierAdditionalInfo().getItineraryDisplayURL()) || !GTMLoader.getBoolean(SDKConstants.GTM_PG_SHOW_ITINERARY_DISPLAY_URL, true)) {
            return null;
        }
        return this.cjPayMethodResponse.getBody().getCashierAdditionalInfo().getItineraryDisplayURL();
    }

    public String getLangCode() {
        return this.langCode.equals(SDKConstants.GA_LABEL_ENG_LANG) ? "" : this.langCode;
    }

    public String getLastFour() {
        return this.lastFour;
    }

    public SavedCardView getLastSelectedEmiSavedView() {
        return this.lastSelectedEmiSavedView;
    }

    public String getLatitude(Context context) {
        return (!this.isPostPaidGeolocationFlow || isLocationNotValid()) ? p497q7.Lx1jI.h50zL1N(context) : this.latitude;
    }

    public String getLegacyPaymentFlowAvailable() {
        Body body;
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        return (cJPayMethodResponse == null || (body = cJPayMethodResponse.getBody()) == null || body.getPaymentFlow() == null) ? "NONE" : body.getPaymentFlow();
    }

    public String getLongitude(Context context) {
        return (!this.isPostPaidGeolocationFlow || isLocationNotValid()) ? p497q7.Lx1jI.sxIF4R1(context) : this.longitude;
    }

    public MandateAccountDetails getMandateAccountDetails() {
        try {
            return this.cjPayMethodResponse.getBody().getMandateAccountDetails();
        } catch (Exception unused) {
            return null;
        }
    }

    public String getMandateAccountType(String str) {
        str.getClass();
        switch (str) {
            case "OTHERS":
            case "CA":
                return "OTHERS";
            case "CURRENT":
                return "CA";
            default:
                return BankSharedPrefs.SOURCE_SAVINGS;
        }
    }

    public String getMandateFlowStage() {
        return this.mandateFlowStage;
    }

    public MerchantDetails getMerchantDetails() {
        try {
            return this.cjPayMethodResponse.getBody().getMerchantDetails();
        } catch (Exception unused) {
            return null;
        }
    }

    public ArrayList<PaymentModes> getMerchantModes() {
        MerchantPayOption merchantPayMethod = getMerchantPayMethod();
        if (merchantPayMethod != null) {
            return merchantPayMethod.getPaymentModes();
        }
        return null;
    }

    public MerchantPayOption getMerchantPayMethod() {
        Body body;
        if ("ADDANDPAY".equalsIgnoreCase(getSelectedPaymentMode())) {
            return getAddMoneyPayMethod();
        }
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || (body = cJPayMethodResponse.getBody()) == null) {
            return null;
        }
        return body.getMerchantPayOption();
    }

    public ArrayList<SavedInstruments> getMerchantSavedInstruments() {
        GroupedMerchantPayOption merchantPayOption;
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null || (merchantPayOption = this.cjPayMethodResponse.getBody().getMerchantPayOption()) == null) {
            return null;
        }
        return merchantPayOption.getSavedInstruments();
    }

    public HashMap<String, HashSet<String>> getOfferSupportedPayModeWithBankCode() {
        return this.offerSupportedPayModeWithBankCode;
    }

    public OneClickTransactionInfo getOneClickTranscationListener() {
        return this.oneClickTransactionInfo;
    }

    public int getOnusSheetPeekHeight() {
        return this.onusSheetPeekHeight;
    }

    public OrFlowCallbackListener getOrFlowCallbackListener() {
        return this.orFlowCallbackListener;
    }

    public OnOrderCreatedListener getOrderCreatedListener() {
        return this.orderCreatedListener;
    }

    public PGOverlay.PGOverlayCallback getPGOverlayCallback() {
        return this.pgOverlayCallback;
    }

    public String getPaymentFlowAvailable() {
        Body body;
        String str;
        if (!this.isPGOverlayFlow || MerchantBL.getMerchantInstance().getPgOverlayPromoFlow() != null) {
            if (getHybridModeForInstrument("BALANCE").equalsIgnoreCase(SDKConstants.HYBRID_LEVEL_PRIMARY) && containBothSupportedPaymentFlow() && (str = this.walletPreferredFlow) != null && !TextUtils.isEmpty(str)) {
                return getWalletPreferredFlow();
            }
            if (isPaymentFlowSupported("ADDANDPAY")) {
                return "ADDANDPAY";
            }
            if (isPaymentFlowSupported("HYBRID")) {
                return "HYBRID";
            }
            CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
            if (cJPayMethodResponse != null && (body = cJPayMethodResponse.getBody()) != null && body.getPaymentFlow() != null) {
                return body.getPaymentFlow();
            }
        }
        return "NONE";
    }

    public String getPaymentFlowBankOffer() {
        return this.paymentFlowBankOffer;
    }

    public List<PaymentOffer> getPaymentOffers() {
        return this.paymentOffers;
    }

    public HashMap<String, Pair<PaytmBaseView, String>> getPaymentOptionChangedHashMap() {
        return this.paymentOptionChangedHashMap;
    }

    public PaytmBaseView getPaytmBaseView() {
        return this.paytmBaseView;
    }

    public String getPaytmEmiAdvanceAmount() {
        return this.paytmEmiAdvanceAmount;
    }

    public String getPaytmEmiPlanId() {
        return this.paytmEmiPlanId;
    }

    public PaymentOffer getPgDealsOverlayFlowOfferSelected() {
        return this.pgDealsOverlayFlowOfferSelected;
    }

    public PostpaidLocationListner getPostpaidLocationListner() {
        return this.postpaidLocationListner;
    }

    public String getPriorityUpiAccount() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null || this.cjPayMethodResponse.getBody().getCashierAdditionalInfo() == null || this.cjPayMethodResponse.getBody().getCashierAdditionalInfo().getPriorityUpiAccount() == null) {
            return null;
        }
        return formatUpiAccountNumber(this.cjPayMethodResponse.getBody().getCashierAdditionalInfo().getPriorityUpiAccount());
    }

    public int getProceedButtonTopY() {
        return this.proceedButtonTopY;
    }

    public String getProductCode() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null) {
            return null;
        }
        return this.cjPayMethodResponse.getBody().getProductCode();
    }

    public String getPromoCodeBankOfferAI() {
        return this.mPromoCodeBankOfferAI;
    }

    public ArrayList<String> getReasonList(Context context) {
        ArrayList<String> arrayList = new ArrayList<>();
        this.reasonList = arrayList;
        arrayList.add(context.getString(R.string.i_no_longer_use_this_saved_card));
        this.reasonList.add(context.getString(R.string.i_am_not_able_to_make_payments_with_this_saved_card));
        this.reasonList.add(context.getString(R.string.i_do_not_feel_my_card_details_are_safe_on_paytm));
        this.reasonList.add(context.getString(R.string.other_reasons));
        return this.reasonList;
    }

    public PaytmSDKRequestClient getRequestClient() {
        return this.requestClient;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public List<RiskConvFeeModel> getRiskConvFeeModel() {
        return this.riskConvFeeModel;
    }

    public String getRiskConvenienceFeeAmount(String str) {
        RiskConvenienceFeeItem riskConvenienceFeeItem = getRiskConvenienceFeeItem(str);
        if (riskConvenienceFeeItem == null) {
            return "";
        }
        return MerchantBL.getMerchantInstance().getWithoutDoubleAmount((AmountFormatUtils.parseDouble(MerchantBL.getMerchantInstance().getAmount()) * AmountFormatUtils.parseDouble(riskConvenienceFeeItem.getFeePercent())) / 100.0d);
    }

    public RiskConvenienceFeeItem getRiskConvenienceFeeItem(String str) {
        return this.riskConvenienceFeeItemHashMap.get(str);
    }

    public SavedCardVault getSavedCardVault() {
        return this.savedCardVault;
    }

    public List<SavedMandateBanksItem> getSavedMandateBanksItemList() {
        try {
            return this.cjPayMethodResponse.getBody().getMerchantPayOption().getSavedMandateBanks();
        } catch (Exception unused) {
            return null;
        }
    }

    public String getSdkName() {
        return this.sdkName;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public SelectedInstrument getSelectedInstrument() {
        return this.selectedInstrument;
    }

    public String getSelectedMandateBank() {
        return this.selectedMandateBank;
    }

    public String getSelectedPaymentMode() {
        return this.selectedPaymentMode;
    }

    public Server getServer() {
        return this.server;
    }

    public by9d0b1.AAnYcst getSetPinMtactivityResultLauncher() {
        return this.setPinMtactivityResultLauncher;
    }

    public SimplifiedUnifiedOffers.PromoDetails getSimplifiedPaymentsOffer() {
        return this.simplifiedPaymentsOffer;
    }

    public String getStoreCashDifferentialAmount() {
        if (!isPGOverlayFlow()) {
            return MerchantBL.getMerchantInstance().getAmount();
        }
        double storeCashRedeemPoints = getStoreCashRedeemPoints();
        return MerchantBL.getMerchantInstance().getWithoutDoubleAmount(parseDouble(MerchantBL.getMerchantInstance().getAmount().replace(",", "")) - storeCashRedeemPoints);
    }

    public double getStoreCashRedeemPoints() {
        return this.storeCashRedeemPoints;
    }

    public ISubventionProvider getSubventionProvider() {
        return this.subventionProvider;
    }

    public SuperCashOffer getSuperCashOffer() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null) {
            return null;
        }
        return this.cjPayMethodResponse.getBody().getSuperCashOffers();
    }

    public int getSyncErrorCount() {
        return this.syncErrorCount;
    }

    public long getTimeOfEnteringPGPage() {
        return this.timeOfEnteringPGPage;
    }

    public String getTimeStampAtHashGeneration() {
        return this.timeStampAtHashGeneration;
    }

    public String getTranscationStatusResponse() {
        return this.transcationStatusResponse;
    }

    public String getUPILimitEnhancedStripAmount() {
        PaymentModes instrument = getInstrument(PayMethodType.UPI);
        return (!GTMLoader.getBoolean(SDKConstants.GTM_PG_SHOW_UPI_ENHANCED_LIMIT, true) || instrument == null || instrument.getRemainingLimit() == null || parseDouble(instrument.getRemainingLimit()) < 200000.0d || !SDKUtils.isMCCEnhancedLimitVisible(MerchantBL.getMerchantInstance().getMcc())) ? "" : AmountFormatUtils.priceWithDecimal(instrument.getRemainingLimit());
    }

    public String getUltimateBenificiaryName() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null || this.cjPayMethodResponse.getBody().getUltimateBeneficiaryDetails() == null) {
            return null;
        }
        return this.cjPayMethodResponse.getBody().getUltimateBeneficiaryDetails().getUltimateBeneficiaryName();
    }

    public Pair<String, String> getUpiCCLimitInfo() {
        return this.upiCCLimitInfo;
    }

    public Pair<String, String> getUpiCreditLineRemainingLimit() {
        return this.upiCreditLineLimitInfo;
    }

    public Pair<String, String> getUpiLiteLimitInfo() {
        return this.upiLiteLimitInfo;
    }

    public by9d0b1.AAnYcst getUpiOnBoardingActivityResultLauncher() {
        return this.upiOnBoardingActivityResultLauncher;
    }

    public UpiOptionsModel getUpiOptionsModel() {
        return this.upiOptionsModel;
    }

    public Pair<String, String> getUpiPPIRemainingLimit() {
        return this.upiPPILimitInfo;
    }

    public NativePostpaidEligibilityResponse getUpiPostpaidEligibility() {
        return this.upiPostpaidEligibility;
    }

    public UpiProfile getUpiProfile() {
        return this.upiProfile;
    }

    public String getVerticalName() {
        return TextUtils.isEmpty(this.verticalName) ? "payment_gateway" : this.verticalName;
    }

    public String getWalletPreferredFlow() {
        return this.walletPreferredFlow;
    }

    public LocationEventsListener getmLocationEventsListener() {
        return this.mLocationEventsListener;
    }

    public boolean isAddMoney() {
        return this.isAddMoney;
    }

    public boolean isAddMoneyPcfEnabled() {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null) {
            return false;
        }
        return this.cjPayMethodResponse.getBody().isAddMoneyPcfEnabled();
    }

    public boolean isAddMoneyPromotionTagEnable() {
        return GTMLoader.getBoolean(SDKConstants.ADDMONEY_FEE_PROMOTION_TAG, true);
    }

    public boolean isAndFlowEnabled() {
        return this.isAndFlowEnabled;
    }

    public boolean isAutoPopUPForOfferListShown() {
        return this.isAutoPopUPForOfferListShown;
    }

    public boolean isAutoSubmitNativeOtpEnabled() {
        return GTMLoader.getBoolean(SDKConstants.KEY_GTM_ENABLE_AUTO_SUBMIT_NATIVE_OTP, false);
    }

    public boolean isBackPressedOnPGPage() {
        return this.backPressedOnPGPage;
    }

    public boolean isBankMandateEnabled() {
        return GTMLoader.getBoolean(SDKConstants.NATIVE_PG_ENABLED_BANK_MANDATE, true);
    }

    public boolean isBankOffersAvailable() {
        if ("ADDANDPAY".equals(getInstance().getPaymentFlowBankOffer())) {
            return false;
        }
        return this.isBankOffersAvailable;
    }

    public boolean isCoftCardBSFlow() {
        return this.isCoftCardBSFlow;
    }

    public boolean isCreditDebitCardsAvailable() {
        try {
            return this.cjPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments() != null && this.cjPayMethodResponse.getBody().getMerchantPayOption().getSavedInstruments().size() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isCustSdkUpiPush() {
        return this.isCustSdkUpiPush;
    }

    public boolean isDefferedCheckoutEnabled() {
        return this.isDefferedCheckoutEnabled;
    }

    public boolean isDeviceBindingExist() {
        return this.deviceBindingExist;
    }

    public boolean isDeviceBindingInitiated() {
        return this.isDeviceBindingInitiated;
    }

    public boolean isFetchPayCallRequired() {
        if (getInstance().getCjPayMethodResponse() == null || MerchantBL.getMerchantInstance().getVpaFetch() == null) {
            return this.isFetchPayCallRequired;
        }
        return false;
    }

    public boolean isHashGeneratedForPostpaidTransaction() {
        return this.isHashGeneratedForPostpaidTransaction;
    }

    public boolean isInstrumentEnabledOnAddMoney() {
        return getInstance() == null || getInstance().getCjPayMethodResponse() == null || getInstance().getCjPayMethodResponse().getBody() == null || getInstance().getCjPayMethodResponse().getBody().getAddMoneyPayOption() == null || getInstance().getCjPayMethodResponse().getBody().getAddMoneyPayOption().getPaymentModes() == null || getInstance().getCjPayMethodResponse().getBody().getAddMoneyPayOption().getPaymentModes().size() <= 0;
    }

    public boolean isInstrumentEnabledOnMerchant() {
        return getInstance() == null || getInstance().getCjPayMethodResponse() == null || getInstance().getCjPayMethodResponse().getBody() == null || getInstance().getCjPayMethodResponse().getBody().getMerchantPayOption() == null || getInstance().getCjPayMethodResponse().getBody().getMerchantPayOption().getPaymentModes() == null || getInstance().getCjPayMethodResponse().getBody().getMerchantPayOption().getPaymentModes().size() <= 0;
    }

    public boolean isLinkEMIFlow() {
        return this.isLinkEMIFlow;
    }

    public boolean isLinkPaymentFlow() {
        return this.isLinkPaymentFlow;
    }

    public boolean isLinkPaymentFromJSCheckout() {
        return this.isLinkPaymentFromJSCheckout;
    }

    public boolean isLocationNotValid() {
        return Objects.equals(this.latitude, "") || Objects.equals(this.longitude, "") || Objects.equals(this.latitude, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || Objects.equals(this.longitude, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) || this.latitude == null || this.longitude == null;
    }

    public boolean isMandateAuthModeEnabled() {
        return this.isMandateAuthModeEnabled;
    }

    public boolean isMultiItemEmiFlow() {
        return this.isMultiItemEmiFlow;
    }

    public boolean isNativeJsonRequestSupported() {
        if (isNativePlusEnable()) {
            return true;
        }
        if (getInstance() == null || getInstance().getCjPayMethodResponse() == null || getInstance().getCjPayMethodResponse().getBody() == null) {
            return false;
        }
        return getInstance().getCjPayMethodResponse().getBody().isNativeJsonRequestSupported();
    }

    public boolean isNativePlusEnable() {
        return this.isNativePlusEnable;
    }

    public boolean isNeedToAddOneRupee() {
        return this.isNeedToAddOneRupee;
    }

    public boolean isNeedToUpdateHeader() {
        return this.isNeedToUpdateHeader;
    }

    public boolean isOpeningAuto() {
        return this.isOpeningAuto;
    }

    public boolean isOverAllUpiLimitExhaust() {
        return this.isOverAllUpiLimitExhaust;
    }

    public boolean isPGOverlayFlow() {
        return this.isPGOverlayFlow;
    }

    public boolean isPPBUpiFlag() {
        return SDKUtility.isAppInvokeFlow() ? GTMLoader.getBoolean(SDKConstants.KEY_PPB_UPI_OFFUS, false) : GTMLoader.getBoolean(SDKConstants.KEY_PPB_UPI_ONUS, false);
    }

    public boolean isPPSignupSuccessEventToBeSent() {
        return this.isPPSignupSuccessEventToBeSent;
    }

    public boolean isPaymentFlowSupported(String str) {
        CJPayMethodResponse cJPayMethodResponse = this.cjPayMethodResponse;
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null || this.cjPayMethodResponse.getBody().getSupportedPaymentFlows() == null || this.cjPayMethodResponse.getBody().getSupportedPaymentFlows().size() <= 0) {
            return false;
        }
        return this.cjPayMethodResponse.getBody().getSupportedPaymentFlows().contains(str);
    }

    public boolean isPaytmInstrumentAvailable(String str) {
        ArrayList<PaymentModes> paymentModes = getMerchantPayMethod().getPaymentModes();
        if (paymentModes == null) {
            return false;
        }
        for (int i10 = 0; i10 < paymentModes.size(); i10++) {
            if (paymentModes.get(i10).getPaymentMode().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isPaytmIntentSupported() {
        return this.isPaytmIntentSupported;
    }

    public boolean isPaytmOptionExists() {
        return this.isPaytmOptionExists;
    }

    public boolean isPaytmOtpValidated() {
        if (getInstance().cjPayMethodResponse == null || getInstance().cjPayMethodResponse.getBody() == null) {
            return this.isPaytmOtpValidated;
        }
        if (getInstance().cjPayMethodResponse.getBody().isOtpAuthorised()) {
            return true;
        }
        return this.isPaytmOtpValidated;
    }

    public boolean isPaytmWalletChecked() {
        return this.isPaytmWalletChecked;
    }

    public boolean isPennyDropFlow() {
        return this.isPennyDropFlow;
    }

    public boolean isPermissionAsked() {
        return this.isPermissionAsked;
    }

    public boolean isPluginTransaction() {
        return this.isPluginTransaction;
    }

    public boolean isPostpaidDeviceBindingInitiated() {
        return this.isPostpaidDeviceBindingInitiated;
    }

    public boolean isPostpaidOnBoardingFlow() {
        return this.isPostpaidOnBoardingFlow;
    }

    public boolean isPromoCodeExist() {
        return this.isPromoCodeExist;
    }

    public boolean isReactivated() {
        return this.isReactivated;
    }

    public boolean isReactivationFlow() {
        return this.isReactivationFlow;
    }

    public boolean isRemainingAmountInDecimals() {
        String instrumentBalance = getInstrumentBalance(PaymentModeUtils.getWalletPaymodeKey());
        if (TextUtils.isEmpty(instrumentBalance)) {
            return false;
        }
        try {
            double d10 = Double.parseDouble(instrumentBalance);
            double d11 = Double.parseDouble(MerchantBL.getMerchantInstance().getAmount().replace(",", ""));
            return d10 < d11 && d11 - d10 < 1.0d;
        } catch (Exception unused) {
        }
    }

    public boolean isRiskConvenienceFeeApplied(String str) {
        RiskConvenienceFeeItem riskConvenienceFeeItem;
        return getInstance().isDefferedCheckoutEnabled && (riskConvenienceFeeItem = this.riskConvenienceFeeItemHashMap.get(str)) != null && AmountFormatUtils.parseDouble(riskConvenienceFeeItem.getFeePercent()) > 0.0d;
    }

    public boolean isRiskConvenienceFeeMode() {
        return this.riskConvenienceFeeItemHashMap.size() > 0;
    }

    public boolean isRupayCreditCard() {
        return this.isRupayCreditCard;
    }

    public boolean isSecurityShieldVerifiedForPostpaid() {
        return this.isSecurityShieldVerifiedForPostpaid;
    }

    public boolean isShouldContinueReactivation() {
        return this.shouldContinueReactivation;
    }

    public boolean isSingleInstrumentFlow() {
        return this.isSingleInstrumentFlow;
    }

    public boolean isStaticQrFlow() {
        return this.isStaticQrFlow;
    }

    public boolean isSubsCriptionFlow() {
        return this.isSubsCriptionFlow;
    }

    public boolean isSubsCriptionFlowWrapper() {
        return this.isSubsCriptionFlow && !getInstance().cjPayMethodResponse.getBody().isOtpAuthorised();
    }

    public boolean isSubscriptionFirstSelected() {
        return this.isSubscriptionFirstSelected;
    }

    public boolean isToCreateOrderPaytmSdk() {
        return this.isToCreateOrderPaytmSdk;
    }

    public boolean isTransactionProcessing() {
        return this.isTransactionProcessing;
    }

    public boolean isTransactionResponseRequired() {
        return this.isTransactionResponseRequired;
    }

    public boolean isTransparentWebviewEnabled() {
        return GTMLoader.getBoolean(SDKConstants.TRANSPARENT_WEBVIEW_FLOW, true);
    }

    public boolean isTwoFaEventSent() {
        return this.isTwoFaEventSent;
    }

    public boolean isUpiOnBoarded() {
        return this.isUpiOnBoarded;
    }

    public boolean isUpiWalletAmountSufficientToPay(double d10) {
        return (parseDouble(MerchantBL.getMerchantInstance().getAmount().replace(",", "")) + VerticalFeeUtility.INSTANCE.getPlatformFee()) + ConvenienceFeeController.getInstance().getCurrentConvFee() <= d10;
    }

    public boolean isVSCEnabledForNewCard() {
        return GTMLoader.getBoolean(SDKConstants.KEY_GTM_PG_VSC_ENABLED_NEW_CARD, false);
    }

    public boolean isVSCPSdkInitializeEnableGTM() {
        return GTMLoader.getBoolean(SDKConstants.KEY_ENABLE_INITIALIZE_VSCP_SDK, false);
    }

    public boolean isVisaOneClickEnabledGTM() {
        return this.visaOneClickEnabledGTM;
    }

    public boolean isWalletAmountSufficientToPay() {
        String instrumentBalance = getInstrumentBalance(PaymentModeUtils.getWalletPaymodeKey());
        if (TextUtils.isEmpty(instrumentBalance)) {
            return false;
        }
        double d10 = parseDouble(instrumentBalance);
        double d11 = parseDouble(MerchantBL.getMerchantInstance().getAmount().replace(",", ""));
        if (this.isPGOverlayFlow) {
            double d12 = this.storeCashRedeemPoints;
            if (d12 > 0.0d) {
                d11 -= d12;
            }
        }
        int iCompare = Double.compare(d10, d11 + VerticalFeeUtility.INSTANCE.getPlatformFee() + ConvenienceFeeController.getInstance().getCurrentConvFee());
        if (iCompare > 0) {
            System.out.getClass();
            return true;
        }
        if (iCompare < 0) {
            System.out.getClass();
            return false;
        }
        System.out.getClass();
        return true;
    }

    public boolean isWalletChecked() {
        return this.isWalletChecked;
    }

    public boolean isWalletDisbledDueToBalance() {
        return this.isWalletDisbledDueToBalance;
    }

    public boolean isWalletEnabledOnMerchant() {
        ArrayList<PaymentModes> paymentModes;
        MerchantPayOption merchantPayMethod = getMerchantPayMethod();
        if (merchantPayMethod == null || (paymentModes = merchantPayMethod.getPaymentModes()) == null) {
            return false;
        }
        for (PaymentModes paymentModes2 : paymentModes) {
            if (PaymentModeUtils.isWalletPaymode(paymentModes2.getPaymentMode()) && (paymentModes2.getIsDisabled() == null || !paymentModes2.getIsDisabled().getStatus())) {
                return true;
            }
        }
        return false;
    }

    public boolean isWalletInDisabledCategory() {
        return this.isWalletInDisabledCategory;
    }

    public boolean isWalletInactiveForNewUserFlow() {
        return this.isWalletInactiveForNewUserFlow;
    }

    public boolean isWalletOnly() {
        return (getInstance().getCjPayMethodResponse() == null || getInstance().getCjPayMethodResponse().getBody() == null || !getInstance().getCjPayMethodResponse().getBody().isWalletOnly()) ? false : true;
    }

    public boolean isWalletReactivationFailed() {
        return this.isWalletReactivationFailed;
    }

    public double parseDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public void resetPaymentBL() {
        this.selectedPaymentMode = null;
        this.paytmBaseView = null;
        this.selectedInstrument = null;
        this.isPaytmWalletChecked = false;
    }

    public void setAccRefId(String str) {
        this.accRefId = str;
    }

    public void setAddMoney(boolean z10) {
        this.isAddMoney = z10;
    }

    public void setAndFlowEnabled(boolean z10) {
        this.isAndFlowEnabled = z10;
    }

    public void setArqcFetchErrorCount(int i10) {
        this.arqcFetchErrorCount = i10;
    }

    public void setAutoPopUPForOfferListShown(boolean z10) {
        this.isAutoPopUPForOfferListShown = z10;
    }

    public void setBackPressedOnPGPage(boolean z10) {
        this.backPressedOnPGPage = z10;
    }

    public void setBankMandatePTCModel(BankMandatePTCModel bankMandatePTCModel) {
        this.bankMandatePTCModel = bankMandatePTCModel;
    }

    public void setBankOffersAvailable(boolean z10) {
        this.isBankOffersAvailable = z10;
    }

    public void setBankOtpPageVertical(String str) {
        this.bankOtpPageVertical = str;
    }

    public void setBhimUpiLimitInfoRemainingLimit(Pair<String, String> pair) {
        this.bhimUpiLimitInfo = pair;
    }

    public void setChildOrderId(String str) {
        this.childOrderId = str;
    }

    public void setCoftCardBSFlow(boolean z10) {
        this.isCoftCardBSFlow = z10;
    }

    public void setCoftConsentPopUpOpened(boolean z10) {
        this.coftConsentPopUpOpened = z10;
    }

    public void setCommonReviewViewListener(CommonReviewViewListener commonReviewViewListener) {
        this.commonReviewViewListener = commonReviewViewListener;
    }

    public void setCurrentTransactionProcessor(TransactionProcessor transactionProcessor) {
        this.currentTransactionProcessor = transactionProcessor;
    }

    public void setCustSdKVersion(String str) {
        this.custSdkVersion = str;
    }

    public void setCustomerId(String str) {
        this.customerId = str;
    }

    public void setDefaultInstrumentOnPriority(String str) {
        this.defaultInstrumentOnPriority = str;
    }

    public void setDefaultPaymentInstrument(PaytmBaseView paytmBaseView) {
        this.defaultPaymentInstrument = paytmBaseView;
    }

    public void setDeferredCheckoutCallbackListener(DeferredCheckoutCallbackListener deferredCheckoutCallbackListener) {
        this.deferredCheckoutCallbackListener = deferredCheckoutCallbackListener;
    }

    public void setDefferedCheckoutEnabled(boolean z10) {
        this.isDefferedCheckoutEnabled = z10;
    }

    public void setDeviceBindingExist(boolean z10) {
        this.deviceBindingExist = z10;
    }

    public void setDeviceBindingInitiated(boolean z10) {
        this.isDeviceBindingInitiated = z10;
    }

    public void setEmiMax(double d10) {
        this.emiMax = d10;
    }

    public void setEmiMin(double d10) {
        this.emiMin = d10;
    }

    public void setEmiViewSelectedEmiChannelInfo(EmiChannelInfo emiChannelInfo) {
        this.emiViewSelectedEmiChannelInfo = emiChannelInfo;
    }

    public void setExtraParamsFromSdk(HashMap<String, Object> map) {
        this.extraParamsFromSdk = map;
    }

    public void setExtraParamsPTC(HashMap<String, Object> map) {
        this.extraParamsPTC = map;
    }

    public void setFetchPayCallRequired(boolean z10) {
        this.isFetchPayCallRequired = z10;
    }

    public void setFromSubscriptionBottomSheet(boolean z10) {
        this.isFromSubscriptionBottomSheet = z10;
    }

    public void setGTMStringValues(HashMap<String, Object> map) {
        this.gtmStringValues = map;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public void setHashGeneratedForPostpaidTransaction(boolean z10) {
        this.isHashGeneratedForPostpaidTransaction = z10;
    }

    public void setHeaderBottomY(int i10) {
        this.headerBottomY = i10;
    }

    public void setHeaderLabelText(String str) {
        this.headerLabelText = str;
    }

    public void setInitialSavedCardForEmi(SavedInstruments savedInstruments) {
        this.initialSavedCardForEmi = savedInstruments;
    }

    public void setIsDefaultPaymodeEventTriggered(Boolean bool) {
        this.isDefaultPaymodeEventTriggered = bool;
    }

    public void setIsNewDebitCreditCard(boolean z10) {
        this.isFromNewDebitCreditCard = z10;
    }

    public void setIsReactivated(boolean z10) {
        this.isReactivated = z10;
    }

    public void setLangCode(String str) {
        this.langCode = str;
    }

    public void setLastFour(String str) {
        this.lastFour = str;
    }

    public void setLastSelectedEmiSavedView(SavedCardView savedCardView) {
        this.lastSelectedEmiSavedView = savedCardView;
    }

    public void setLatitude(String str) {
        this.isPostPaidGeolocationFlow = true;
        this.latitude = str;
    }

    public void setLinkEMIFlow(boolean z10) {
        this.isLinkEMIFlow = z10;
    }

    public void setLinkPaymentFlow(boolean z10) {
        this.isLinkPaymentFlow = z10;
    }

    public void setLinkPaymentFromJSCheckout(boolean z10) {
        this.isLinkPaymentFromJSCheckout = z10;
    }

    public void setLongitude(String str) {
        this.isPostPaidGeolocationFlow = true;
        this.longitude = str;
    }

    public void setMandateAuthModeEnabled() {
        if (getInstance().getCjPayMethodResponse().getBody().getMandateAuthModeEnabled() != null) {
            this.isMandateAuthModeEnabled = getInstance().getCjPayMethodResponse().getBody().getMandateAuthModeEnabled().booleanValue();
        }
    }

    public void setMandateFlowStage(String str) {
        this.mandateFlowStage = str;
    }

    public void setMultiItemEmiFlow(boolean z10) {
        this.isMultiItemEmiFlow = z10;
    }

    public void setNativePlusEnabled(boolean z10) {
        this.isNativePlusEnable = z10;
    }

    public void setNeedToAddOneRupee(boolean z10) {
        this.isNeedToAddOneRupee = z10;
    }

    public void setNeedToUpdateHeader(boolean z10) {
        this.isNeedToUpdateHeader = z10;
    }

    public void setOfferSupportedPayModeWithBankCode(HashMap<String, HashSet<String>> map) {
        this.offerSupportedPayModeWithBankCode = map;
    }

    public void setOneClickTranscationListener(OneClickTransactionInfo oneClickTransactionInfo) {
        this.oneClickTransactionInfo = oneClickTransactionInfo;
    }

    public void setOnusSheetPeekHeight(int i10) {
        this.onusSheetPeekHeight = i10;
    }

    public void setOpeningAuto(boolean z10) {
        this.isOpeningAuto = z10;
    }

    public void setOrFlowCallbackListener(OrFlowCallbackListener orFlowCallbackListener) {
        this.orFlowCallbackListener = orFlowCallbackListener;
    }

    public void setOrderCreatedListener(OnOrderCreatedListener onOrderCreatedListener) {
        this.orderCreatedListener = onOrderCreatedListener;
    }

    public void setOverAllUpiLimitExhaust(boolean z10) {
        this.isOverAllUpiLimitExhaust = z10;
    }

    public void setPGOverlayCallback(PGOverlay.PGOverlayCallback pGOverlayCallback) {
        this.pgOverlayCallback = pGOverlayCallback;
    }

    public void setPGOverlayFlow(boolean z10) {
        this.isPGOverlayFlow = z10;
    }

    public void setPPSignupSuccessEventToBeSent(boolean z10) {
        this.isPPSignupSuccessEventToBeSent = z10;
    }

    public void setPaymentFlowBankOffer(String str) {
        this.paymentFlowBankOffer = str;
    }

    public void setPaymentOptionChangedHashMap(String str, PaytmBaseView paytmBaseView, String str2) {
        this.paymentOptionChangedHashMap.put(str, new Pair<>(paytmBaseView, str2));
    }

    public void setPaytmBaseView(PaytmBaseView paytmBaseView) {
        if (this.paytmBaseView == null) {
            NativeSdkLoadTimeTrace.INSTANCE.sendDefaultInstrumentEvent(System.currentTimeMillis());
        }
        this.paytmBaseView = paytmBaseView;
        if (paytmBaseView != null) {
            paytmBaseView.setSelected(true);
            HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, this.paytmBaseView.getClass().getSimpleName() + SDKConstants.HE_INSTRUMENT_SELECTED, SDKConstants.EventType.LocalLog);
        }
        if (PaytmSDK.getAppContext() != null) {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.UNCHECK_VIEWS_ACTION_FILTER);
            aedbszp.MY3jR.aXYSYCVY(PaytmSDK.getAppContext()).zDWsfFRp(intent);
        }
    }

    public void setPaytmEmiAdvanceAmount(String str) {
        this.paytmEmiAdvanceAmount = str;
    }

    public void setPaytmEmiPlanId(String str) {
        this.paytmEmiPlanId = str;
    }

    public void setPaytmIntentSupported(boolean z10) {
        this.isPaytmIntentSupported = z10;
    }

    public void setPaytmOptionExists(boolean z10) {
        this.isPaytmOptionExists = z10;
    }

    public void setPaytmOtpValidated(boolean z10) {
        this.isPaytmOtpValidated = z10;
    }

    public void setPaytmWalletChecked(boolean z10, Context context) {
        this.isPaytmWalletChecked = z10;
        if (context != null) {
            Intent intent = new Intent();
            intent.setAction(SDKConstants.EMI_REFRESH_FILTER);
            intent.putExtra("data", this.isPaytmWalletChecked);
            aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).zDWsfFRp(intent);
        }
        setPaymentFlowBankOffer(PaymentCalcUtils.getActualTransactionType());
    }

    public void setPennyDropFlow(boolean z10) {
        this.isPennyDropFlow = z10;
    }

    public void setPermissionAsked(boolean z10) {
        this.isPermissionAsked = z10;
    }

    public void setPgDealsOverlayFlowOfferSelected(PaymentOffer paymentOffer) {
        this.pgDealsOverlayFlowOfferSelected = paymentOffer;
    }

    public void setPluginTransaction(boolean z10) {
        this.isPluginTransaction = z10;
    }

    public void setPostpaidDeviceBindingInitiated(boolean z10) {
        this.isPostpaidDeviceBindingInitiated = z10;
    }

    public void setPostpaidLocationListner(PostpaidLocationListner postpaidLocationListner) {
        this.postpaidLocationListner = postpaidLocationListner;
    }

    public void setPostpaidOnBoardingFlow(boolean z10) {
        this.isPostpaidOnBoardingFlow = z10;
    }

    public void setPostpaidgeolocationFlow(boolean z10) {
        this.isPostPaidGeolocationFlow = z10;
    }

    public void setProceedButtonTopY(int i10) {
        this.proceedButtonTopY = i10;
    }

    public void setPromoCodeBankOfferAI(String str) {
        this.mPromoCodeBankOfferAI = str;
    }

    public void setPromoCodeExist(boolean z10) {
        this.isPromoCodeExist = z10;
    }

    public void setReactivationFlow(boolean z10) {
        this.isReactivationFlow = z10;
    }

    public void setReactivationFlowFailed(boolean z10) {
        this.isWalletReactivationFailed = z10;
    }

    public void setReasonList() {
        this.reasonList = null;
    }

    public void setRequestClient(PaytmSDKRequestClient paytmSDKRequestClient) {
        this.requestClient = paytmSDKRequestClient;
        setDefferedCheckoutEnabled(true);
    }

    public void setResponse(CJPayMethodResponse cJPayMethodResponse) {
        if (cJPayMethodResponse == null || cJPayMethodResponse.getBody() == null) {
            AnalyticsEventUtils.dropBreadCrumbs("DirectPaymentBL", "cjrPayMethodResponse null");
        } else {
            if (cJPayMethodResponse.getBody().getMerchantPayOption() != null) {
                if (!MerchantBL.getMerchantInstance().isTpapUpiFlow()) {
                    cJPayMethodResponse.getBody().getMerchantPayOption().setUpiProfile(null);
                }
                if (cJPayMethodResponse.getBody().getMerchantPayOption().getPaymentModes() != null) {
                    cJPayMethodResponse.getBody().getMerchantPayOption().getPaymentModes().removeIf(new Predicate() { // from class: net.one97.paytm.nativesdk.N1vNRFSd
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return DirectPaymentBL.eLbhX59K((PaymentModes) obj);
                        }
                    });
                }
            }
            if (cJPayMethodResponse.getBody().getGroupedMerchantPayOption() != null) {
                if (!MerchantBL.getMerchantInstance().isTpapUpiFlow()) {
                    cJPayMethodResponse.getBody().getGroupedMerchantPayOption().setUpiProfile(null);
                }
                if (cJPayMethodResponse.getBody().getGroupedMerchantPayOption().getOtherOptions() != null) {
                    cJPayMethodResponse.getBody().getGroupedMerchantPayOption().getOtherOptions().removeIf(new Predicate() { // from class: net.one97.paytm.nativesdk.XbU7b
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return DirectPaymentBL.zDWsfFRp((PaymentModes) obj);
                        }
                    });
                }
            }
            if (cJPayMethodResponse.getBody().getGroupedAddMoneyPayOption() != null) {
                cJPayMethodResponse.getBody().getGroupedAddMoneyPayOption().setUpiProfile(null);
                if (cJPayMethodResponse.getBody().getGroupedAddMoneyPayOption().getOtherOptions() != null) {
                    cJPayMethodResponse.getBody().getGroupedAddMoneyPayOption().getOtherOptions().removeIf(new Predicate() { // from class: net.one97.paytm.nativesdk.W7Cnq5
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return DirectPaymentBL.eszJ2B0a((PaymentModes) obj);
                        }
                    });
                }
            }
            if (cJPayMethodResponse.getBody().getAddMoneyPayOption() != null) {
                cJPayMethodResponse.getBody().getAddMoneyPayOption().setUpiProfile(null);
                if (cJPayMethodResponse.getBody().getAddMoneyPayOption().getPaymentModes() != null) {
                    cJPayMethodResponse.getBody().getAddMoneyPayOption().getPaymentModes().removeIf(new Predicate() { // from class: net.one97.paytm.nativesdk.GU39Hcg
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return DirectPaymentBL.aXYSYCVY((PaymentModes) obj);
                        }
                    });
                }
            }
        }
        this.cjPayMethodResponse = cJPayMethodResponse;
        if (cJPayMethodResponse != null && cJPayMethodResponse.getBody() != null) {
            backwardCompatibilityForFPOv2(this.cjPayMethodResponse);
            if (cJPayMethodResponse.getBody().getSubscriptionDetailsInfo() != null) {
                getInstance().setSubsCriptionFlow(cJPayMethodResponse.getBody().getSubscriptionDetailsInfo().isIsEnabled());
            }
            if (cJPayMethodResponse.getBody() != null && cJPayMethodResponse.getBody().getSimplifiedUnifiedOffers() != null && cJPayMethodResponse.getBody().getSimplifiedUnifiedOffers().getSubventionDetails() != null) {
                getInstance().setSubventionProvider(IAIOSubventionProvider.getInstance());
            }
            if (getInstance().isLinkPaymentFlow() && getInstance().getCjPayMethodResponse() != null && getInstance().getCjPayMethodResponse().getBody() != null && getInstance().getCjPayMethodResponse().getBody().getLink() != null && getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() != null) {
                if (AmountFormatUtils.parseDouble(getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getEmiAmount()) > 0.0d) {
                    getInstance().setLinkEMIFlow(true);
                }
                SDKUtility.setCartType();
            }
            ArrayList<GroupPriority> arrayList = new ArrayList();
            GroupPayOptionsPriorities groupPayOptionsPriorities = getInstance().cjPayMethodResponse.getBody().getGroupPayOptionsPriorities();
            if (groupPayOptionsPriorities != null) {
                arrayList.add(new GroupPriority(groupPayOptionsPriorities.getPaytmFeatured() != null ? groupPayOptionsPriorities.getPaytmFeatured().intValue() : 1, lqJkkIVotwJU.CQICjqBIHLlxp));
                arrayList.add(new GroupPriority(groupPayOptionsPriorities.getUpiProfile() == null ? 2 : groupPayOptionsPriorities.getUpiProfile().intValue(), Constants.KEY_UPI_LINKED_BANK_ACCOUNTS));
                arrayList.add(new GroupPriority(groupPayOptionsPriorities.getSavedInstruments() == null ? 3 : groupPayOptionsPriorities.getSavedInstruments().intValue(), "Saved Cards"));
                arrayList.add(new GroupPriority(groupPayOptionsPriorities.getSavedMandateBanks() == null ? 4 : groupPayOptionsPriorities.getSavedMandateBanks().intValue(), Constants.KEY_ENACH_LINKED_BANK_ACCOUNTS));
                arrayList.add(new GroupPriority(groupPayOptionsPriorities.getOtherOptions() == null ? 5 : groupPayOptionsPriorities.getOtherOptions().intValue(), Constants.KEY_OTHER_OPTION));
                Collections.sort(arrayList);
                this.groupPriorityList.clear();
                for (GroupPriority groupPriority : arrayList) {
                    if (groupPriority != null) {
                        this.groupPriorityList.add(groupPriority.getGroupName());
                    }
                }
            }
        }
        initializeStoreCashValue();
        initializeWalletPrefferedFlow();
        if ("ADDANDPAY".equalsIgnoreCase(getInstance().getPaymentFlowAvailable())) {
            PaymentCalcUtils.addWalletToAddMoneyOptions(cJPayMethodResponse);
            PaymentCalcUtils.addGiftVoucher(cJPayMethodResponse);
        }
        buildRiskConvenienceFeeMap();
        if (MerchantBL.getMerchantInstance().isAppInvoke() || getInstance().isSubsCriptionFlow() || MerchantBL.getMerchantInstance().isTransparentAppInvoke()) {
            SDKUtils.setMerchantDetails(cJPayMethodResponse);
        }
    }

    public void setRiskConvFeeData(List<RiskConvFeeModel> list) {
        this.riskConvFeeModel = list;
    }

    public void setRupayCreditCard(boolean z10) {
        this.isRupayCreditCard = z10;
    }

    public void setSavedCardVault(SavedCardVault savedCardVault) {
        this.savedCardVault = savedCardVault;
    }

    public void setSdkName(String str) {
        this.sdkName = str;
    }

    public void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public void setSecurityShieldVerifiedForPostpaid(boolean z10) {
        this.isSecurityShieldVerifiedForPostpaid = z10;
    }

    public void setSelectedInstrument(SelectedInstrument selectedInstrument) {
        this.selectedInstrument = selectedInstrument;
    }

    public void setSelectedMandateBank(String str) {
        this.selectedMandateBank = str;
    }

    public void setSelectedPaymentMode(String str) {
        this.selectedPaymentMode = str;
    }

    public void setServer(Server server) {
        this.server = server;
    }

    public void setSetPinMtactivityResultLauncher(by9d0b1.AAnYcst aAnYcst) {
        this.setPinMtactivityResultLauncher = aAnYcst;
    }

    public void setShouldContinueReactivation(boolean z10) {
        this.shouldContinueReactivation = z10;
    }

    public void setSimplifiedPaymentsOffer(SimplifiedUnifiedOffers.PromoDetails promoDetails) {
        this.simplifiedPaymentsOffer = promoDetails;
    }

    public void setSingleInstrumentFlow(boolean z10) {
        this.isSingleInstrumentFlow = z10;
    }

    public void setStaticQrFlow(boolean z10) {
        this.isStaticQrFlow = z10;
    }

    public void setStoreCashRedeemPoints(double d10) {
        this.storeCashRedeemPoints = d10;
    }

    public void setSubsCriptionFlow(boolean z10) {
        this.isSubsCriptionFlow = z10;
        GAEventUtils.INSTANCE.setGaFlowType(z10 ? SDKConstants.GA_FLOWTYPE_SUBSCRIPTION : SDKConstants.GA_FLOWTYPE_ONE_TIME);
    }

    public void setSubscriptionFirstSelected(boolean z10) {
        this.isSubscriptionFirstSelected = z10;
    }

    public void setSubventionProvider(ISubventionProvider iSubventionProvider) {
        this.subventionProvider = iSubventionProvider;
        this.isMultiItemEmiFlow = true;
    }

    public void setSyncErrorCount(int i10) {
        this.syncErrorCount = i10;
    }

    public void setTimeOfEnteringPGPage(long j10) {
        this.timeOfEnteringPGPage = j10;
    }

    public void setTimeStampAtHashGeneration(String str) {
        this.timeStampAtHashGeneration = str;
    }

    public void setToCreateOrderPaytmSdk(boolean z10) {
        this.isToCreateOrderPaytmSdk = z10;
    }

    public void setTransactionProcessing(boolean z10) {
        this.isTransactionProcessing = z10;
    }

    public void setTransactionResponseRequired(boolean z10) {
        this.isTransactionResponseRequired = z10;
    }

    public void setTranscationStatusResponse(String str) {
        this.transcationStatusResponse = str;
    }

    public void setTwoFaEventSent(boolean z10) {
        this.isTwoFaEventSent = z10;
    }

    public void setUpiCCLimitInfo(Pair<String, String> pair) {
        this.upiCCLimitInfo = pair;
    }

    public void setUpiCreditLineRemainingLimit(Pair<String, String> pair) {
        this.upiCreditLineLimitInfo = pair;
    }

    public void setUpiLiteLimitInfo(Pair<String, String> pair) {
        this.upiLiteLimitInfo = pair;
    }

    public void setUpiOnBoarded(boolean z10) {
        this.isUpiOnBoarded = z10;
    }

    public void setUpiOnBoardingActivityResultLauncher(by9d0b1.AAnYcst aAnYcst) {
        this.upiOnBoardingActivityResultLauncher = aAnYcst;
    }

    public void setUpiOptionsModel(UpiOptionsModel upiOptionsModel) {
        this.upiOptionsModel = upiOptionsModel;
    }

    public void setUpiPPIRemainingLimit(Pair<String, String> pair) {
        this.upiPPILimitInfo = pair;
    }

    public void setUpiPostpaidEligibility(NativePostpaidEligibilityResponse nativePostpaidEligibilityResponse) {
        this.upiPostpaidEligibility = nativePostpaidEligibilityResponse;
    }

    public void setUpiProfile(UpiProfile upiProfile) {
        this.upiProfile = upiProfile;
    }

    public void setUpiPushCustomSDKFlow(boolean z10) {
        this.isCustSdkUpiPush = z10;
    }

    public void setVerticalName(String str) {
        this.verticalName = str;
    }

    public void setVisaOneClickEnabledGTM(boolean z10) {
        this.visaOneClickEnabledGTM = z10;
    }

    public void setWalletChecked(boolean z10) {
        this.isWalletChecked = z10;
    }

    public void setWalletDisbledDueToBalance(boolean z10) {
        this.isWalletDisbledDueToBalance = z10;
    }

    public void setWalletInDisabledCategory(boolean z10) {
        this.isWalletInDisabledCategory = z10;
    }

    public void setWalletInactiveForNewUserFlow(boolean z10) {
        this.isWalletInactiveForNewUserFlow = z10;
    }

    public void setWalletPreferredFlow(String str) {
        this.walletPreferredFlow = str;
    }

    public void setmLocationEventsListener(LocationEventsListener locationEventsListener) {
        this.mLocationEventsListener = locationEventsListener;
    }

    public boolean shouldPostpaidBannerVisible() {
        return GTMLoader.getBoolean(SDKConstants.POSTPIAD_VISIBILITY_GTM, false);
    }

    public boolean storeCashRedeemPointsAvailable() {
        return getStoreCashRedeemPoints() > 0.0d;
    }

    public PaymentModes getInstrument(String str) {
        ArrayList<PaymentModes> paymentModes;
        MerchantPayOption merchantPayMethod = getMerchantPayMethod();
        if (merchantPayMethod == null || (paymentModes = merchantPayMethod.getPaymentModes()) == null) {
            return null;
        }
        for (PaymentModes paymentModes2 : paymentModes) {
            if (paymentModes2.getPaymentMode().equalsIgnoreCase(str) && !arePayChannelOptionsEmpty(paymentModes2)) {
                return paymentModes2;
            }
        }
        return null;
    }
}
