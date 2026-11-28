package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Comparator;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PayChannelOptions extends BaseDataModel {
    public static Comparator<PayChannelOptions> channelNameComparator = new Comparator<PayChannelOptions>() { // from class: net.one97.paytm.nativesdk.common.model.PayChannelOptions.1
        @Override // java.util.Comparator
        public int compare(PayChannelOptions payChannelOptions, PayChannelOptions payChannelOptions2) {
            return payChannelOptions.getChannelName().toUpperCase().compareTo(payChannelOptions2.getChannelName().toUpperCase());
        }
    };

    @SerializedName("_isFromEmi")
    private boolean _isFromEmi;

    @SerializedName("balanceInfo")
    private BalanceInfo balanceInfo;

    @SerializedName("bankData")
    private BankData bankData;

    @SerializedName("bankLogoUrl")
    private String bankLogoUrl;

    @SerializedName("bankNameToShow")
    private String bankNameToShow;

    @SerializedName("channelCode")
    private String channelCode;

    @SerializedName("channelDisplayName")
    private String channelDisplayName;

    @SerializedName("channelName")
    private String channelName;

    @SerializedName("channelNameRegional")
    private String channelNameRegional;

    @SerializedName("convFeeText")
    private String convFeeText;

    @SerializedName("downTimeBankInfo")
    private DownTimeBankInfo downTimeBankInfo;

    @SerializedName("emiType")
    private String emiType;

    @SerializedName("hasLowSuccess")
    private HasLowSuccess hasLowSuccess;

    @SerializedName("hybridPaymentOffer")
    private ApplyPromoResponse.PaymentOffer hybridPaymentOffer;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("isDisabled")
    private IsDisabled isDisabled;

    @SerializedName("isHybridDisabled")
    private Boolean isHybridDisabled;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName("isSubvention")
    private boolean isSubvention;

    @SerializedName("mandateBankCode")
    private String mandateBankCode;

    @SerializedName("mandateMode")
    private String mandateMode;

    @SerializedName("maxAmount")
    @Expose
    private AccountBalance maxAmount;

    @SerializedName("minAmount")
    @Expose
    private AccountBalance minAmount;

    @SerializedName("mode")
    private String mode;

    @SerializedName("isOnboarded")
    private boolean onboarded;

    @SerializedName("paymentOffer")
    private ApplyPromoResponse.PaymentOffer paymentOffer;

    @SerializedName("storeCashBalanceInfo")
    private StoreCashBalanceInfo storeCashBalanceInfo;

    @SerializedName("templateId")
    @Expose
    private String templateId;

    @SerializedName(SDKConstants.TWOFA_CONFIG)
    private TwoFAConfig twoFAConfig;

    @SerializedName("isWhitelisted")
    private boolean whitelisted;

    @SerializedName("showCheckingOffer")
    public boolean showCheckingOffer = false;

    @SerializedName("showCheckingConvenienceFee")
    public boolean showCheckingConvenienceFee = false;

    @SerializedName("mandateAuthMode")
    private List<String> mandateAuthMode = null;

    public BalanceInfo getBalanceInfo() {
        return this.balanceInfo;
    }

    public BankData getBankData() {
        return this.bankData;
    }

    public String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public String getBankNameToShow() {
        return this.bankNameToShow;
    }

    public String getChannelCode() {
        return this.channelCode;
    }

    public String getChannelDisplayName() {
        return this.channelDisplayName;
    }

    public String getChannelName() {
        String str = this.channelName;
        if (str == null) {
            return this.channelCode;
        }
        return TextUtils.isEmpty(str.trim()) ? this.channelCode : this.channelName.trim();
    }

    public String getChannelNameRegional() {
        return TextUtils.isEmpty(this.channelNameRegional) ? this.channelName : this.channelNameRegional;
    }

    public DownTimeBankInfo getDownTimeBankInfo() {
        return this.downTimeBankInfo;
    }

    public String getEmiType() {
        return this.emiType;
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

    public Boolean getIsHybridDisabled() {
        return this.isHybridDisabled;
    }

    public List<String> getMandateAuthMode() {
        return this.mandateAuthMode;
    }

    public String getMandateBankCode() {
        return this.mandateBankCode;
    }

    public String getMandateMode() {
        return this.mandateMode;
    }

    public AccountBalance getMaxAmount() {
        return this.maxAmount;
    }

    public AccountBalance getMinAmount() {
        return this.minAmount;
    }

    public String getMode() {
        return this.mode;
    }

    public StoreCashBalanceInfo getStoreCashBalanceInfo() {
        return this.storeCashBalanceInfo;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public TwoFAConfig getTwoFAConfig() {
        return this.twoFAConfig;
    }

    public boolean isFromEmi() {
        return this._isFromEmi;
    }

    public boolean isOnboarded() {
        return this.onboarded;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isSubvention() {
        return this.isSubvention;
    }

    public boolean isWhitelisted() {
        return this.whitelisted;
    }

    public void setBalanceInfo(BalanceInfo balanceInfo) {
        this.balanceInfo = balanceInfo;
    }

    public void setBankData(BankData bankData) {
        this.bankData = bankData;
    }

    public void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public void setBankNameToShow(String str) {
        this.bankNameToShow = str;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }

    public void setChannelDisplayName(String str) {
        this.channelDisplayName = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setChannelNameRegional(String str) {
        this.channelNameRegional = str;
    }

    public void setDownTimeBankInfo(DownTimeBankInfo downTimeBankInfo) {
        this.downTimeBankInfo = downTimeBankInfo;
    }

    public void setEmiType(String str) {
        this.emiType = str;
    }

    public void setFromEmi(boolean z10) {
        this._isFromEmi = z10;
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

    public void setIsHybridDisabled(Boolean bool) {
        this.isHybridDisabled = bool;
    }

    public void setMandateAuthMode(List<String> list) {
        this.mandateAuthMode = list;
    }

    public void setMandateBankCode(String str) {
        this.mandateBankCode = str;
    }

    public void setMandateMode(String str) {
        this.mandateMode = str;
    }

    public void setMaxAmount(AccountBalance accountBalance) {
        this.maxAmount = accountBalance;
    }

    public void setMinAmount(AccountBalance accountBalance) {
        this.minAmount = accountBalance;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setOnboarded(boolean z10) {
        this.onboarded = z10;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setStoreCashBalanceInfo(StoreCashBalanceInfo storeCashBalanceInfo) {
        this.storeCashBalanceInfo = storeCashBalanceInfo;
    }

    public void setSubvention(boolean z10) {
        this.isSubvention = z10;
    }

    public void setWhitelisted(boolean z10) {
        this.whitelisted = z10;
    }

    public String toString() {
        return "ClassPojo [isDisabled = " + this.isDisabled + ", channelName = " + this.channelName + ", channelCode = " + this.channelCode + ", iconUrl = " + this.iconUrl + ", hasLowSuccess = " + this.hasLowSuccess + "]";
    }
}
