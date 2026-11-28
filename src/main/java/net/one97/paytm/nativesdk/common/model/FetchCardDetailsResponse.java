package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.io.Serializable;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class FetchCardDetailsResponse extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Body extends BaseDataModel {

        @SerializedName("cardDetails")
        private CardDetails cardDetails;

        @SerializedName("cardHash")
        private String cardHash;

        @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
        private ResultInfo resultInfo;

        public CardDetails getCardDetails() {
            return this.cardDetails;
        }

        public String getCardHash() {
            return this.cardHash;
        }

        public ResultInfo getResultInfo() {
            return this.resultInfo;
        }

        public void setCardDetails(CardDetails cardDetails) {
            this.cardDetails = cardDetails;
        }

        public void setCardHash(String str) {
            this.cardHash = str;
        }

        public void setResultInfo(ResultInfo resultInfo) {
            this.resultInfo = resultInfo;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class CardDetails implements Serializable {
        private String[] authModes;
        private BinDetail binDetail;
        private EmiDetails emiDetails;
        private HasLowSuccess hasLowSuccessRate;
        private boolean isEmiAvailable = false;

        public String[] getAuthModes() {
            return this.authModes;
        }

        public BinDetail getBinDetail() {
            return this.binDetail;
        }

        public EmiDetails getEmiDetails() {
            return this.emiDetails;
        }

        public HasLowSuccess getHasLowSuccessRate() {
            return this.hasLowSuccessRate;
        }

        public boolean isEmiAvailable() {
            return this.isEmiAvailable;
        }

        public void setAuthModes(String[] strArr) {
            this.authModes = strArr;
        }

        public void setBinDetail(BinDetail binDetail) {
            this.binDetail = binDetail;
        }

        public void setEmiAvailable(boolean z10) {
            this.isEmiAvailable = z10;
        }

        public void setEmiDetails(EmiDetails emiDetails) {
            this.emiDetails = emiDetails;
        }

        public void setHasLowSuccessRate(HasLowSuccess hasLowSuccess) {
            this.hasLowSuccessRate = hasLowSuccess;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Head extends BaseDataModel {

        @SerializedName("requestId")
        private String requestId;

        @SerializedName("responseTimestamp")
        private String responseTimestamp;

        @SerializedName("version")
        private String version;

        public String getRequestId() {
            return this.requestId;
        }

        public String getResponseTimestamp() {
            return this.responseTimestamp;
        }

        public String getVersion() {
            return this.version;
        }

        public void setRequestId(String str) {
            this.requestId = str;
        }

        public void setResponseTimestamp(String str) {
            this.responseTimestamp = str;
        }

        public void setVersion(String str) {
            this.version = str;
        }
    }

    public Body getBody() {
        return this.body;
    }

    public Head getHead() {
        return this.head;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public void setHead(Head head) {
        this.head = head;
    }
}
