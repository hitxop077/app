package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MerchantDetails extends BaseDataModel {

    @SerializedName("autoAppInvokeAllowed")
    private Boolean autoAppInvokeAllowed;

    @SerializedName("isAOAMerchant")
    private boolean isAOAMerchant;

    @SerializedName("isAppInvokeAllowed")
    private Boolean isAppInvokeAllowed;

    @SerializedName("isOnus")
    private Boolean isOnus;

    @SerializedName("mcc")
    @Expose
    private String mcc;

    @SerializedName("merchantBankName")
    private String merchantBankName;

    @SerializedName("merchantDisplayName")
    private String merchantDisplayName;

    @SerializedName("merchantLogo")
    @Expose
    private String merchantLogo;

    @SerializedName("merchantName")
    @Expose
    private String merchantName;

    @SerializedName("merchantNameRegional")
    @Expose
    private String merchantNameRegional;

    @SerializedName("merchantVpa")
    @Expose
    private String merchantVpa;

    @SerializedName("verifiedMerchant")
    private Boolean verifiedMerchant;

    public MerchantDetails() {
        Boolean bool = Boolean.FALSE;
        this.verifiedMerchant = bool;
        this.isOnus = bool;
    }

    public Boolean getAppInvokeAllowed() {
        return this.isAppInvokeAllowed;
    }

    public Boolean getAutoAppInvokeAllowed() {
        return this.autoAppInvokeAllowed;
    }

    public boolean getIsAOAMerchant() {
        return this.isAOAMerchant;
    }

    public String getMcc() {
        return this.mcc;
    }

    public String getMerchantBankName() {
        return this.merchantBankName;
    }

    public String getMerchantDisplayName() {
        return this.merchantDisplayName;
    }

    public String getMerchantLogo() {
        return this.merchantLogo;
    }

    public String getMerchantName() {
        return this.merchantName;
    }

    public String getMerchantNameRegional() {
        return TextUtils.isEmpty(this.merchantNameRegional) ? this.merchantName : this.merchantNameRegional;
    }

    public String getMerchantVpa() {
        return this.merchantVpa;
    }

    public Boolean getOnus() {
        return this.isOnus;
    }

    public Boolean getVerifiedMerchant() {
        return this.verifiedMerchant;
    }

    public void setAppInvokeAllowed(Boolean bool) {
        this.isAppInvokeAllowed = bool;
    }

    public void setAutoAppInvokeAllowed(Boolean bool) {
        this.autoAppInvokeAllowed = bool;
    }

    public void setIsAOAMerchant(boolean z10) {
        this.isAOAMerchant = z10;
    }

    public void setMcc(String str) {
        this.mcc = str;
    }

    public void setMerchantBankName(String str) {
        this.merchantBankName = str;
    }

    public void setMerchantDisplayName(String str) {
        this.merchantDisplayName = str;
    }

    public void setMerchantLogo(String str) {
        this.merchantLogo = str;
    }

    public void setMerchantName(String str) {
        this.merchantName = str;
    }

    public void setMerchantNameRegional(String str) {
        this.merchantNameRegional = str;
    }

    public void setMerchantVpa(String str) {
        this.merchantVpa = str;
    }

    public void setOnus(Boolean bool) {
        this.isOnus = bool;
    }

    public void setVerifiedMerchant(Boolean bool) {
        this.verifiedMerchant = bool;
    }
}
