package net.one97.paytm.dynamic.module.creditcard.helper;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class TokenizationBody extends IJRPaytmDataModel {

    @SerializedName("cardToken")
    @Expose
    private String cardToken;

    @SerializedName("extendedInfo")
    @Expose
    private String extendedInfo;

    @SerializedName("maskedCardNumber")
    @Expose
    private String maskedCardNumber;

    @SerializedName("message")
    @Expose
    private String message;

    @SerializedName("responseCode")
    @Expose
    private String responseCode;

    @SerializedName("responseMessage")
    @Expose
    private String responseMessage;

    @SerializedName("responseStatus")
    @Expose
    private String responseStatus;

    public String getCardToken() {
        return this.cardToken;
    }

    public String getExtendedInfo() {
        return this.extendedInfo;
    }

    public String getMaskedCardNumber() {
        return this.maskedCardNumber;
    }

    public String getMessage() {
        return this.message;
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }

    public String getResponseStatus() {
        return this.responseStatus;
    }
}
