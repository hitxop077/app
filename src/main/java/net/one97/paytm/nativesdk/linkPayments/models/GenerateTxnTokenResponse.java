package net.one97.paytm.nativesdk.linkPayments.models;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class GenerateTxnTokenResponse extends BaseDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    public Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    public Head head;

    /* JADX INFO: compiled from: Obfuscated */
    public class Body {
        public String orderId;
        public ResultInfo resultInfo;
        public String txnToken;

        public Body() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Head {
        public String channelId;
        public String clientId;
        public String signature;
        public String timestamp;
        public String tokenType;
        public String version;

        public Head() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ResultInfo {
        public String resultCode;
        public String resultMessage;
        public String resultStatus;

        public ResultInfo() {
        }
    }
}
