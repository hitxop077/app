package net.one97.paytm.recharge.model;

import android.graphics.Color;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRAutomaticSubscriptionHistory implements IJRDataModel {

    @SerializedName("colorCode")
    private int colorCode;

    @SerializedName("order_id")
    public String orderId;

    @SerializedName("pay_amt")
    public String payAmount;

    @SerializedName("pay_date")
    public String payDate;

    @SerializedName("pay_status")
    public String payStatus;

    @SerializedName("pay_status_code")
    public int payStatusCode;

    @SerializedName("PAYMENT_FAILURE")
    private final String PAYMENT_FAILURE = "Payment Failure";

    @SerializedName("SUCCESS")
    private final String SUCCESS = "Success";

    @SerializedName("PROCESSING")
    private final String PROCESSING = PostPaymentConstants.RIVE_STATE_MACHINE;

    @SerializedName("FAILURE")
    private final String FAILURE = "Failure";

    public String getDate() {
        String str = this.payDate;
        return str.substring(12, str.length());
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPayAmount() {
        return this.payAmount;
    }

    public String getPayDate() {
        return this.payDate;
    }

    public String getPayStatus() {
        return this.payStatus;
    }

    public int getPayStatusCode() {
        int i10 = this.payStatusCode;
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return i10;
        }
        if ("Payment Failure".equalsIgnoreCase(this.payStatus)) {
            return 4;
        }
        if ("Success".equalsIgnoreCase(this.payStatus)) {
            return 3;
        }
        if (PostPaymentConstants.RIVE_STATE_MACHINE.equalsIgnoreCase(this.payStatus)) {
            return 1;
        }
        return "Failure".equalsIgnoreCase(this.payStatus) ? 2 : 0;
    }

    public int getPaymentStatusCode() {
        int i10 = this.payStatusCode;
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            return i10;
        }
        String str = this.payStatus;
        str.getClass();
        switch (str) {
            case "Processing":
                return 1;
            case "Payment Failure":
                return 4;
            case "Success":
                return 3;
            case "Failure":
                return 2;
            default:
                return 0;
        }
    }

    public int getStatusColorCode() {
        return this.colorCode;
    }

    public int isVisible() {
        return Color.parseColor(SFConstants.SF_WHITE_COLOR_CONSTANT) != this.colorCode ? 1 : 0;
    }

    public void setColorCode(int i10) {
        this.colorCode = i10;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setPayAmount(String str) {
        this.payAmount = str;
    }

    public void setPayDate(String str) {
        this.payDate = str;
    }

    public void setPayStatus(String str) {
        this.payStatus = str;
    }
}
