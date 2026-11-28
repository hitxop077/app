package Lj;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"LLj/N1vNRFSd;", "Lnet/one97/paytm/pluginupi/common/model/MY3jR;", "<init>", "()V", "", "status", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "respCode", "getRespCode", "setRespCode", "respMessage", "getRespMessage", "setRespMessage", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class N1vNRFSd extends net.one97.paytm.pluginupi.common.model.MY3jR {
    public static final int $stable = 8;

    @SerializedName("status")
    private String status = "";

    @SerializedName("respCode")
    private String respCode = "";

    @SerializedName("respMessage")
    private String respMessage = "";

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setRespCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.respCode = str;
    }

    public final void setRespMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.respMessage = str;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }
}
