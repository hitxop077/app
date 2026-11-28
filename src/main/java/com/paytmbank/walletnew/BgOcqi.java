package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class BgOcqi extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("globalError")
    private RFQ3AA8 f2214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("isReceiverKyced")
    private boolean f2215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName(p497q7.SFMiYa.KEY_KYC_STATE)
    private String f2216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName(SDKConstants.KEY_MERCHANT_ID)
    private String f2217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("merchantInfo")
    private LNd998w f2218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("paymentOptionList")
    private List<N1vNRFSd> f2219f = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {

        @SerializedName("message")
        private String aXYSYCVY;

        @SerializedName("code")
        private String eszJ2B0a;

        public String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            if (eszJ2B0a() == null ? aAnYcst.eszJ2B0a() != null : !eszJ2B0a().equals(aAnYcst.eszJ2B0a())) {
                return false;
            }
            if (aXYSYCVY() != null) {
                return aXYSYCVY().equals(aAnYcst.aXYSYCVY());
            }
            return aAnYcst.aXYSYCVY() == null;
        }

        public String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return ((eszJ2B0a() != null ? eszJ2B0a().hashCode() : 0) * 31) + (aXYSYCVY() != null ? aXYSYCVY().hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements WalletIJRDataModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("merDispname")
        private String f2220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("merBusName")
        private String f2221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("merLogoUrl")
        private String f2222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("senderTotalBalance")
        private String f2223d;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {

        @SerializedName("vpaId")
        private String aXYSYCVY;

        @SerializedName("displayName")
        private String dUI84;

        @SerializedName(Constants.EVENTS_BANK_NAME)
        private String eLbhX59K;

        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private AAnYcst eszJ2B0a;

        @SerializedName("ifscCode")
        private String ivfTYNl;

        @SerializedName("userPicture")
        private String oZ7qYn;

        @SerializedName("bankAccountNumber")
        private String osx7Pl0E;

        @SerializedName("phoneNumber")
        private String rjljd6i;

        @SerializedName(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE)
        private String zDWsfFRp;

        public String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public String eLbhX59K() {
            return this.rjljd6i;
        }

        public String eszJ2B0a() {
            return this.dUI84;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {

        @SerializedName("destinationPayment")
        private MY3jR aXYSYCVY;

        @SerializedName("sourcePayment")
        private XbU7b eszJ2B0a;

        public MY3jR eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {

        @SerializedName("errorList")
        private List<AAnYcst> eszJ2B0a = new ArrayList();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {

        @SerializedName("vpaId")
        private String aXYSYCVY;

        @SerializedName(SFConstants.UPI_LITE_BALANCE)
        private String dUI84;

        @SerializedName("bankAccountNumber")
        private String eLbhX59K;

        @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
        private AAnYcst eszJ2B0a;

        @SerializedName(Constants.EVENTS_BANK_NAME)
        private String ivfTYNl;

        @SerializedName("displayName")
        private String oZ7qYn;

        @SerializedName(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE)
        private String osx7Pl0E;

        @SerializedName("mpinSet")
        private String q1ORKN;

        @SerializedName(CJRConstants.PASS_ACCT_TYPE)
        private String qLLw0g;

        @SerializedName("userPicture")
        private String rjljd6i;

        @SerializedName("ifscCode")
        private String zDWsfFRp;

        @SerializedName("phoneNumber")
        private String zPJpxWz;
    }

    public List a() {
        return this.f2219f;
    }
}
