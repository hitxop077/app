package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lpg/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "Lpg/RFQ3AA8;", "data", "Lpg/RFQ3AA8;", "getData", "()Lpg/RFQ3AA8;", "", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "responseCode", "getResponseCode", "status", "getStatus", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("data")
    private final RFQ3AA8 data;

    @SerializedName("message")
    private final String message;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("status")
    private final String status;

    public final RFQ3AA8 getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getStatus() {
        return this.status;
    }
}
