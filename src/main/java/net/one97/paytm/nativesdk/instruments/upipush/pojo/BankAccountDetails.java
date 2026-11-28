package net.one97.paytm.nativesdk.instruments.upipush.pojo;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.List;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankAccountDetails implements Serializable {
    private static final String FEATURE_ENABLED_CONSTANT = "Y";

    @SerializedName("accounts")
    private List<BankAccount> accounts = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static class BankAccount implements Serializable {

        @SerializedName("CredsAllowed")
        private CredsAllowed CredsAllowed;

        @SerializedName(HicDZW.KEY_ACC_REF_ID)
        private String accRefId;

        @SerializedName("accRefNumber")
        private String accRefNumber;

        @SerializedName("account")
        private String account;

        @SerializedName(CJRConstants.PASS_ACCT_TYPE)
        private String accountType;

        @SerializedName("aeba")
        private String aeba;

        @SerializedName("bank")
        private String bank;

        @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
        private List<BankAccountCredentials> bankCredsAllowed;

        @SerializedName("bankLogoUrl")
        private String bankLogoUrl;

        @SerializedName(Constants.EVENTS_BANK_NAME)
        private String bankName;

        @SerializedName("name")
        private String customerName;

        @SerializedName("default-credit")
        private boolean defaultCredit;

        @SerializedName("default-debit")
        private boolean defaultDebit;

        @SerializedName("ifsc")
        private String ifsc;

        @SerializedName("mbeba")
        private Object mbeba;

        @SerializedName("mmid")
        private String mmid;

        public String getAccRefId() {
            return this.accRefId;
        }

        public String getAccRefNumber() {
            return this.accRefNumber;
        }

        public String getAccount() {
            return this.account;
        }

        public String getAccountType() {
            return this.accountType;
        }

        public String getAeba() {
            return this.aeba;
        }

        public String getBankName() {
            return !TextUtils.isEmpty(this.bank) ? this.bank : this.bankName;
        }

        public CredsAllowed getCredsAllowed() {
            if (this.bankCredsAllowed == null) {
                return this.CredsAllowed;
            }
            CredsAllowed credsAllowed = new CredsAllowed();
            credsAllowed.setChild(this.bankCredsAllowed);
            return credsAllowed;
        }

        public String getCredsAsJson() {
            Gson gson = new Gson();
            List<BankAccountCredentials> list = this.bankCredsAllowed;
            return list != null ? gson.toJson(list) : gson.toJson(this.CredsAllowed.getChild());
        }

        public String getCustomerName() {
            return this.customerName;
        }

        public String getIfsc() {
            return this.ifsc;
        }

        public Object getMbeba() {
            return this.mbeba;
        }

        public String getMmid() {
            return this.mmid;
        }

        public String getbankLogoUrl() {
            return this.bankLogoUrl;
        }

        public boolean isDefaultCredit() {
            return this.defaultCredit;
        }

        public boolean isDefaultDebit() {
            return this.defaultDebit;
        }

        public boolean isMpinSet() {
            Object obj = this.mbeba;
            if (obj == null) {
                return false;
            }
            return obj instanceof String ? "Y".equalsIgnoreCase((String) getMbeba()) : ((Boolean) obj).booleanValue();
        }

        public void setAccRefId(String str) {
            this.accRefId = str;
        }

        public void setAccRefNumber(String str) {
            this.accRefNumber = str;
        }

        public void setAccount(String str) {
            this.account = str;
        }

        public void setAccountType(String str) {
            this.accountType = str;
        }

        public void setAeba(String str) {
            this.aeba = str;
        }

        public void setBankCredsAllowed(List<BankAccountCredentials> list) {
            this.bankCredsAllowed = list;
        }

        public void setBankName(String str) {
            this.bankName = str;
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

        public void setIfsc(String str) {
            this.ifsc = str;
        }

        public void setMbeba(Object obj) {
            this.mbeba = obj;
        }

        public void setMmid(String str) {
            this.mmid = str;
        }

        public void setbankLogourl(String str) {
            this.bankLogoUrl = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class CredsAllowed implements Serializable {

        @SerializedName(SFMiYa.CHILDREN_TEXT)
        private List<BankAccountCredentials> child = null;

        public List<BankAccountCredentials> getChild() {
            return this.child;
        }

        public void setChild(List<BankAccountCredentials> list) {
            this.child = list;
        }
    }

    public List<BankAccount> getAccounts() {
        return this.accounts;
    }

    public void setAccounts(List<BankAccount> list) {
        this.accounts = list;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class BankAccountCredentials implements Serializable {

        @SerializedName("CredsAllowedDLength")
        private String credsAllowedDLength;

        @SerializedName("CredsAllowedDType")
        private String credsAllowedDType;

        @SerializedName("CredsAllowedDTypeNotSafe")
        private String credsAllowedDTypeNotSafe;

        @SerializedName("CredsAllowedSubType")
        private String credsAllowedSubType;

        @SerializedName("CredsAllowedType")
        private String credsAllowedType;

        @SerializedName("dLength")
        private String dLength;

        public BankAccountCredentials(String str, String str2, String str3, String str4, String str5, String str6) {
            this.credsAllowedSubType = str;
            this.dLength = str2;
            this.credsAllowedDLength = str3;
            this.credsAllowedType = str4;
            this.credsAllowedDType = str5;
            this.credsAllowedDTypeNotSafe = str6;
        }

        public String getCredsAllowedDLength() {
            return this.credsAllowedDLength;
        }

        public String getCredsAllowedDType() {
            return "Numeric".equalsIgnoreCase(this.credsAllowedDType) ? "NUM" : "NUM | ALPH";
        }

        public String getCredsAllowedDTypeNotSafe() {
            return this.credsAllowedSubType;
        }

        public String getCredsAllowedSubType() {
            return this.credsAllowedSubType;
        }

        public String getCredsAllowedType() {
            return this.credsAllowedType;
        }

        public String getDLength() {
            return this.dLength;
        }

        public void setCredsAllowedDLength(String str) {
            this.credsAllowedDLength = str;
        }

        public void setCredsAllowedDType(String str) {
            this.credsAllowedDType = str;
        }

        public void setCredsAllowedDTypeNotSafe(String str) {
            this.credsAllowedDTypeNotSafe = str;
        }

        public void setCredsAllowedSubType1(String str) {
            this.credsAllowedSubType = str;
        }

        public void setCredsAllowedType(String str) {
            this.credsAllowedType = str;
        }

        public void setDLength1(String str) {
            this.dLength = str;
        }

        public BankAccountCredentials() {
        }
    }
}
