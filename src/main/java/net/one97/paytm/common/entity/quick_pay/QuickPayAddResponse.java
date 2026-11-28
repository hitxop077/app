package net.one97.paytm.common.entity.quick_pay;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class QuickPayAddResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("payload")
    private PayLoad payload;

    @SerializedName("responseCode")
    private int responseCode;

    @SerializedName("responseMessage")
    private String responseMessage;

    /* JADX INFO: compiled from: Obfuscated */
    public class PayLoad {
        private long siId;

        public PayLoad() {
        }

        public long getSiId() {
            return this.siId;
        }

        public void setSiId(long j10) {
            this.siId = j10;
        }
    }

    public PayLoad getPayload() {
        return this.payload;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }

    public void setPayload(PayLoad payLoad) {
        this.payload = payLoad;
    }

    public void setResponseCode(int i10) {
        this.responseCode = i10;
    }

    public void setResponseMessage(String str) {
        this.responseMessage = str;
    }
}
