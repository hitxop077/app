package net.one97.paytm.common.entity.verifier;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRVerifierDoVerify extends IJRPaytmDataModel {

    @SerializedName("response")
    private CJRVerifierDoVerifyResponse response;

    @SerializedName("signature")
    private String signature;

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRVerifierDoVerifyResponse implements IJRDataModel {

        @SerializedName(ScanNPayPaymentsConstants.BODY)
        private CJRVerifierDoVerifyBody body;

        @SerializedName(ScanNPayPaymentsConstants.HEAD)
        private CJRVerifierHead head;

        /* JADX INFO: compiled from: Obfuscated */
        public class CJRVerifierDoVerifyBody implements IJRDataModel {

            @SerializedName("canRetry")
            private String canRetry;

            @SerializedName("extendInfo")
            private String extendInfo;

            @SerializedName("isFinish")
            private String isFinish;

            @SerializedName("nextMethod")
            private String nextMethod;

            @SerializedName("renderData")
            private CJRVerifierRenderData renderData;

            @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
            private CJRVerifierDoVerifyResultInfo resultInfo;

            @SerializedName("verifyId")
            private String verifyId;

            /* JADX INFO: compiled from: Obfuscated */
            public class CJRVerifierDoVerifyResultInfo implements IJRDataModel {

                @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
                private String resultCode;

                @SerializedName("resultCodeId")
                private String resultCodeId;

                @SerializedName("resultMsg")
                private String resultMsg;

                @SerializedName("resultStatus")
                private String resultStatus;

                public CJRVerifierDoVerifyResultInfo() {
                }

                public String getResultCode() {
                    return this.resultCode;
                }

                public String getResultCodeId() {
                    return this.resultCodeId;
                }

                public String getResultMsg() {
                    return this.resultMsg;
                }

                public String getResultStatus() {
                    return this.resultStatus;
                }

                public void setResultCode(String str) {
                    this.resultCode = str;
                }

                public void setResultCodeId(String str) {
                    this.resultCodeId = str;
                }

                public void setResultMsg(String str) {
                    this.resultMsg = str;
                }

                public void setResultStatus(String str) {
                    this.resultStatus = str;
                }
            }

            public CJRVerifierDoVerifyBody() {
            }

            public String getCanRetry() {
                return this.canRetry;
            }

            public String getExtendInfo() {
                return this.extendInfo;
            }

            public String getIsFinish() {
                return this.isFinish;
            }

            public String getNextMethod() {
                return this.nextMethod;
            }

            public CJRVerifierRenderData getRenderData() {
                return this.renderData;
            }

            public CJRVerifierDoVerifyResultInfo getResultInfo() {
                return this.resultInfo;
            }

            public String getVerifyId() {
                return this.verifyId;
            }

            public void setCanRetry(String str) {
                this.canRetry = str;
            }

            public void setExtendInfo(String str) {
                this.extendInfo = str;
            }

            public void setIsFinish(String str) {
                this.isFinish = str;
            }

            public void setNextMethod(String str) {
                this.nextMethod = str;
            }

            public void setRenderData(CJRVerifierRenderData cJRVerifierRenderData) {
                this.renderData = cJRVerifierRenderData;
            }

            public void setResultInfo(CJRVerifierDoVerifyResultInfo cJRVerifierDoVerifyResultInfo) {
                this.resultInfo = cJRVerifierDoVerifyResultInfo;
            }

            public void setVerifyId(String str) {
                this.verifyId = str;
            }
        }

        public CJRVerifierDoVerifyResponse() {
        }

        public CJRVerifierDoVerifyBody getBody() {
            return this.body;
        }

        public CJRVerifierHead getHead() {
            return this.head;
        }

        public void setBody(CJRVerifierDoVerifyBody cJRVerifierDoVerifyBody) {
            this.body = cJRVerifierDoVerifyBody;
        }

        public void setHead(CJRVerifierHead cJRVerifierHead) {
            this.head = cJRVerifierHead;
        }
    }

    public CJRVerifierDoVerifyResponse getResponse() {
        return this.response;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setResponse(CJRVerifierDoVerifyResponse cJRVerifierDoVerifyResponse) {
        this.response = cJRVerifierDoVerifyResponse;
    }

    public void setSignature(String str) {
        this.signature = str;
    }
}
