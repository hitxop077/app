package I2;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR$\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR$\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\nR$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR$\u0010)\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\b\"\u0004\b+\u0010\nR$\u0010,\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\b\"\u0004\b.\u0010\nR$\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\b\"\u0004\b1\u0010\nR$\u00102\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0006\u001a\u0004\b3\u0010\b\"\u0004\b4\u0010\nR$\u00105\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\b\"\u0004\b7\u0010\nR$\u00108\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\b\"\u0004\b:\u0010\nR$\u0010;\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\b\"\u0004\b=\u0010\nR$\u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\b\"\u0004\b@\u0010\nR$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bB\u0010D\"\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\b\"\u0004\bI\u0010\n¨\u0006J"}, d2 = {"LI2/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "lang", "Ljava/lang/String;", "getLang", "()Ljava/lang/String;", "setLang", "(Ljava/lang/String;)V", "account", "getAccount", "setAccount", "accountName", "getAccountName", "setAccountName", "accountMobile", "getAccountMobile", "setAccountMobile", CJRConstants.APP, "getApp", "setApp", "source", "getSource", "setSource", SDKConstants.KEY_SSO_TOKEN, "getSsoToken", "setSsoToken", "userType", "getUserType", "setUserType", "type", "getType", "setType", "identifier", "getIdentifier", "setIdentifier", "name", "getName", "setName", "mobileNumber", "getMobileNumber", "setMobileNumber", Constants.EVENTS_BANK_NAME, "getBankName", "setBankName", "maskedAccNo", "getMaskedAccNo", "setMaskedAccNo", "bankLogoUrl", "getBankLogoUrl", "setBankLogoUrl", HicDZW.KEY_ACC_REF_ID, "getAccRefId", "setAccRefId", "ifsc", "getIfsc", "setIfsc", "vpa", "getVpa", "setVpa", "mid", "getMid", "setMid", "", "isVerifiedMerchant", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setVerifiedMerchant", "(Ljava/lang/Boolean;)V", HicDZW.KEY_TXN_CATEGORY, "getTxnCategory", "setTxnCategory", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    @Expose
    private String accRefId;

    @SerializedName("account")
    @Expose
    private String account;

    @SerializedName("accountMobile")
    @Expose
    private String accountMobile;

    @SerializedName("accountName")
    @Expose
    private String accountName;

    @SerializedName(CJRConstants.APP)
    @Expose
    private String app;

    @SerializedName("bankLogoUrl")
    @Expose
    private String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    @Expose
    private String bankName;

    @SerializedName("identifier")
    @Expose
    private String identifier;

    @SerializedName("ifsc")
    @Expose
    private String ifsc;

    @SerializedName("isVerifiedMerchant")
    @Expose
    private Boolean isVerifiedMerchant;

    @SerializedName("lang")
    @Expose
    private String lang;

    @SerializedName("maskedAccNo")
    @Expose
    private String maskedAccNo;

    @SerializedName("mid")
    @Expose
    private String mid;

    @SerializedName("mobileNumber")
    @Expose
    private String mobileNumber;

    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("source")
    @Expose
    private String source;

    @SerializedName(SDKConstants.KEY_SSO_TOKEN)
    @Expose
    private String ssoToken;

    @SerializedName(HicDZW.KEY_TXN_CATEGORY)
    @Expose
    private String txnCategory;

    @SerializedName("type")
    @Expose
    private String type;

    @SerializedName("userType")
    @Expose
    private String userType;

    @SerializedName("vpa")
    @Expose
    private String vpa;

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getAccount() {
        return this.account;
    }

    public final String getAccountMobile() {
        return this.accountMobile;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getMaskedAccNo() {
        return this.maskedAccNo;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSsoToken() {
        return this.ssoToken;
    }

    public final String getTxnCategory() {
        return this.txnCategory;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserType() {
        return this.userType;
    }

    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: isVerifiedMerchant, reason: from getter */
    public final Boolean getIsVerifiedMerchant() {
        return this.isVerifiedMerchant;
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setAccount(String str) {
        this.account = str;
    }

    public final void setAccountMobile(String str) {
        this.accountMobile = str;
    }

    public final void setAccountName(String str) {
        this.accountName = str;
    }

    public final void setApp(String str) {
        this.app = str;
    }

    public final void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setIdentifier(String str) {
        this.identifier = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setLang(String str) {
        this.lang = str;
    }

    public final void setMaskedAccNo(String str) {
        this.maskedAccNo = str;
    }

    public final void setMid(String str) {
        this.mid = str;
    }

    public final void setMobileNumber(String str) {
        this.mobileNumber = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setSsoToken(String str) {
        this.ssoToken = str;
    }

    public final void setTxnCategory(String str) {
        this.txnCategory = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public final void setVerifiedMerchant(Boolean bool) {
        this.isVerifiedMerchant = bool;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }
}
