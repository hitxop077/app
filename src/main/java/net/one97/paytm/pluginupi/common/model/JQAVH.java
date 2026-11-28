package net.one97.paytm.pluginupi.common.model;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class JQAVH extends SFMiYa {

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName("account")
    private String account;

    @SerializedName("accountNumber")
    private String accountNumber;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("addressType")
    private String addressType;

    @SerializedName("aeba")
    private String aeba;

    @SerializedName(PayUtility.AVAILABLE_BALANCE)
    public String availableBalance;

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    public String balance;

    @SerializedName("balanceAccountType")
    public String balanceAccountType;

    @SerializedName("bank")
    private String bank;

    @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
    private List<Lx1jI> bankCredsAllowed;

    @SerializedName("bankAccountFeatureList")
    private List<String> bankFilterList;

    @SerializedName("logo-url")
    private String bankLogoUrl;

    @SerializedName("bankMetaData")
    private VVpVRy bankMetaData;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("branchAddress")
    private String branchAddress;

    @SerializedName("cardType")
    private String cardType;

    @SerializedName("name")
    private String customerName;

    @SerializedName("default-credit")
    private boolean defaultCredit;

    @SerializedName("default-debit")
    private boolean defaultDebit;

    @SerializedName("displayAccountNo")
    private String displayAccountNo;

    @SerializedName("expiryInternationalEpoch")
    private String expiryInternationalEpoch;

    @SerializedName("formattedTimeStamp")
    public String formattedTimeStamp;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("internationalServiceStatus")
    private String internationalServiceStatus;

    @SerializedName("isAOTPSupportedOnBank")
    private boolean isAOTPSupportedOnBank;

    @SerializedName("isAsbaEnabled")
    private boolean isAsbaEnabled;

    @SerializedName(SDKConstants.IS_LITE_ELIGIBLE)
    private boolean isLiteEligible;

    @SerializedName("isNonUpiAccount")
    private boolean isNonUpiAccount;

    @SerializedName("isSelected")
    private boolean isSelected;

    @SerializedName(PayUtility.IS_UPI_CREDIT_LINE)
    private Boolean isUpiCreditLine;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("mbeba")
    private Object mbeba;

    @SerializedName("mmid")
    private String mmid;

    @SerializedName("mpinLastUsed")
    private long mpinLastUsed;

    @SerializedName("mpinSet")
    private String mpinSet;

    @SerializedName("nudgeForVerifyMpin")
    private boolean nudgeForVerifyMpin;

    @SerializedName("primaryAccount")
    private boolean primaryAccount;

    @SerializedName("progress")
    public boolean progress;

    @SerializedName("supported_reg_mob_formats")
    private ArrayList<String> supportedBankFormats;

    @SerializedName("tempAccRefId")
    private String tempAccRefId;

    @SerializedName("totalBalance")
    public String totalBalance;

    @SerializedName("txnAllowed")
    private String txnAllowed;

    @SerializedName("CredsAllowed")
    private Bv3FS upiPluginCredsAllowed;

    @SerializedName("warningMessage")
    private String warningMessage;

    public JQAVH() {
    }

    public String getAccRefId() {
        return this.accRefId;
    }

    public String getAccRefNumber() {
        return !TextUtils.isEmpty(this.accountNumber) ? this.accountNumber : this.account;
    }

    public String getAccount() {
        return !TextUtils.isEmpty(this.accountNumber) ? this.accountNumber : this.account;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getAddressType() {
        return this.addressType;
    }

    public String getAeba() {
        return this.aeba;
    }

    public String getAvailableBalance() {
        return this.availableBalance;
    }

    public String getBalance() {
        return this.balance;
    }

    public String getBalanceAccountType() {
        return this.balanceAccountType;
    }

    public List<Lx1jI> getBankCredsAllowed() {
        return this.bankCredsAllowed;
    }

    public List<String> getBankFilterList() {
        return this.bankFilterList;
    }

    public String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public VVpVRy getBankMetaData() {
        return this.bankMetaData;
    }

    public String getBankName() {
        return !TextUtils.isEmpty(this.bank) ? this.bank : this.bankName;
    }

    public String getBranchAddress() {
        return this.branchAddress;
    }

    public String getCardType() {
        return this.cardType;
    }

    public Bv3FS getCredsAllowed() {
        if (this.bankCredsAllowed == null) {
            return this.upiPluginCredsAllowed;
        }
        Bv3FS bv3FS = new Bv3FS();
        bv3FS.setChild(this.bankCredsAllowed);
        return bv3FS;
    }

    public String getCredsAsJson() {
        Gson gson = new Gson();
        List<Lx1jI> list = this.bankCredsAllowed;
        return list != null ? gson.toJson(list) : gson.toJson(this.upiPluginCredsAllowed.getChild());
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getDisplayAccountNo() {
        return this.displayAccountNo;
    }

    public String getExpiryInternationalEpoch() {
        return this.expiryInternationalEpoch;
    }

    public String getFormattedTimeStamp() {
        return this.formattedTimeStamp;
    }

    public String getIfsc() {
        return this.ifsc;
    }

    public String getInternationalServiceStatus() {
        return this.internationalServiceStatus;
    }

    public Boolean getIsUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public Object getMbeba() {
        return this.mbeba;
    }

    public String getMmid() {
        return this.mmid;
    }

    public boolean getPrimaryAccount() {
        return this.primaryAccount;
    }

    public ArrayList<String> getSupportedBankFormats() {
        return this.supportedBankFormats;
    }

    public String getTempAccRefId() {
        return this.tempAccRefId;
    }

    public String getTotalBalance() {
        return this.totalBalance;
    }

    public String getTxnAllowed() {
        return this.txnAllowed;
    }

    public String getWarningMessage() {
        return this.warningMessage;
    }

    public boolean isAOTPSupportedOnBank() {
        return this.isAOTPSupportedOnBank;
    }

    public boolean isAsbaEnabled() {
        return this.isAsbaEnabled;
    }

    public boolean isDefaultCredit() {
        return this.defaultCredit;
    }

    public boolean isDefaultDebit() {
        return this.defaultDebit;
    }

    public boolean isFormat2Bank() {
        Bv3FS bv3FS;
        List<Lx1jI> child = this.bankCredsAllowed;
        if (child == null && (bv3FS = this.upiPluginCredsAllowed) != null) {
            child = bv3FS.getChild();
        }
        if (child == null) {
            return false;
        }
        Iterator<Lx1jI> it2 = child.iterator();
        while (it2.hasNext()) {
            if ("ATMPIN".equalsIgnoreCase(it2.next().credsAllowedSubType)) {
                return true;
            }
        }
        return false;
    }

    public boolean isLiteEligible() {
        return this.isLiteEligible;
    }

    public boolean isMpinSet() {
        Object obj = this.mbeba;
        if (obj != null && (obj instanceof String)) {
            return "Y".equalsIgnoreCase((String) getMbeba());
        }
        if (TextUtils.isEmpty(this.mpinSet)) {
            return false;
        }
        return "Y".equalsIgnoreCase(this.mpinSet);
    }

    public boolean isNonUpiAccount() {
        return this.isNonUpiAccount;
    }

    public boolean isProgress() {
        return this.progress;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setAOTPSupportedOnBank(boolean z10) {
        this.isAOTPSupportedOnBank = z10;
    }

    public void setAccRefId(String str) {
        this.accRefId = str;
    }

    public void setAccRefNumber(String str) {
        this.account = str;
        this.accountNumber = str;
    }

    public void setAccount(String str) {
        this.account = str;
        this.accountNumber = str;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setAddressType(String str) {
        this.addressType = str;
    }

    public void setAeba(String str) {
        this.aeba = str;
    }

    public void setAsbaEnabled(boolean z10) {
        this.isAsbaEnabled = z10;
    }

    public void setAvailableBalance(String str) {
        this.availableBalance = str;
    }

    public void setBalance(String str) {
        this.balance = str;
    }

    public void setBalanceAccountType(String str) {
        this.balanceAccountType = str;
    }

    public void setBankCredsAllowed(List<Lx1jI> list) {
        this.bankCredsAllowed = list;
    }

    public void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setBranchAddress(String str) {
        this.branchAddress = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setCredsAllowed(Bv3FS bv3FS) {
        this.upiPluginCredsAllowed = bv3FS;
    }

    public void setCustomerName(String str) {
        this.customerName = str;
    }

    public void setDefaultCredit(boolean z10) {
        this.defaultCredit = z10;
    }

    public void setDefaultDebit(boolean z10) {
        this.defaultDebit = z10;
    }

    public void setDisplayAccountNo(String str) {
        this.displayAccountNo = str;
    }

    public void setExpiryInternationalEpoch(String str) {
        this.expiryInternationalEpoch = str;
    }

    public void setFormattedTimeStamp(String str) {
        this.formattedTimeStamp = str;
    }

    public void setIfsc(String str) {
        this.ifsc = str;
    }

    public void setInternationalServiceStatus(String str) {
        this.internationalServiceStatus = str;
    }

    public void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public void setMbeba(Object obj) {
        this.mbeba = obj;
    }

    public void setMmid(String str) {
        this.mmid = str;
    }

    public void setNonUpiAccount(boolean z10) {
        this.isNonUpiAccount = z10;
    }

    public void setPrimaryAccount(boolean z10) {
        this.primaryAccount = z10;
    }

    public void setProgress(boolean z10) {
        this.progress = z10;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setTotalBalance(String str) {
        this.totalBalance = str;
    }

    public void setTxnAllowed(String str) {
        this.txnAllowed = str;
    }

    public void setWarningMessage(String str) {
        this.warningMessage = str;
    }

    public JQAVH(String str, String str2) {
        this.availableBalance = str;
        this.balance = str2;
    }

    public JQAVH(String str, String str2, String str3) {
        this.availableBalance = str;
        this.balance = str2;
        this.totalBalance = str3;
    }

    public JQAVH(String str, String str2, String str3, String str4) {
        this.account = str;
        this.accountType = str2;
        this.availableBalance = str3;
        this.balance = str4;
    }

    public JQAVH(String str, String str2, String str3, String str4, String str5) {
        this.account = str;
        this.accountType = str2;
        this.availableBalance = str3;
        this.balance = str4;
        this.addressType = str5;
    }
}
