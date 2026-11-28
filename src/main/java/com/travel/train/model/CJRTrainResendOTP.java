package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainResendOTP extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("serialVersionUID")
    private static final long serialVersionUID = 1;

    @SerializedName("status")
    private CJRResendOTPStatus ResendStatus;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJRResendOTPDetails mOTPDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRResendOTPDetails {

        @SerializedName("status")
        private String mStatus;

        @SerializedName("userId")
        private String mUserID;

        public CJRResendOTPDetails() {
        }

        public String getStatus() {
            return this.mStatus;
        }

        public String getUserID() {
            return this.mUserID;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRResendOTPMessage {

        @SerializedName("message")
        private String mMessage;

        @SerializedName("title")
        private String mTilte;

        public CJRResendOTPMessage() {
        }

        public String getMessage() {
            return this.mMessage;
        }

        public String getTilte() {
            return this.mTilte;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRResendOTPStatus {

        @SerializedName("message")
        private CJRResendOTPMessage mResendOTPMessage;

        @SerializedName("result")
        private String mResult;

        public CJRResendOTPStatus() {
        }

        public CJRResendOTPMessage getResendOTPMessage() {
            return this.mResendOTPMessage;
        }

        public String getResult() {
            return this.mResult;
        }
    }

    public CJRResendOTPDetails getOTPDetails() {
        return this.mOTPDetails;
    }

    public CJRResendOTPStatus getResendStatus() {
        return this.ResendStatus;
    }
}
