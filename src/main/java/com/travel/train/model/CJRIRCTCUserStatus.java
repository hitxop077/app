package com.travel.train.model;

import Ac.RFQ3AA8;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRIRCTCUserStatus extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("status")
    private IRCTCUserStaus mStatus;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private IRCTCUserBody mUserBody;

    /* JADX INFO: compiled from: Obfuscated */
    public class IRCTCUserBody {

        @SerializedName("email")
        private String mEmail;

        @SerializedName(SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
        private String mEnabled;

        @SerializedName("mobile")
        private String mMobile;

        @SerializedName(RFQ3AA8.GTM_EVENT_USER_TYPE_NEW)
        private String mNewUser;

        @SerializedName("userId")
        private String mUserId;

        @SerializedName("verified")
        private String mVarified;

        public IRCTCUserBody() {
        }

        public String getEnabled() {
            return this.mEnabled;
        }

        public String getMobile() {
            return this.mMobile;
        }

        public String getUserId() {
            return this.mUserId;
        }

        public String getVarified() {
            return this.mVarified;
        }

        public String getmEmail() {
            return this.mEmail;
        }

        public String getmNewUser() {
            return this.mNewUser;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class IRCTCUserMessage {

        @SerializedName("message")
        private String mMessage;

        @SerializedName("title")
        private String mTittle;

        public IRCTCUserMessage() {
        }

        public String getMessage() {
            return this.mMessage;
        }

        public String getTittle() {
            return this.mTittle;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class IRCTCUserStaus {

        @SerializedName("result")
        private String mResult;

        @SerializedName("message")
        private IRCTCUserMessage mUserMessage;

        public IRCTCUserStaus() {
        }

        public String getResult() {
            return this.mResult;
        }

        public IRCTCUserMessage getUserMessage() {
            return this.mUserMessage;
        }
    }

    public IRCTCUserStaus getStatus() {
        return this.mStatus;
    }

    public IRCTCUserBody getUserBody() {
        return this.mUserBody;
    }
}
