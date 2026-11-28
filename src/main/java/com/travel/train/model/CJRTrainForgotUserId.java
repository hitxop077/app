package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainForgotUserId extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJRForgotUserIdBody mForgotUserIdBody;

    @SerializedName("status")
    private CJRForgotUserIdStatus mForgotUserIsStatus;

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRForgotUserIdBody {

        @SerializedName("status")
        private String mStatus;

        public CJRForgotUserIdBody() {
        }

        public String getStatus() {
            return this.mStatus;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRForgotUserIdMessage {

        @SerializedName("message")
        private String mMessage;

        @SerializedName("title")
        private String mTilte;

        public CJRForgotUserIdMessage() {
        }

        public String getMessage() {
            return this.mMessage;
        }

        public String getTilte() {
            return this.mTilte;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRForgotUserIdStatus {

        @SerializedName("message")
        private CJRForgotUserIdMessage mForgotUserIdMessage;

        @SerializedName("result")
        private String mResult;

        public CJRForgotUserIdStatus() {
        }

        public CJRForgotUserIdMessage getForgotUserIdMessage() {
            return this.mForgotUserIdMessage;
        }

        public String getResult() {
            return this.mResult;
        }
    }

    public CJRForgotUserIdBody getForgotUserIdBody() {
        return this.mForgotUserIdBody;
    }

    public CJRForgotUserIdStatus getForgotUserIsStatus() {
        return this.mForgotUserIsStatus;
    }
}
