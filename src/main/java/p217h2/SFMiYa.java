package p217h2;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\n¨\u0006\u0014"}, d2 = {"Lh2/SFMiYa;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "payStatus", "Ljava/lang/String;", "getPayStatus", "()Ljava/lang/String;", "setPayStatus", "(Ljava/lang/String;)V", "replyStatus", "getReplyStatus", "setReplyStatus", "requestStatus", "getRequestStatus", "setRequestStatus", "masterPayStatus", "getMasterPayStatus", "setMasterPayStatus", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMiYa implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("overridePay")
    private String masterPayStatus;

    @SerializedName("payStatus")
    private String payStatus;

    @SerializedName("replyStatus")
    private String replyStatus;

    @SerializedName("requestStatus")
    private String requestStatus;

    public final String getMasterPayStatus() {
        return this.masterPayStatus;
    }

    public final String getPayStatus() {
        return this.payStatus;
    }

    public final String getReplyStatus() {
        return this.replyStatus;
    }

    public final String getRequestStatus() {
        return this.requestStatus;
    }

    public final void setMasterPayStatus(String str) {
        this.masterPayStatus = str;
    }

    public final void setPayStatus(String str) {
        this.payStatus = str;
    }

    public final void setReplyStatus(String str) {
        this.replyStatus = str;
    }

    public final void setRequestStatus(String str) {
        this.requestStatus = str;
    }
}
