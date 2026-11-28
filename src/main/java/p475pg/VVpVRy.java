package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lpg/VVpVRy;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "deviceBindingStatus", "Ljava/lang/String;", "getDeviceBindingStatus", "()Ljava/lang/String;", "sessionId", "getSessionId", "", "simpleLoginAuthEnabled", "Ljava/lang/Boolean;", "getSimpleLoginAuthEnabled", "()Ljava/lang/Boolean;", "simpleLoginAuthCode", "getSimpleLoginAuthCode", "debAutoReadOtpTriggered", "getDebAutoReadOtpTriggered", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VVpVRy extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("debAutoReadOtpTriggered")
    private final Boolean debAutoReadOtpTriggered;

    @SerializedName("deviceBindingStatus")
    private final String deviceBindingStatus;

    @SerializedName("sessionId")
    private final String sessionId;

    @SerializedName("simpleLoginAuthCode")
    private final String simpleLoginAuthCode;

    @SerializedName("simpleLoginAuthEnabled")
    private final Boolean simpleLoginAuthEnabled;

    public VVpVRy() {
        Boolean bool = Boolean.FALSE;
        this.simpleLoginAuthEnabled = bool;
        this.debAutoReadOtpTriggered = bool;
    }

    public final Boolean getDebAutoReadOtpTriggered() {
        return this.debAutoReadOtpTriggered;
    }

    public final String getDeviceBindingStatus() {
        return this.deviceBindingStatus;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSimpleLoginAuthCode() {
        return this.simpleLoginAuthCode;
    }

    public final Boolean getSimpleLoginAuthEnabled() {
        return this.simpleLoginAuthEnabled;
    }
}
