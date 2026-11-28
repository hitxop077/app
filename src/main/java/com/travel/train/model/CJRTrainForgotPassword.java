package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainForgotPassword extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("status")
    private CJRForgotPasswordStatus mForgotPasswordStatus;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJRForgotPasswordBody mPasswordBody;

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRForgotPasswordBody extends IJRPaytmDataModel {

        @SerializedName("fp_on_success")
        private CJRForgotPasswordOnSuccess forgotPasswordOnSuccess;

        @SerializedName("status")
        private String mStatus;

        public CJRForgotPasswordBody() {
        }

        public CJRForgotPasswordOnSuccess getForgotPasswordOnSuccess() {
            return this.forgotPasswordOnSuccess;
        }

        public String getStatus() {
            return this.mStatus;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRForgotPasswordMessage extends IJRPaytmDataModel {

        @SerializedName("message")
        private String mMessage;

        @SerializedName("title")
        private String mTilte;

        public CJRForgotPasswordMessage() {
        }

        public String getMessage() {
            return this.mMessage;
        }

        public String getTilte() {
            return this.mTilte;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRForgotPasswordOnSuccess extends IJRPaytmDataModel {

        @SerializedName("button_text")
        private String buttonText;

        @SerializedName("logo")
        private String logo;

        @SerializedName("title")
        private String title;

        @SerializedName("warning_box")
        private CJRWarningBox warningBox;

        public CJRForgotPasswordOnSuccess() {
        }

        public String getButtonText() {
            return this.buttonText;
        }

        public String getLogo() {
            return this.logo;
        }

        public String getTitle() {
            return this.title;
        }

        public CJRWarningBox getWarningBox() {
            return this.warningBox;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRForgotPasswordStatus extends IJRPaytmDataModel {

        @SerializedName("message")
        private CJRForgotPasswordMessage mResendOTPMessage;

        @SerializedName("result")
        private String mResult;

        public CJRForgotPasswordStatus() {
        }

        public CJRForgotPasswordMessage getResendOTPMessage() {
            return this.mResendOTPMessage;
        }

        public String getResult() {
            return this.mResult;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRWarningBox extends IJRPaytmDataModel {

        @SerializedName(Item.KEY_CTA_BG_COLOR)
        private String bgColor;

        @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
        private String description;

        @SerializedName("logo")
        private String logo;

        @SerializedName("title")
        private String title;

        public CJRWarningBox() {
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getDescription() {
            return this.description;
        }

        public String getLogo() {
            return this.logo;
        }

        public String getTitle() {
            return this.title;
        }
    }

    public CJRForgotPasswordStatus getForgotPasswordStatus() {
        return this.mForgotPasswordStatus;
    }

    public CJRForgotPasswordBody getPasswordBody() {
        return this.mPasswordBody;
    }
}
