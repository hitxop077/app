package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionBanks;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.SubventionDetails;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.MandateAccountDetails;
import net.one97.paytm.nativesdk.common.model.itemBasedPaymentOffers.PaymentOffersV2;
import net.one97.paytm.nativesdk.common.model.lightWeightUnified.UnifiedOfferLightWeight;
import net.one97.paytm.nativesdk.common.model.merchantStatus.CashierAdditionalInfoModel;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Body extends BaseDataModel {

    @SerializedName(SDKConstants.KEY_ACCESS_TOKEN_VALUE)
    private String accessTokenValue;

    @SerializedName("addMoneyMerchantDetails")
    private MerchantDetails addMoneyMerchantDetails;

    @SerializedName("addMoneyPayOption")
    private GroupedMerchantPayOption addMoneyPayOption;

    @SerializedName("appInvokeDevice")
    private String appInvokeDevice;

    @SerializedName("authModes")
    private String[] authModes;

    @SerializedName("binDetail")
    private BinDetail binDetail;

    @SerializedName("cashierAccountNumber")
    private String cashierAccountNumber;

    @SerializedName("cashierAdditionalInfo")
    private CashierAdditionalInfoModel cashierAdditionalInfo;

    @SerializedName("ccOnUPIAllowed")
    private Boolean ccOnUPIAllowed;

    @SerializedName("ccOnUPIAllowedForAddNPay")
    private Boolean ccOnUPIAllowedForAddNPay;

    @SerializedName("downTimeBankInfo")
    private DownTimeBankInfo downTimeBankInfo;

    @SerializedName("emiBankDetails")
    private List<EmiSubventionBanks> emiSubventionBanks;

    @SerializedName("errorMessage")
    private String errorMessage;

    @SerializedName("errorMessageRegional")
    private String errorMessageRegional;

    @SerializedName("groupPayOptionsPriorities")
    private GroupPayOptionsPriorities groupPayOptionsPriorities;

    @SerializedName("groupedAddMoneyPayOption")
    private GroupedMerchantPayOption groupedAddMoneyPayOption;

    @SerializedName("groupedMerchantPayOption")
    private GroupedMerchantPayOption groupedMerchantPayOption;

    @SerializedName("hasLowSuccessRate")
    private HasLowSuccess hasLowSuccessRate;

    @SerializedName("iconBaseUrl")
    private String iconBaseUrl;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("isEmiAvailable")
    private Boolean isEmiAvailable;

    @SerializedName("isHybridDisabled")
    private boolean isHybridDisabled;

    @SerializedName("isSubscriptionAvailable")
    private boolean isSubscriptionAvailable;

    @SerializedName("paymentOffersV2")
    private PaymentOffersV2 itemBasedPaymentOffers;

    @SerializedName("link")
    private Link link;

    @SerializedName("mandateAccountDetails")
    private MandateAccountDetails mandateAccountDetails;

    @SerializedName("captureMandateAuthMode")
    private Boolean mandateAuthModeEnabled;

    @SerializedName("merchantDetails")
    private MerchantDetails merchantDetails;

    @SerializedName("merchantLimitInfo")
    private MerchantLimitInfo merchantLimitInfo;

    @SerializedName("merchantPayOption")
    private GroupedMerchantPayOption merchantPayOption;

    @SerializedName("nativeJsonRequestSupported")
    private boolean nativeJsonRequestSupported;

    @SerializedName("oneClickMaxAmount")
    private String oneClickMaxAmount;

    @SerializedName("oneClickSupported")
    private boolean oneClickSupported;

    @SerializedName("orderAmount")
    private String orderAmount;

    @SerializedName("otpAuthorised")
    private boolean otpAuthorised;

    @SerializedName("payerAccountNumbers")
    private String payerAccountNumbers;

    @SerializedName("paymentFlow")
    private String paymentFlow;

    @SerializedName("paymentOffers")
    private ArrayList<PaymentOffer> paymentOffers;

    @SerializedName("pcfEnabled")
    private boolean pcfEnabled;

    @SerializedName(SDKConstants.FEE_RATE_PREPAID_CARD_CHECK)
    private boolean prepaidCard;

    @SerializedName(SDKConstants.PRODUCT_CODE)
    private String productCode;

    @SerializedName("promoCodeData")
    private PromoCodeData promoCodeData;

    @SerializedName("remainingLimit")
    private String remainingLimit;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private ResultInfo resultInfo;

    @SerializedName("riskConvenienceFee")
    private ArrayList<RiskConvenienceFeeItem> riskConvenienceFee;

    @SerializedName("simplifiedUnifiedOffers")
    private SimplifiedUnifiedOffers simplifiedUnifiedOffers;

    @SerializedName("subscriptionDetail")
    private SubscriptionDetailsInfo subscriptionDetailsInfo;

    @SerializedName("subventionDetails")
    private SubventionDetails subventionDetails;

    @SerializedName("superCashOffers")
    private SuperCashOffer superCashOffers;

    @SerializedName("supportedCardSubTypes")
    private String[] supportedCardSubTypes;

    @SerializedName("supportedPaymentFlows")
    private ArrayList<String> supportedPaymentFlows;

    @SerializedName("tenuresForOrOffers")
    private List<TenuresForOrOffers> tenuresForOrOffers;

    @SerializedName("ultimateBeneficiaryDetails")
    private UltimateBeneficiaryDetails ultimateBeneficiaryDetails;

    @SerializedName("unifiedOffers")
    private ArrayList<UnifiedOfferLightWeight> unifiedOffers;

    @SerializedName("upiLiteEligible")
    private boolean upiLiteEligible;

    @SerializedName("upiSubTypeMerchantEligibility")
    private ArrayList<String> upiSubTypeMerchantEligibility;

    @SerializedName("upiSubTypeMerchantEligibilityAddnPay")
    private ArrayList<String> upiSubTypeMerchantEligibilityAddnPay;

    @SerializedName("userDetails")
    private UserDetails userDetails;

    @SerializedName("walletOnly")
    private Boolean walletOnly;

    @SerializedName("isPostpaidEnabledOnMerchantAndDisabledOnUser")
    public boolean isPostpaidEnabledOnMerchantAndDisabledOnUser = false;

    @SerializedName("isAddMoneyPcfEnabled")
    private boolean isAddMoneyPcfEnabled = false;

    @SerializedName("convertToAddNPayOfferDetails")
    private ConvertToAddNPayOfferDetails convertToAddNPayOfferDetails = null;

    @SerializedName("merchantUPIVerified")
    private boolean merchantUPIVerified = true;

    @SerializedName("mandateSupportedApps")
    private List<MandateSupportedApp> mandateSupportedApps = null;
    private ArrayList<PaymentOffer> mappedPaymentOffer = null;

    /* JADX INFO: compiled from: Obfuscated */
    public class Link {
        private String accountNumber;
        private String description;
        private boolean displayWarningMessage;

        @SerializedName("edcEmiLinkPaymentDetails")
        private EdcEmiLinkPaymentDetails edcEmiLinkPaymentDetails;
        private String linkType;
        private boolean locationPopUpDisabled;
        private String logoutUrl;

        /* JADX INFO: compiled from: Obfuscated */
        public class EdcEmiLinkPaymentDetails {
            private String additionalCashback;
            private String bankCode;
            private String bankName;
            private String cardType;
            private String emiAmount;
            private String emiCashback;
            private String emiInterestRate;
            private String emiMonths;
            private String emiTotalAmount;
            private String pgPlanId;

            public EdcEmiLinkPaymentDetails() {
            }

            public String getAdditionalCashback() {
                String str = this.additionalCashback;
                return str == null ? CJRNetworkConstants.LOCATION_DEFAULT_VALUE : str;
            }

            public String getBankCode() {
                return this.bankCode;
            }

            public String getBankName() {
                return this.bankName;
            }

            public String getCardType() {
                return this.cardType;
            }

            public String getEmiAmount() {
                return this.emiAmount;
            }

            public String getEmiCashback() {
                String str = this.emiCashback;
                return str == null ? CJRNetworkConstants.LOCATION_DEFAULT_VALUE : str;
            }

            public String getEmiInterestRate() {
                return this.emiInterestRate;
            }

            public String getEmiMonths() {
                return this.emiMonths;
            }

            public String getEmiTotalAmount() {
                return this.emiTotalAmount;
            }

            public String getPgPlanId() {
                String str = this.pgPlanId;
                return str == null ? "" : str;
            }

            public void setAdditionalCashback(String str) {
                this.additionalCashback = str;
            }

            public void setBankCode(String str) {
                this.bankCode = str;
            }

            public void setBankName(String str) {
                this.bankName = str;
            }

            public void setCardType(String str) {
                this.cardType = str;
            }

            public void setEmiAmount(String str) {
                this.emiAmount = str;
            }

            public void setEmiCashback(String str) {
                this.emiCashback = str;
            }

            public void setEmiInterestRate(String str) {
                this.emiInterestRate = str;
            }

            public void setEmiMonths(String str) {
                this.emiMonths = str;
            }

            public void setEmiTotalAmount(String str) {
                this.emiTotalAmount = str;
            }

            public void setPgPlanId(String str) {
                this.pgPlanId = str;
            }
        }

        public Link() {
        }

        public String getAccountNumber() {
            return this.accountNumber;
        }

        public String getDescription() {
            return this.description;
        }

        public EdcEmiLinkPaymentDetails getEdcEmiLinkPaymentDetail() {
            return this.edcEmiLinkPaymentDetails;
        }

        public Boolean getIsPostpaidEnabledOnMerchant() {
            return Boolean.valueOf(Body.this.isPostpaidEnabledOnMerchantAndDisabledOnUser);
        }

        public String getLinkType() {
            return this.linkType;
        }

        public String getLogoutUrl() {
            return this.logoutUrl;
        }

        public boolean isDisplayWarningMessage() {
            return this.displayWarningMessage;
        }

        public boolean isLocationPopUpDisabled() {
            return this.locationPopUpDisabled;
        }

        public void setAccountNumber(String str) {
            this.accountNumber = str;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setDisplayWarningMessage(boolean z10) {
            this.displayWarningMessage = z10;
        }

        public void setEdcEmiLinkPaymentDetails(EdcEmiLinkPaymentDetails edcEmiLinkPaymentDetails) {
            this.edcEmiLinkPaymentDetails = edcEmiLinkPaymentDetails;
        }

        public void setLinkType(String str) {
            this.linkType = str;
        }

        public void setLocationPopUpDisabled(boolean z10) {
            this.locationPopUpDisabled = z10;
        }

        public void setLogoutUrl(String str) {
            this.logoutUrl = str;
        }

        public void setPostpaidEnableOnMerchant(Boolean bool) {
            Body.this.isPostpaidEnabledOnMerchantAndDisabledOnUser = bool.booleanValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class UltimateBeneficiaryDetails {
        private String ultimateBeneficiaryName;

        public UltimateBeneficiaryDetails() {
        }

        public String getUltimateBeneficiaryName() {
            return this.ultimateBeneficiaryName;
        }

        public void setUltimateBeneficiaryName(String str) {
            this.ultimateBeneficiaryName = str;
        }
    }

    public String getAccessTokenValue() {
        return this.accessTokenValue;
    }

    public MerchantDetails getAddMoneyMerchantDetails() {
        return this.addMoneyMerchantDetails;
    }

    public GroupedMerchantPayOption getAddMoneyPayOption() {
        return this.addMoneyPayOption;
    }

    public String getAppInvokeDevice() {
        return this.appInvokeDevice;
    }

    public String[] getAuthModes() {
        return this.authModes;
    }

    public BinDetail getBinDetail() {
        return this.binDetail;
    }

    public String getCashierAccountNumber() {
        return this.cashierAccountNumber;
    }

    public CashierAdditionalInfoModel getCashierAdditionalInfo() {
        return this.cashierAdditionalInfo;
    }

    public Boolean getCcOnUPIAllowed() {
        return this.ccOnUPIAllowed;
    }

    public Boolean getCcOnUPIAllowedForAddNPay() {
        return this.ccOnUPIAllowedForAddNPay;
    }

    public ConvertToAddNPayOfferDetails getConvertToAddNPayOfferDetails() {
        return this.convertToAddNPayOfferDetails;
    }

    public DownTimeBankInfo getDownTimeBankInfo() {
        return this.downTimeBankInfo;
    }

    public Boolean getEmiAvailable() {
        return this.isEmiAvailable;
    }

    public List<EmiSubventionBanks> getEmiSubventionBanks() {
        return this.emiSubventionBanks;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getErrorMessageRegional() {
        return TextUtils.isEmpty(this.errorMessageRegional) ? this.errorMessage : this.errorMessageRegional;
    }

    public GroupPayOptionsPriorities getGroupPayOptionsPriorities() {
        return this.groupPayOptionsPriorities;
    }

    public GroupedMerchantPayOption getGroupedAddMoneyPayOption() {
        return this.groupedAddMoneyPayOption;
    }

    public GroupedMerchantPayOption getGroupedMerchantPayOption() {
        return this.groupedMerchantPayOption;
    }

    public HasLowSuccess getHasLowSuccessRate() {
        return this.hasLowSuccessRate;
    }

    public String getIconBaseUrl() {
        return this.iconBaseUrl;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public boolean getIsSubscriptionAvailable() {
        return this.isSubscriptionAvailable;
    }

    public PaymentOffersV2 getItemBasedPaymentOffers() {
        return this.itemBasedPaymentOffers;
    }

    public Link getLink() {
        return this.link;
    }

    public MandateAccountDetails getMandateAccountDetails() {
        return this.mandateAccountDetails;
    }

    public Boolean getMandateAuthModeEnabled() {
        return this.mandateAuthModeEnabled;
    }

    public List<MandateSupportedApp> getMandateSupportedApps() {
        return this.mandateSupportedApps;
    }

    public MerchantDetails getMerchantDetails() {
        return this.merchantDetails;
    }

    public MerchantLimitInfo getMerchantLimitInfo() {
        return this.merchantLimitInfo;
    }

    public GroupedMerchantPayOption getMerchantPayOption() {
        return this.merchantPayOption;
    }

    public String getOneClickMaxAmount() {
        return this.oneClickMaxAmount;
    }

    public String getOrderAmount() {
        return this.orderAmount;
    }

    public String getPayerAccountNumbers() {
        return this.payerAccountNumbers;
    }

    public String getPaymentFlow() {
        return this.paymentFlow;
    }

    public ArrayList<PaymentOffer> getPaymentOffers() {
        ArrayList<UnifiedOfferLightWeight> arrayList;
        PaymentOffersV2 paymentOffersV2 = this.itemBasedPaymentOffers;
        if (paymentOffersV2 != null && OfferPromoUtils.hasItemBasedPaymentOffers(paymentOffersV2)) {
            if (this.mappedPaymentOffer == null) {
                this.mappedPaymentOffer = OfferPromoUtils.mapPaymentOfferV2ToPaymentOffers(this.itemBasedPaymentOffers);
            }
            return this.mappedPaymentOffer;
        }
        ArrayList<PaymentOffer> arrayList2 = this.paymentOffers;
        if ((arrayList2 == null || arrayList2.isEmpty()) && (arrayList = this.unifiedOffers) != null && !arrayList.isEmpty()) {
            ArrayList<PaymentOffer> arrayList3 = new ArrayList<>();
            this.paymentOffers = arrayList3;
            arrayList3.addAll(OfferPromoUtils.getFlattenUnifiedOffer(this.unifiedOffers));
        }
        return this.paymentOffers;
    }

    public String getProductCode() {
        return this.productCode;
    }

    public PromoCodeData getPromoCodeData() {
        return this.promoCodeData;
    }

    public String getRemainingLimit() {
        return this.remainingLimit;
    }

    public ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public ArrayList<RiskConvenienceFeeItem> getRiskConvenienceFee() {
        return this.riskConvenienceFee;
    }

    public SimplifiedUnifiedOffers getSimplifiedUnifiedOffers() {
        return this.simplifiedUnifiedOffers;
    }

    public SubscriptionDetailsInfo getSubscriptionDetailsInfo() {
        return this.subscriptionDetailsInfo;
    }

    public SubventionDetails getSubventionDetails() {
        return this.subventionDetails;
    }

    public SuperCashOffer getSuperCashOffers() {
        return this.superCashOffers;
    }

    public String[] getSupportedCardSubTypes() {
        return this.supportedCardSubTypes;
    }

    public ArrayList<String> getSupportedPaymentFlows() {
        return this.supportedPaymentFlows;
    }

    public List<TenuresForOrOffers> getTenuresForOrOffers() {
        return this.tenuresForOrOffers;
    }

    public UltimateBeneficiaryDetails getUltimateBeneficiaryDetails() {
        return this.ultimateBeneficiaryDetails;
    }

    public ArrayList<UnifiedOfferLightWeight> getUnifiedOffers() {
        return this.unifiedOffers;
    }

    public ArrayList<String> getUpiSubTypeMerchantEligibility() {
        return this.upiSubTypeMerchantEligibility;
    }

    public ArrayList<String> getUpiSubTypeMerchantEligibilityAddnPay() {
        return this.upiSubTypeMerchantEligibilityAddnPay;
    }

    public UserDetails getUserDetails() {
        return this.userDetails;
    }

    public boolean isAddMoneyPcfEnabled() {
        return this.isAddMoneyPcfEnabled;
    }

    public boolean isHybridDisabled() {
        return this.isHybridDisabled;
    }

    public boolean isMerchantUPIVerified() {
        return this.merchantUPIVerified;
    }

    public boolean isNativeJsonRequestSupported() {
        return this.nativeJsonRequestSupported;
    }

    public boolean isOneClickSupported() {
        return this.oneClickSupported;
    }

    public boolean isOtpAuthorised() {
        return this.otpAuthorised;
    }

    public boolean isPcfEnabled() {
        return this.pcfEnabled;
    }

    public boolean isPrepaidCard() {
        return this.prepaidCard;
    }

    public boolean isUpiLiteEligible() {
        return this.upiLiteEligible;
    }

    public boolean isWalletOnly() {
        Boolean bool = this.walletOnly;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public void setAddMoneyPayOption(GroupedMerchantPayOption groupedMerchantPayOption) {
        this.addMoneyPayOption = groupedMerchantPayOption;
    }

    public void setAppInvokeDevice(String str) {
        this.appInvokeDevice = str;
    }

    public void setAuthModes(String[] strArr) {
        this.authModes = strArr;
    }

    public void setBinDetail(BinDetail binDetail) {
        this.binDetail = binDetail;
    }

    public void setCashierAccountNumber(String str) {
        this.cashierAccountNumber = str;
    }

    public void setCashierAdditionalInfo(CashierAdditionalInfoModel cashierAdditionalInfoModel) {
        this.cashierAdditionalInfo = cashierAdditionalInfoModel;
    }

    public void setCcOnUPIAllowed(Boolean bool) {
        this.ccOnUPIAllowed = bool;
    }

    public void setCcOnUPIAllowedForAddNPay(Boolean bool) {
        this.ccOnUPIAllowedForAddNPay = bool;
    }

    public void setConvertToAddNPayOfferDetails(ConvertToAddNPayOfferDetails convertToAddNPayOfferDetails) {
        this.convertToAddNPayOfferDetails = convertToAddNPayOfferDetails;
    }

    public void setDownTimeBankInfo(DownTimeBankInfo downTimeBankInfo) {
        this.downTimeBankInfo = downTimeBankInfo;
    }

    public void setEmiAvailable(Boolean bool) {
        this.isEmiAvailable = bool;
    }

    public void setEmiSubventionBanks(List<EmiSubventionBanks> list) {
        this.emiSubventionBanks = list;
    }

    public void setErrorMessageRegional(String str) {
        this.errorMessageRegional = str;
    }

    public void setGroupPayOptionsPriorities(GroupPayOptionsPriorities groupPayOptionsPriorities) {
        this.groupPayOptionsPriorities = groupPayOptionsPriorities;
    }

    public void setGroupedAddMoneyPayOption(GroupedMerchantPayOption groupedMerchantPayOption) {
        this.groupedAddMoneyPayOption = groupedMerchantPayOption;
    }

    public void setGroupedMerchantPayOption(GroupedMerchantPayOption groupedMerchantPayOption) {
        this.groupedMerchantPayOption = groupedMerchantPayOption;
    }

    public void setHasLowSuccessRate(HasLowSuccess hasLowSuccess) {
        this.hasLowSuccessRate = hasLowSuccess;
    }

    public void setIconBaseUrl(String str) {
        this.iconBaseUrl = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setItemBasedPaymentOffers(PaymentOffersV2 paymentOffersV2) {
        this.itemBasedPaymentOffers = paymentOffersV2;
    }

    public void setLink(Link link) {
        this.link = link;
    }

    public void setMandateAccountDetails(MandateAccountDetails mandateAccountDetails) {
        this.mandateAccountDetails = mandateAccountDetails;
    }

    public void setMandateAuthModeEnabled(Boolean bool) {
        this.mandateAuthModeEnabled = bool;
    }

    public void setMerchantDetails(MerchantDetails merchantDetails) {
        this.merchantDetails = merchantDetails;
    }

    public void setMerchantPayOption(GroupedMerchantPayOption groupedMerchantPayOption) {
        this.merchantPayOption = groupedMerchantPayOption;
    }

    public void setMerchantUPIVerified(boolean z10) {
        this.merchantUPIVerified = z10;
    }

    public void setNativeJsonRequestSupported(boolean z10) {
        this.nativeJsonRequestSupported = z10;
    }

    public void setOneClickMaxAmount(String str) {
        this.oneClickMaxAmount = str;
    }

    public void setOneClickSupported(boolean z10) {
        this.oneClickSupported = z10;
    }

    public void setOtpAuthorised(boolean z10) {
        this.otpAuthorised = z10;
    }

    public void setPayerAccountNumbers(String str) {
        this.payerAccountNumbers = str;
    }

    public void setPaymentFlow(String str) {
        this.paymentFlow = str;
    }

    public void setPaymentOffers(ArrayList<PaymentOffer> arrayList) {
        this.paymentOffers = arrayList;
    }

    public void setPcfEnabled(boolean z10) {
        this.pcfEnabled = z10;
    }

    public void setPrepaidCard(boolean z10) {
        this.prepaidCard = z10;
    }

    public void setPromoCodeData(PromoCodeData promoCodeData) {
        this.promoCodeData = promoCodeData;
    }

    public void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public void setRiskConvenienceFee(ArrayList<RiskConvenienceFeeItem> arrayList) {
        this.riskConvenienceFee = arrayList;
    }

    public void setSimplifiedUnifiedOffers(SimplifiedUnifiedOffers simplifiedUnifiedOffers) {
        this.simplifiedUnifiedOffers = simplifiedUnifiedOffers;
    }

    public void setSubscriptionDetailsInfo(SubscriptionDetailsInfo subscriptionDetailsInfo) {
        this.subscriptionDetailsInfo = subscriptionDetailsInfo;
    }

    public void setSubventionDetails(SubventionDetails subventionDetails) {
        this.subventionDetails = subventionDetails;
    }

    public void setSupportedCardSubTypes(String[] strArr) {
        this.supportedCardSubTypes = strArr;
    }

    public void setSupportedPaymentFlows(ArrayList<String> arrayList) {
        this.supportedPaymentFlows = arrayList;
    }

    public void setTenuresForOrOffers(List<TenuresForOrOffers> list) {
        this.tenuresForOrOffers = list;
    }

    public void setUltimateBeneficiaryDetails(UltimateBeneficiaryDetails ultimateBeneficiaryDetails) {
        this.ultimateBeneficiaryDetails = ultimateBeneficiaryDetails;
    }

    public void setUnifiedOffers(ArrayList<UnifiedOfferLightWeight> arrayList) {
        this.unifiedOffers = arrayList;
    }

    public void setUpiLiteEligible(boolean z10) {
        this.upiLiteEligible = z10;
    }

    public void setUpiSubTypeMerchantEligibility(ArrayList<String> arrayList) {
        this.upiSubTypeMerchantEligibility = arrayList;
    }

    public void setUpiSubTypeMerchantEligibilityAddnPay(ArrayList<String> arrayList) {
        this.upiSubTypeMerchantEligibilityAddnPay = arrayList;
    }

    public void setUserDetails(UserDetails userDetails) {
        this.userDetails = userDetails;
    }

    public String toString() {
        return "ClassPojo [addMoneyPayOption = " + this.addMoneyPayOption + ", merchantPayOption = " + this.merchantPayOption + ", paymentFlow = " + this.paymentFlow + ", resultInfo = " + this.resultInfo + "]";
    }
}
