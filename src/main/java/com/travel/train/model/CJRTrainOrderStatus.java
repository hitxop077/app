package com.travel.train.model;

import Ac.RFQ3AA8;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainOrderStatus extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("serialVersionUID")
    private static final long serialVersionUID = 1;

    @SerializedName("status")
    private CJROrderStatus mOrderStatus;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJROrderStatusBody mOrderStatusBody;

    /* JADX INFO: compiled from: Obfuscated */
    public class ButtonConfig extends IJRPaytmDataModel {

        @SerializedName("text")
        private String text;

        @SerializedName("type")
        private String type;

        public ButtonConfig() {
        }

        public String getText() {
            return this.text;
        }

        public String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRAutofillPasswordConfig extends IJRPaytmDataModel {

        @SerializedName("bgColor")
        private String bgColor;

        @SerializedName("error_text")
        private String errorText;

        @SerializedName("isEnabled")
        private boolean isEnabled;

        @SerializedName("max_sms_count")
        private int maxSmsCount;

        @SerializedName("success_text")
        private String successText;

        @SerializedName("text")
        private String text;

        public CJRAutofillPasswordConfig() {
        }

        public String getBgColor() {
            return this.bgColor;
        }

        public String getErrorText() {
            return this.errorText;
        }

        public int getMaxSmsCount() {
            return this.maxSmsCount;
        }

        public String getSuccessText() {
            return this.successText;
        }

        public String getText() {
            return this.text;
        }

        public boolean isEnabled() {
            return this.isEnabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJRErrorCard extends IJRPaytmDataModel {

        @SerializedName("button1_text")
        private String button1Text;

        @SerializedName("button2_text")
        private String button2Text;

        @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
        private String description;

        @SerializedName("title")
        private String title;

        public CJRErrorCard() {
        }

        public String getButton1Text() {
            return this.button1Text;
        }

        public String getButton2Text() {
            return this.button2Text;
        }

        public String getDescription() {
            return this.description;
        }

        public String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJROrderPaymentStatus extends IJRPaytmDataModel {

        @SerializedName("status")
        private String mPaymentStatus;

        public CJROrderPaymentStatus() {
        }

        public String getPaymentStatus() {
            return this.mPaymentStatus;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJROrderStatus extends IJRPaytmDataModel {

        @SerializedName("result")
        private String mResult;

        @SerializedName("message")
        private CJROrderStatusMessage mVerifyOTPMessage;

        public CJROrderStatus() {
        }

        public String getResult() {
            return this.mResult;
        }

        public CJROrderStatusMessage getVerifyOTPMessage() {
            return this.mVerifyOTPMessage;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJROrderStatusBody extends IJRPaytmDataModel {

        @SerializedName("autofill_password")
        private CJRAutofillPasswordConfig autofillPasswordConfig;

        @SerializedName("email")
        private String email;

        @SerializedName("error_card")
        private CJRErrorCard errorCard;

        @SerializedName("event_data")
        private JsonObject eventData;

        @SerializedName("irctc_signup_deeplink")
        private String irctcSignUpDeeplink;

        @SerializedName(SFMiYa.IRCTC_REDIRECT)
        private CJRIRCTCRedirect mIRCTCRedirect;

        @SerializedName(SFMiYa.IRCTC_USER_ID)
        private String mIrctcUserId;

        @SerializedName("order_id")
        private String mOrderId;

        @SerializedName("payment_status")
        private CJROrderPaymentStatus mOrderPaymentStatus;

        @SerializedName("mobile")
        private String mobile;

        @SerializedName("native_buttons")
        private NativeButtonConfig nativeButtons;

        @SerializedName("old_transaction_id")
        private String oldTransactionId;

        @SerializedName("os_deeplink")
        private String osDeeplink;

        public CJROrderStatusBody() {
        }

        public CJRAutofillPasswordConfig getAutofillPasswordConfig() {
            return this.autofillPasswordConfig;
        }

        public String getEmail() {
            return this.email;
        }

        public CJRErrorCard getErrorCard() {
            return this.errorCard;
        }

        public JsonObject getEventData() {
            return this.eventData;
        }

        public CJRIRCTCRedirect getIRCTCRedirect() {
            return this.mIRCTCRedirect;
        }

        public String getIrctcSignUpDeeplink() {
            return this.irctcSignUpDeeplink;
        }

        public String getMobile() {
            return this.mobile;
        }

        public NativeButtonConfig getNativeButtons() {
            return this.nativeButtons;
        }

        public String getOldTransactionId() {
            return this.oldTransactionId;
        }

        public CJROrderPaymentStatus getOrderPaymentStatus() {
            return this.mOrderPaymentStatus;
        }

        public String getOsDeeplink() {
            return this.osDeeplink;
        }

        public String getmIrctcUserId() {
            return this.mIrctcUserId;
        }

        public String getmOrderId() {
            return this.mOrderId;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class CJROrderStatusMessage extends IJRPaytmDataModel {

        @SerializedName("message")
        private String mMessage;

        @SerializedName("title")
        private String mTilte;

        public CJROrderStatusMessage() {
        }

        public String getMessage() {
            return this.mMessage;
        }

        public String getTilte() {
            return this.mTilte;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class NativeButtonConfig extends IJRPaytmDataModel {

        @SerializedName("primary")
        private ButtonConfig primaryButton;

        @SerializedName(RFQ3AA8.GTM_EVENT_LABEL_ACCOUNT_TYPE_SECONDARY)
        private ButtonConfig secondaryButton;

        public NativeButtonConfig() {
        }

        public ButtonConfig getPrimaryButton() {
            return this.primaryButton;
        }

        public ButtonConfig getSecondaryButton() {
            return this.secondaryButton;
        }
    }

    public CJROrderStatus getOrderStatus() {
        return this.mOrderStatus;
    }

    public CJROrderStatusBody getOrderStatusBody() {
        return this.mOrderStatusBody;
    }
}
