package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/SignalDto;", "", "sessionId", "", "deviceId", "signal", "mobileTs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getMobileTs", "getSessionId", "getSignal", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SignalDto {

    @SerializedName("deviceId")
    private final String deviceId;

    @SerializedName("mobileTs")
    private final String mobileTs;

    @SerializedName("sessionId")
    private final String sessionId;

    @SerializedName("signal")
    private final String signal;

    public SignalDto(String sessionId, String deviceId, String signal, String mobileTs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(mobileTs, "mobileTs");
        this.sessionId = sessionId;
        this.deviceId = deviceId;
        this.signal = signal;
        this.mobileTs = mobileTs;
    }

    public static /* synthetic */ SignalDto copy$default(SignalDto signalDto, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = signalDto.sessionId;
        }
        if ((i10 & 2) != 0) {
            str2 = signalDto.deviceId;
        }
        if ((i10 & 4) != 0) {
            str3 = signalDto.signal;
        }
        if ((i10 & 8) != 0) {
            str4 = signalDto.mobileTs;
        }
        return signalDto.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSignal() {
        return this.signal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMobileTs() {
        return this.mobileTs;
    }

    public final SignalDto copy(String sessionId, String deviceId, String signal, String mobileTs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(mobileTs, "mobileTs");
        return new SignalDto(sessionId, deviceId, signal, mobileTs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignalDto)) {
            return false;
        }
        SignalDto signalDto = (SignalDto) other;
        return Intrinsics.areEqual(this.sessionId, signalDto.sessionId) && Intrinsics.areEqual(this.deviceId, signalDto.deviceId) && Intrinsics.areEqual(this.signal, signalDto.signal) && Intrinsics.areEqual(this.mobileTs, signalDto.mobileTs);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getMobileTs() {
        return this.mobileTs;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSignal() {
        return this.signal;
    }

    public int hashCode() {
        return this.mobileTs.hashCode() + YEvqLi.ihueSqAL(this.signal, YEvqLi.ihueSqAL(this.deviceId, this.sessionId.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "SignalDto(sessionId=" + this.sessionId + ", deviceId=" + this.deviceId + ", signal=" + this.signal + ", mobileTs=" + this.mobileTs + ")";
    }
}
