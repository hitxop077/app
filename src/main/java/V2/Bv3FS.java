package V2;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.io.Serializable;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LV2/Bv3FS;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Ljava/io/Serializable;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", SDKConstants.GA_KEY_RESULT_CODE, "Ljava/lang/String;", "getResultCode", "setResultCode", "(Ljava/lang/String;)V", "resultMessage", "getResultMessage", "setResultMessage", "", "isSuccess", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setSuccess", "(Ljava/lang/Boolean;)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Bv3FS extends IJRPaytmDataModel implements Serializable {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: isSuccess, reason: from kotlin metadata and from toString */
    @SerializedName("success")
    private Boolean mSuccess;

    @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
    private String resultCode;

    /* JADX INFO: renamed from: resultMessage, reason: from kotlin metadata and from toString */
    @SerializedName("resultMessage")
    private String mResultMessage;

    public final String getResultCode() {
        return this.resultCode;
    }

    /* JADX INFO: renamed from: getResultMessage, reason: from getter */
    public final String getMResultMessage() {
        return this.mResultMessage;
    }

    /* JADX INFO: renamed from: isSuccess, reason: from getter */
    public final Boolean getMSuccess() {
        return this.mSuccess;
    }

    public final void setResultCode(String str) {
        this.resultCode = str;
    }

    public final void setResultMessage(String str) {
        this.mResultMessage = str;
    }

    public final void setSuccess(Boolean bool) {
        this.mSuccess = bool;
    }

    public String toString() {
        return "ResponseBase{mResultCode=" + this.resultCode + ", mResultMessage=" + this.mResultMessage + ", mSuccess=" + this.mSuccess + "}";
    }
}
