package net.one97.paytm.common.entity.verifier;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRVerifierDoInit implements IJRDataModel {

    @SerializedName("response")
    private CJRVerifierDoInitResponse response;

    @SerializedName("signature")
    private String signature;

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRVerifierDoInitResponse implements IJRDataModel {

        @SerializedName(ScanNPayPaymentsConstants.BODY)
        private CJRVerifierDoInitBody body;

        @SerializedName(ScanNPayPaymentsConstants.HEAD)
        private CJRVerifierHead head;

        /* JADX INFO: compiled from: Obfuscated */
        public class CJRVerifierDoInitBody implements IJRDataModel {

            @SerializedName("method")
            private String method;

            @SerializedName("renderData")
            private CJRVerifierRenderData renderData;

            @SerializedName(SDKConstants.GA_KEY_RESULT_INFO)
            private CJRVerifierDoInitResultInfo resultInfo;

            @SerializedName("verificationMethods")
            private String verificationMethods;

            @SerializedName("verificationState")
            private String verificationState;

            @SerializedName("verifyId")
            private String verifyId;

            /* JADX INFO: compiled from: Obfuscated */
            public class CJRVerifierDoInitResultInfo implements IJRDataModel {

                @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
                private String resultCode;

                @SerializedName("resultCodeId")
                private String resultCodeId;

                @SerializedName("resultMsg")
                private String resultMsg;

                @SerializedName("resultStatus")
                private String resultStatus;

                public CJRVerifierDoInitResultInfo() {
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

            public CJRVerifierDoInitBody() {
            }

            public String getMethod() {
                return this.method;
            }

            public CJRVerifierRenderData getRenderData() {
                return this.renderData;
            }

            public CJRVerifierDoInitResultInfo getResultInfo() {
                return this.resultInfo;
            }

            public String getVerificationMethods() {
                return this.verificationMethods;
            }

            public String getVerificationState() {
                return this.verificationState;
            }

            public String getVerifyId() {
                return this.verifyId;
            }

            public void setMethod(String str) {
                this.method = str;
            }

            public void setRenderData(CJRVerifierRenderData cJRVerifierRenderData) {
                this.renderData = cJRVerifierRenderData;
            }

            public void setResultInfo(CJRVerifierDoInitResultInfo cJRVerifierDoInitResultInfo) {
                this.resultInfo = cJRVerifierDoInitResultInfo;
            }

            public void setVerificationMethods(String str) {
                this.verificationMethods = str;
            }

            public void setVerificationState(String str) {
                this.verificationState = str;
            }

            public void setVerifyId(String str) {
                this.verifyId = str;
            }
        }

        public CJRVerifierDoInitResponse() {
        }

        public CJRVerifierDoInitBody getBody() {
            return this.body;
        }

        public CJRVerifierHead getHead() {
            return this.head;
        }

        public void setBody(CJRVerifierDoInitBody cJRVerifierDoInitBody) {
            this.body = cJRVerifierDoInitBody;
        }

        public void setHead(CJRVerifierHead cJRVerifierHead) {
            this.head = cJRVerifierHead;
        }
    }

    public CJRVerifierDoInitResponse getResponse() {
        return this.response;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setResponse(CJRVerifierDoInitResponse cJRVerifierDoInitResponse) {
        this.response = cJRVerifierDoInitResponse;
    }

    public void setSignature(String str) {
        this.signature = str;
    }
}
