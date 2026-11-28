package net.one97.paytm.upi.transaction.common.models;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class W7Cnq5 extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("globalError")
    private RFQ3AA8 globalError;

    @SerializedName("isReceiverKyced")
    private boolean isReceiverKyced;

    @SerializedName(p497q7.SFMiYa.KEY_KYC_STATE)
    private String kycState;

    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String merchantId;

    @SerializedName("merchantInfo")
    private LNd998w merchantInfo;

    @SerializedName("paymentOptionList")
    private List<N1vNRFSd> paymentOptionList = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName("code")
        private String code;

        @SerializedName("message")
        private String message;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AAnYcst) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (getCode() == null ? aAnYcst.getCode() != null : !getCode().equals(aAnYcst.getCode())) {
                    return false;
                }
                if (getMessage() != null) {
                    return getMessage().equals(aAnYcst.getMessage());
                }
                if (aAnYcst.getMessage() == null) {
                    return true;
                }
            }
            return false;
        }

        public String getCode() {
            return this.code;
        }

        public String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return ((getCode() != null ? getCode().hashCode() : 0) * 31) + (getMessage() != null ? getMessage().hashCode() : 0);
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setMessage(String str) {
            this.message = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName("merBusName")
        private String merBusName;

        @SerializedName("merDispname")
        private String merDispname;

        @SerializedName("merLogoUrl")
        private String merLogoUrl;

        @SerializedName("senderTotalBalance")
        private String senderTotalBalance;

        public LNd998w() {
        }

        public String getMerBusName() {
            return this.merBusName;
        }

        public String getMerDispname() {
            return this.merDispname;
        }

        public String getMerLogoUrl() {
            return this.merLogoUrl;
        }

        public String getSenderTotalBalance() {
            return this.senderTotalBalance;
        }

        public void setMerBusName(String str) {
            this.merBusName = str;
        }

        public void setMerDispname(String str) {
            this.merDispname = str;
        }

        public void setMerLogoUrl(String str) {
            this.merLogoUrl = str;
        }

        public void setSenderTotalBalance(String str) {
            this.senderTotalBalance = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName("bankAccountNumber")
        private String bankAccountNumber;

        @SerializedName(Constants.EVENTS_BANK_NAME)
        private String bankName;

        @SerializedName("displayName")
        private String displayName;

        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private AAnYcst error;

        @SerializedName("ifscCode")
        private String ifscCode;

        @SerializedName(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE)
        private String paymentType;

        @SerializedName("phoneNumber")
        private String phoneNumber;

        @SerializedName("userPicture")
        private String userPicture;

        @SerializedName("vpaId")
        private String vpaId;

        public String getBankAccountNumber() {
            return this.bankAccountNumber;
        }

        public String getBankName() {
            return this.bankName;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public AAnYcst getError() {
            return this.error;
        }

        public String getIfscCode() {
            return this.ifscCode;
        }

        public String getPaymentType() {
            return this.paymentType;
        }

        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public String getUserPicture() {
            return this.userPicture;
        }

        public String getVpaId() {
            return this.vpaId;
        }

        public void setBankAccountNumber(String str) {
            this.bankAccountNumber = str;
        }

        public void setBankName(String str) {
            this.bankName = str;
        }

        public void setDisplayName(String str) {
            this.displayName = str;
        }

        public void setError(AAnYcst aAnYcst) {
            this.error = aAnYcst;
        }

        public void setIfscCode(String str) {
            this.ifscCode = str;
        }

        public void setPaymentType(String str) {
            this.paymentType = str;
        }

        public void setPhoneNumber(String str) {
            this.phoneNumber = str;
        }

        public void setUserPicture(String str) {
            this.userPicture = str;
        }

        public void setVpaId(String str) {
            this.vpaId = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName("destinationPayment")
        private MY3jR destinationPayment;

        @SerializedName("sourcePayment")
        private XbU7b sourcePayment;

        public MY3jR getDestinationPayment() {
            return this.destinationPayment;
        }

        public XbU7b getSourcePayment() {
            return this.sourcePayment;
        }

        public void setDestinationPayment(MY3jR mY3jR) {
            this.destinationPayment = mY3jR;
        }

        public void setSourcePayment(XbU7b xbU7b) {
            this.sourcePayment = xbU7b;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName("errorList")
        private List<AAnYcst> errorList = new ArrayList();

        public List<AAnYcst> getErrorList() {
            return this.errorList;
        }

        public void setErrorList(List<AAnYcst> list) {
            this.errorList = list;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends net.one97.paytm.pluginupi.common.model.SFMiYa {

        @SerializedName(CJRConstants.PASS_ACCT_TYPE)
        private String accountType;

        @SerializedName(SFConstants.UPI_LITE_BALANCE)
        private String balance;

        @SerializedName("bankAccountNumber")
        private String bankAccountNumber;

        @SerializedName(Constants.EVENTS_BANK_NAME)
        private String bankName;

        @SerializedName(CJRPGTransactionRequestUtils.PAYER_CREDS_ALLOWED)
        private ArrayList<net.one97.paytm.pluginupi.common.model.Lx1jI> credsAllowed;

        @SerializedName("displayName")
        private String displayName;

        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private AAnYcst error;

        @SerializedName("ifscCode")
        private String ifscCode;

        @SerializedName("mpinSet")
        private String mpinSet;

        @SerializedName(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE)
        private String paymentType;

        @SerializedName("phoneNumber")
        private String phoneNumber;

        @SerializedName("userPicture")
        private String userPicture;

        @SerializedName("vpaId")
        private String vpaId;

        public String getAccountType() {
            return this.accountType;
        }

        public String getBalance() {
            return this.balance;
        }

        public String getBankAccountNumber() {
            return this.bankAccountNumber;
        }

        public String getBankName() {
            return this.bankName;
        }

        public ArrayList<net.one97.paytm.pluginupi.common.model.Lx1jI> getCredsAllowed() {
            return this.credsAllowed;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public AAnYcst getError() {
            return this.error;
        }

        public String getIfscCode() {
            return this.ifscCode;
        }

        public String getMpinSet() {
            return this.mpinSet;
        }

        public String getPaymentType() {
            return this.paymentType;
        }

        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public String getUserPicture() {
            return this.userPicture;
        }

        public String getVpaId() {
            return this.vpaId;
        }

        public void setBalance(String str) {
            this.balance = str;
        }

        public void setBankAccountNumber(String str) {
            this.bankAccountNumber = str;
        }

        public void setBankName(String str) {
            this.bankName = str;
        }

        public void setDisplayName(String str) {
            this.displayName = str;
        }

        public void setError(AAnYcst aAnYcst) {
            this.error = aAnYcst;
        }

        public void setIfscCode(String str) {
            this.ifscCode = str;
        }

        public void setPaymentType(String str) {
            this.paymentType = str;
        }

        public void setPhoneNumber(String str) {
            this.phoneNumber = str;
        }

        public void setUserPicture(String str) {
            this.userPicture = str;
        }

        public void setVpaId(String str) {
            this.vpaId = str;
        }
    }

    public RFQ3AA8 getGlobalError() {
        return this.globalError;
    }

    public String getMerchantId() {
        return this.merchantId;
    }

    public LNd998w getMerchantInfo() {
        return this.merchantInfo;
    }

    public List<N1vNRFSd> getPaymentOptionList() {
        return this.paymentOptionList;
    }

    public boolean isReceiverKyced() {
        if (TextUtils.isEmpty(this.kycState)) {
            return false;
        }
        return "PAYTM_PRIME".equalsIgnoreCase(this.kycState) || "PAYTM_ADHAAR_OTP_KYC".equalsIgnoreCase(this.kycState) || "PAYTM_MIN_KYC".equalsIgnoreCase(this.kycState);
    }

    public void setGlobalError(RFQ3AA8 rfq3aa8) {
        this.globalError = rfq3aa8;
    }

    public void setMerchantId(String str) {
        this.merchantId = str;
    }

    public void setMerchantInfo(LNd998w lNd998w) {
        this.merchantInfo = lNd998w;
    }

    public void setPaymentOptionList(List<N1vNRFSd> list) {
        this.paymentOptionList = list;
    }

    public void setReceiverKyced(boolean z10) {
        this.isReceiverKyced = z10;
    }
}
