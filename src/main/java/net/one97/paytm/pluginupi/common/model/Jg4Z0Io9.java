package net.one97.paytm.pluginupi.common.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Jg4Z0Io9 implements Serializable {
    public static final int $stable = 0;
    private final String deviceId;
    private final String seqNo;
    private final String upiMpin;

    public Jg4Z0Io9(String upiMpin, String seqNo, String deviceId) {
        Intrinsics.checkNotNullParameter(upiMpin, "upiMpin");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.upiMpin = upiMpin;
        this.seqNo = seqNo;
        this.deviceId = deviceId;
    }

    public static /* synthetic */ Jg4Z0Io9 copy$default(Jg4Z0Io9 jg4Z0Io9, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jg4Z0Io9.upiMpin;
        }
        if ((i10 & 2) != 0) {
            str2 = jg4Z0Io9.seqNo;
        }
        if ((i10 & 4) != 0) {
            str3 = jg4Z0Io9.deviceId;
        }
        return jg4Z0Io9.copy(str, str2, str3);
    }

    public final String component1() {
        return this.upiMpin;
    }

    public final String component2() {
        return this.seqNo;
    }

    public final String component3() {
        return this.deviceId;
    }

    public final Jg4Z0Io9 copy(String upiMpin, String seqNo, String deviceId) {
        Intrinsics.checkNotNullParameter(upiMpin, "upiMpin");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        return new Jg4Z0Io9(upiMpin, seqNo, deviceId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        return Intrinsics.areEqual(this.upiMpin, jg4Z0Io9.upiMpin) && Intrinsics.areEqual(this.seqNo, jg4Z0Io9.seqNo) && Intrinsics.areEqual(this.deviceId, jg4Z0Io9.deviceId);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getUpiMpin() {
        return this.upiMpin;
    }

    public int hashCode() {
        return (((this.upiMpin.hashCode() * 31) + this.seqNo.hashCode()) * 31) + this.deviceId.hashCode();
    }

    public String toString() {
        return "UpiPluginMpinDetails(upiMpin=" + this.upiMpin + ", seqNo=" + this.seqNo + ", deviceId=" + this.deviceId + ")";
    }
}
