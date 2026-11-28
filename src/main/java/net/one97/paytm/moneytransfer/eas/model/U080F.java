package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class U080F extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("meta")
    Object meta;

    @SerializedName("paymentInstrumentId")
    private String paymentInstrumentId;

    @SerializedName("paymentInstrumentRefId")
    private String paymentInstrumentRefId;

    @SerializedName("recentNewValidityExpiryTime")
    private String recentNewValidityExpiryTime;

    @SerializedName(ContactsConstant.SCORE)
    private String score;

    @SerializedName("status")
    private String status;

    @SerializedName("type")
    private String type;

    public U080F(String str, String str2, String str3, String str4, Object obj) {
        this.paymentInstrumentId = str;
        this.type = str2;
        this.score = str3;
        this.status = str4;
        this.meta = obj;
    }

    public Object getMeta() {
        return this.meta;
    }

    public String getPaymentInstrumentId() {
        return this.paymentInstrumentId;
    }

    public String getPaymentInstrumentRefId() {
        return this.paymentInstrumentRefId;
    }

    public String getRecentNewValidityExpiryTime() {
        return this.recentNewValidityExpiryTime;
    }

    public String getScore() {
        return this.score;
    }

    public String getStatus() {
        return this.status;
    }

    public String getType() {
        return this.type;
    }
}
