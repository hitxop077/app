package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lpg/AfGFIA;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "responseCode", "Ljava/lang/String;", "getResponseCode", "()Ljava/lang/String;", "status", "getStatus", "message", "getMessage", "state", "getState", "meta", "getMeta", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AfGFIA extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("message")
    private final String message;

    @SerializedName("meta")
    private final String meta;

    @SerializedName("responseCode")
    private final String responseCode;

    @SerializedName("state")
    private final String state;

    @SerializedName("status")
    private final String status;

    public final String getMessage() {
        return this.message;
    }

    public final String getMeta() {
        return this.meta;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }

    public final String getState() {
        return this.state;
    }

    public final String getStatus() {
        return this.status;
    }
}
