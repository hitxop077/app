package net.one97.paytm.nativesdk.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedInstruments extends BaseDataModel implements Parcelable {
    public static final Parcelable.Creator<SavedInstruments> CREATOR = new Parcelable.Creator<SavedInstruments>() { // from class: net.one97.paytm.nativesdk.common.model.SavedInstruments.1
        @Override // android.os.Parcelable.Creator
        public SavedInstruments createFromParcel(Parcel parcel) {
            return new SavedInstruments(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SavedInstruments[] newArray(int i10) {
            return new SavedInstruments[i10];
        }
    };

    @SerializedName("assetType")
    private String assetType;

    @SerializedName("authModes")
    private String[] authModes;

    @SerializedName("bankLogoUrl")
    private String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("bankNameRegional")
    private String bankNameRegional;

    @SerializedName("cardDetails")
    private CardDetails cardDetails;

    @SerializedName("cardType")
    private String cardType;

    @SerializedName("cardTypeRegional")
    private String cardTypeRegional;

    @SerializedName("channelCode")
    private String channelCode;

    @SerializedName("channelName")
    private String channelName;

    @SerializedName("cnMax")
    private Integer cnMax;

    @SerializedName(SDKConstants.FEE_RATE_CORPORATE_CARD_CHECK)
    private boolean corporateCard;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("displayNameRegional")
    private String displayNameRegional;

    @SerializedName("downTimeBankInfo")
    private DownTimeBankInfo downTimeBankInfo;

    @SerializedName("emiDetails")
    private EmiDetails emiDetails;

    @SerializedName("gcin")
    private String gcin;
    private Integer groupPriority;

    @SerializedName("hasLowSuccess")
    private HasLowSuccess hasLowSuccess;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("isCardCoBranded")
    private boolean isCardCoBranded;

    @SerializedName("isCardCoft")
    private boolean isCardCoft;

    @SerializedName("isCoftPaymentSupported")
    private boolean isCoftPaymentSupported;

    @SerializedName("isDisabled")
    private IsDisabled isDisabled;

    @SerializedName("isEligibleForCoft")
    private boolean isEligibleForCoft;

    @SerializedName("isEmiAvailable")
    private boolean isEmiAvailable;

    @SerializedName("isEmiHybridDisabled")
    private boolean isEmiHybridDisabled;

    @SerializedName("isHybridDisabled")
    private boolean isHybridDisabled;

    @SerializedName("isPasskeyEligible")
    private boolean isPasskeyEligible;

    @SerializedName("issuingBank")
    private String issuingBank;

    @SerializedName("issuingBankCode")
    private String issuingBankCode;

    @SerializedName("issuingBankRegional")
    private String issuingBankRegional;

    @SerializedName("maxAmount")
    @Expose
    private AccountBalance maxAmount;

    @SerializedName("minAmount")
    @Expose
    private AccountBalance minAmount;

    @SerializedName("oneClickSupported")
    private boolean oneClickSupported;

    @SerializedName("paymentOfferDetails")
    private PaymentOfferDetails paymentOfferDetails;

    @SerializedName("paymentOfferDetailsV2")
    private PaymentOfferDetailsV2 paymentOfferDetailsV2;

    @SerializedName(SDKConstants.FEE_RATE_PREPAID_CARD_CHECK)
    private boolean prepaidCard;

    @SerializedName("priority")
    @Expose
    private String priority;

    @SerializedName("remainingLimit")
    private String remainingLimit;

    @SerializedName("savedCardEmisubventionDetail")
    @Expose
    private SavedCardEmisubventionDetailNew savedCardEmiSubventionDetail;

    @SerializedName("selectedAuthMode")
    private String selectedAuthMode;

    @SerializedName("subventionType")
    private String subventionType;

    @SerializedName("unifiedOffers")
    private ArrayList<UnifiedOffer> unifiedOffer;

    public SavedInstruments() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAssetType() {
        return this.assetType;
    }

    public String[] getAuthModes() {
        return this.authModes;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getBankNameRegional() {
        return !TextUtils.isEmpty(this.bankNameRegional) ? this.bankNameRegional : this.bankName;
    }

    public CardDetails getCardDetails() {
        return this.cardDetails;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getCardTypeRegional() {
        return !TextUtils.isEmpty(this.cardTypeRegional) ? this.cardTypeRegional : this.cardType;
    }

    public String getChannelCode() {
        return this.channelCode;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public Integer getCnMax() {
        return this.cnMax;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getDisplayNameRegional() {
        return !TextUtils.isEmpty(this.displayNameRegional) ? this.displayNameRegional : this.displayName;
    }

    public DownTimeBankInfo getDownTimeBankInfo() {
        return this.downTimeBankInfo;
    }

    public EmiDetails getEmiDetails() {
        return this.emiDetails;
    }

    public String getGcin() {
        return this.gcin;
    }

    public Integer getGroupPriority() {
        return this.groupPriority;
    }

    public HasLowSuccess getHasLowSuccess() {
        return this.hasLowSuccess;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public IsDisabled getIsDisabled() {
        return this.isDisabled;
    }

    public String getIssuingBank() {
        return this.issuingBank;
    }

    public String getIssuingBankCode() {
        return this.issuingBankCode;
    }

    public String getIssuingBankRegional() {
        return TextUtils.isEmpty(this.issuingBankRegional) ? this.issuingBank : this.issuingBankRegional;
    }

    public AccountBalance getMaxAmount() {
        return this.maxAmount;
    }

    public AccountBalance getMinAmount() {
        return this.minAmount;
    }

    public PaymentOfferDetails getPaymentOfferDetails() {
        return this.paymentOfferDetails;
    }

    public PaymentOfferDetailsV2 getPaymentOfferDetailsV2() {
        return this.paymentOfferDetailsV2;
    }

    public String getPriority() {
        return this.priority;
    }

    public String getRemainingLimit() {
        return this.remainingLimit;
    }

    public SavedCardEmisubventionDetailNew getSavedCardEmiSubventionDetail() {
        return this.savedCardEmiSubventionDetail;
    }

    public String getSelectedAuthMode() {
        return this.selectedAuthMode;
    }

    public String getSubventionType() {
        if (getSavedCardEmiSubventionDetail() != null && getSavedCardEmiSubventionDetail().getSubventionType() != null) {
            this.subventionType = getSavedCardEmiSubventionDetail().getSubventionType();
        }
        return this.subventionType;
    }

    public ArrayList<UnifiedOffer> getUnifiedOffer() {
        return this.unifiedOffer;
    }

    public String getbankLogoUrl() {
        return this.bankLogoUrl;
    }

    public boolean isCardCoBranded() {
        return this.isCardCoBranded;
    }

    public boolean isCardCoFT() {
        return this.isCardCoft;
    }

    public boolean isCoFTPaymentSupported() {
        return this.isCoftPaymentSupported;
    }

    public boolean isCorporateCard() {
        return this.corporateCard;
    }

    public boolean isEligibleForCoFT() {
        return this.isEligibleForCoft;
    }

    public boolean isEmiAvailable() {
        return this.isEmiAvailable && SDKConstants.ASSET_TYPE_TOKEN.equalsIgnoreCase(this.assetType);
    }

    public boolean isEmiHybridDisabled() {
        return this.isEmiHybridDisabled;
    }

    public boolean isHybridDisabled() {
        return this.isHybridDisabled;
    }

    public boolean isOneClickSupported() {
        return this.oneClickSupported;
    }

    public boolean isPasskeyEligible() {
        return this.isPasskeyEligible;
    }

    public boolean isPrepaidCard() {
        return this.prepaidCard;
    }

    public void setAuthModes(String[] strArr) {
        this.authModes = strArr;
    }

    public void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setBankNameRegional(String str) {
        this.bankNameRegional = str;
    }

    public void setCardCoBranded(boolean z10) {
        this.isCardCoBranded = z10;
    }

    public void setCardDetails(CardDetails cardDetails) {
        this.cardDetails = cardDetails;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setCardTypeRegional(String str) {
        this.cardTypeRegional = str;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setDisplayNameRegional(String str) {
        this.displayNameRegional = str;
    }

    public void setDownTimeBankInfo(DownTimeBankInfo downTimeBankInfo) {
        this.downTimeBankInfo = downTimeBankInfo;
    }

    public void setEmiAvailable(boolean z10) {
        this.isEmiAvailable = z10;
    }

    public void setEmiDetails(EmiDetails emiDetails) {
        this.emiDetails = emiDetails;
    }

    public void setGcin(String str) {
        this.gcin = str;
    }

    public void setGroupPriority(Integer num) {
        this.groupPriority = num;
    }

    public void setHasLowSuccess(HasLowSuccess hasLowSuccess) {
        this.hasLowSuccess = hasLowSuccess;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIsDisabled(IsDisabled isDisabled) {
        this.isDisabled = isDisabled;
    }

    public void setIssuingBank(String str) {
        this.issuingBank = str;
    }

    public void setIssuingBankCode(String str) {
        this.issuingBankCode = str;
    }

    public void setIssuingBankRegional(String str) {
        this.issuingBankRegional = str;
    }

    public void setPasskeyEligible(boolean z10) {
        this.isPasskeyEligible = z10;
    }

    public void setPaymentOfferDetails(PaymentOfferDetails paymentOfferDetails) {
        this.paymentOfferDetails = paymentOfferDetails;
    }

    public void setPaymentOfferDetailsV2(PaymentOfferDetailsV2 paymentOfferDetailsV2) {
        this.paymentOfferDetailsV2 = paymentOfferDetailsV2;
    }

    public void setSavedCardEmiSubventionDetail(SavedCardEmisubventionDetailNew savedCardEmisubventionDetailNew) {
        this.savedCardEmiSubventionDetail = savedCardEmisubventionDetailNew;
    }

    public void setSelectedAuthMode(String str) {
        this.selectedAuthMode = str;
    }

    public void setSubventionType(String str) {
        this.subventionType = str;
    }

    public void setUnifiedOffer(ArrayList<UnifiedOffer> arrayList) {
        this.unifiedOffer = arrayList;
    }

    public String toString() {
        return "ClassPojo [isDisabled = " + this.isDisabled + ", channelName = " + this.channelName + ", emiDetails = " + this.emiDetails + ", channelCode = " + this.channelCode + ", issuingBank = " + this.issuingBank + ", iconUrl = " + this.iconUrl + ", authModes = " + this.authModes + ", hasLowSuccess = " + this.hasLowSuccess + ", cardDetails = " + this.cardDetails + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.selectedAuthMode);
        parcel.writeString(this.channelName);
        parcel.writeString(this.channelCode);
        parcel.writeString(this.issuingBankCode);
        parcel.writeString(this.issuingBank);
        parcel.writeString(this.issuingBankRegional);
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.bankLogoUrl);
        parcel.writeStringArray(this.authModes);
        parcel.writeString(this.cardType);
        parcel.writeString(this.bankName);
        parcel.writeString(this.cardTypeRegional);
        parcel.writeString(this.bankNameRegional);
        parcel.writeByte(this.isEmiAvailable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.prepaidCard ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.corporateCard ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHybridDisabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEmiHybridDisabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.oneClickSupported ? (byte) 1 : (byte) 0);
        parcel.writeString(this.subventionType);
        parcel.writeByte(this.isCardCoft ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEligibleForCoft ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCardCoBranded ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCoftPaymentSupported ? (byte) 1 : (byte) 0);
        parcel.writeString(this.priority);
        if (this.groupPriority == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.groupPriority.intValue());
        }
        parcel.writeString(this.displayName);
        parcel.writeString(this.displayNameRegional);
        parcel.writeString(this.remainingLimit);
    }

    public SavedInstruments(Parcel parcel) {
        this.selectedAuthMode = parcel.readString();
        this.channelName = parcel.readString();
        this.channelCode = parcel.readString();
        this.issuingBankCode = parcel.readString();
        this.issuingBank = parcel.readString();
        this.issuingBankRegional = parcel.readString();
        this.iconUrl = parcel.readString();
        this.bankLogoUrl = parcel.readString();
        this.authModes = parcel.createStringArray();
        this.cardType = parcel.readString();
        this.bankName = parcel.readString();
        this.cardTypeRegional = parcel.readString();
        this.bankNameRegional = parcel.readString();
        this.isEmiAvailable = parcel.readByte() != 0;
        this.prepaidCard = parcel.readByte() != 0;
        this.corporateCard = parcel.readByte() != 0;
        this.isHybridDisabled = parcel.readByte() != 0;
        this.isEmiHybridDisabled = parcel.readByte() != 0;
        this.oneClickSupported = parcel.readByte() != 0;
        this.subventionType = parcel.readString();
        this.isCardCoft = parcel.readByte() != 0;
        this.isEligibleForCoft = parcel.readByte() != 0;
        this.isCardCoBranded = parcel.readByte() != 0;
        this.isCoftPaymentSupported = parcel.readByte() != 0;
        this.priority = parcel.readString();
        if (parcel.readByte() == 0) {
            this.groupPriority = null;
        } else {
            this.groupPriority = Integer.valueOf(parcel.readInt());
        }
        this.displayName = parcel.readString();
        this.displayNameRegional = parcel.readString();
        this.remainingLimit = parcel.readString();
    }
}
