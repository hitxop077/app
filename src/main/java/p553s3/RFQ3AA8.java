package p553s3;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RFQ3AA8 extends IJRPaytmDataModel {

    @SerializedName("response")
    private LNd998w mResponse;

    @SerializedName("result")
    private LNd998w mResult;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    public LNd998w getResponse() {
        LNd998w lNd998w = this.mResponse;
        return lNd998w != null ? lNd998w : this.mResult;
    }

    public String getStatusCode() {
        return this.mStatusCode;
    }

    public String getStatusMessage() {
        return this.mStatusMessage;
    }

    public void setResponse(LNd998w lNd998w) {
        this.mResponse = lNd998w;
    }

    public void setStatusCode(String str) {
        this.mStatusCode = str;
    }

    public void setStatusMessage(String str) {
        this.mStatusMessage = str;
    }
}
