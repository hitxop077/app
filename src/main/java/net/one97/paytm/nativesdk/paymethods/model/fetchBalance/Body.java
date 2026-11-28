package net.one97.paytm.nativesdk.paymethods.model.fetchBalance;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.DeviceBindingConfig;
import net.one97.paytm.nativesdk.common.model.GeoLocationConfig;
import net.one97.paytm.nativesdk.common.model.PostpaidTwoFAConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class Body extends BaseDataModel {

    @SerializedName(PaymentBankConstants.PB_ACCOUNT_STATUS)
    private String accountStatus;

    @SerializedName("balanceInfo")
    private BalanceInfo balanceInfo;

    @SerializedName("deviceBinding")
    private DeviceBindingConfig deviceBinding;

    @SerializedName("displayMessage")
    private String displayMessage;

    @SerializedName("displayMessageRegional")
    private String displayMessageRegional;

    @SerializedName("enable")
    private boolean enable;

    @SerializedName("fullTnCDetails")
    private FullTnCDetails fullTnCDetails;

    @SerializedName("geoLocation")
    private GeoLocationConfig geoLocation;

    @SerializedName("infoButtonMessage")
    private String infoButtonMessage;

    @SerializedName("investmentTnCUrl")
    private String investmentTnCUrl;

    @SerializedName("isRedemptionAllowed")
    private Boolean isRedemptionAllowed = Boolean.FALSE;

    @SerializedName("kycCode")
    private String kycCode;

    @SerializedName("kycVersion")
    private String kycVersion;

    @SerializedName("mictLines")
    private ArrayList<String> mictLines;

    @SerializedName("mictLinesRegional")
    private ArrayList<String> mictLinesRegional;

    @SerializedName("partnerBankBalances")
    private ArrayList<PartnerBankBalances> partnerBankBalances;

    @SerializedName("passcodeRequired")
    private Boolean passcodeRequired;

    @SerializedName("paymentText")
    private String paymentText;

    @SerializedName("ppLenderName")
    private String ppLenderName;

    @SerializedName("ppLendingText")
    private String ppLendingText;

    @SerializedName("redeemableInvestmentBalance")
    private double redeemableInvestmentBalance;

    @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
    private ResultInfo resultInfo;

    @SerializedName(SDKConstants.TWOFA_CONFIG)
    private PostpaidTwoFAConfig twoFAConfig;

    /* JADX INFO: compiled from: Obfuscated */
    public static class FullTnCDetails {
        private String link;
        private String linkMessage;
        private String message;

        public String getLink() {
            return this.link;
        }

        public String getLinkMessage() {
            return this.linkMessage;
        }

        public String getMessage() {
            return this.message;
        }

        public void setLink(String str) {
            this.link = str;
        }

        public void setLinkMessage(String str) {
            this.linkMessage = str;
        }

        public void setMessage(String str) {
            this.message = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PartnerBankBalances {
        private String balance;
        private String interest;
        private String name;

        public String getBalance() {
            return this.balance;
        }

        public String getInterest() {
            return this.interest;
        }

        public String getName() {
            return this.name;
        }

        public void setBalance(String str) {
            this.balance = str;
        }

        public void setInterest(String str) {
            this.interest = str;
        }

        public void setName(String str) {
            this.name = str;
        }
    }

    public String getAccountStatus() {
        return this.accountStatus;
    }

    public BalanceInfo getBalanceInfo() {
        return this.balanceInfo;
    }

    public DeviceBindingConfig getDeviceBinding() {
        return this.deviceBinding;
    }

    public String getDisplayMessage() {
        return this.displayMessage;
    }

    public String getDisplayMessageRegional() {
        return TextUtils.isEmpty(this.displayMessageRegional) ? this.displayMessage : this.displayMessageRegional;
    }

    public FullTnCDetails getFullTnCDetails() {
        return this.fullTnCDetails;
    }

    public GeoLocationConfig getGeoLocationConfig() {
        return this.geoLocation;
    }

    public String getInfoButtonMessage() {
        return this.infoButtonMessage;
    }

    public String getInvestmentTnCUrl() {
        return this.investmentTnCUrl;
    }

    public String getKycCode() {
        return this.kycCode;
    }

    public String getKycVersion() {
        return this.kycVersion;
    }

    public ArrayList<String> getMictLines() {
        return this.mictLines;
    }

    public ArrayList<String> getMictLinesRegional() {
        ArrayList<String> arrayList = this.mictLinesRegional;
        return (arrayList == null || arrayList.size() == 0) ? this.mictLines : this.mictLinesRegional;
    }

    public ArrayList<PartnerBankBalances> getPartnerBankBalances() {
        return this.partnerBankBalances;
    }

    public Boolean getPasscodeRequired() {
        return this.passcodeRequired;
    }

    public String getPaymentText() {
        return this.paymentText;
    }

    public String getPpLenderName() {
        return this.ppLenderName;
    }

    public String getPpLendingText() {
        return this.ppLendingText;
    }

    public double getRedeemableInvestmentBalance() {
        return this.redeemableInvestmentBalance;
    }

    public Boolean getRedemptionAllowed() {
        return this.isRedemptionAllowed;
    }

    public ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public PostpaidTwoFAConfig getTwoFAConfig() {
        return this.twoFAConfig;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setAccountStatus(String str) {
        this.accountStatus = str;
    }

    public void setBalanceInfo(BalanceInfo balanceInfo) {
        this.balanceInfo = balanceInfo;
    }

    public void setDeviceBinding(DeviceBindingConfig deviceBindingConfig) {
        this.deviceBinding = deviceBindingConfig;
    }

    public void setDisplayMessage(String str) {
        this.displayMessage = str;
    }

    public void setDisplayMessageRegional(String str) {
        this.displayMessageRegional = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setFullTnCDetails(FullTnCDetails fullTnCDetails) {
        this.fullTnCDetails = fullTnCDetails;
    }

    public void setGeoLocationConfig(GeoLocationConfig geoLocationConfig) {
        this.geoLocation = geoLocationConfig;
    }

    public void setInfoButtonMessage(String str) {
        this.infoButtonMessage = str;
    }

    public void setInvestmentTnCUrl(String str) {
        this.investmentTnCUrl = str;
    }

    public void setKycCode(String str) {
        this.kycCode = str;
    }

    public void setKycVersion(String str) {
        this.kycVersion = str;
    }

    public void setMictLines(ArrayList<String> arrayList) {
        this.mictLines = arrayList;
    }

    public void setMictLinesRegional(ArrayList<String> arrayList) {
        this.mictLinesRegional = arrayList;
    }

    public void setPartnerBankBalances(ArrayList<PartnerBankBalances> arrayList) {
        this.partnerBankBalances = arrayList;
    }

    public void setPasscodeRequired(Boolean bool) {
        this.passcodeRequired = bool;
    }

    public void setPaymentText(String str) {
        this.paymentText = str;
    }

    public void setPpLenderName(String str) {
        this.ppLenderName = str;
    }

    public void setPpLendingText(String str) {
        this.ppLendingText = str;
    }

    public void setRedeemableInvestmentBalance(double d10) {
        this.redeemableInvestmentBalance = d10;
    }

    public void setRedemptionAllowed(Boolean bool) {
        this.isRedemptionAllowed = bool;
    }

    public void setResultInfo(ResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }

    public void setTwoFAConfig(PostpaidTwoFAConfig postpaidTwoFAConfig) {
        this.twoFAConfig = postpaidTwoFAConfig;
    }

    public String toString() {
        return "ClassPojo [balanceInfo = " + this.balanceInfo + ", resultInfo = " + this.resultInfo + "]";
    }
}
