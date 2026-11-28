package net.one97.paytm.pluginupi.common.model.transaction;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RkdvoZ extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;
    private final String deviceId;
    private final List<GU39Hcg> featureActionMapping;
    private final String mobile;

    public RkdvoZ(String deviceId, List<GU39Hcg> featureActionMapping, String mobile) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(featureActionMapping, "featureActionMapping");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.deviceId = deviceId;
        this.featureActionMapping = featureActionMapping;
        this.mobile = mobile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RkdvoZ copy$default(RkdvoZ rkdvoZ, String str, List list, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rkdvoZ.deviceId;
        }
        if ((i10 & 2) != 0) {
            list = rkdvoZ.featureActionMapping;
        }
        if ((i10 & 4) != 0) {
            str2 = rkdvoZ.mobile;
        }
        return rkdvoZ.copy(str, list, str2);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final List<GU39Hcg> component2() {
        return this.featureActionMapping;
    }

    public final String component3() {
        return this.mobile;
    }

    public final RkdvoZ copy(String deviceId, List<GU39Hcg> featureActionMapping, String mobile) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(featureActionMapping, "featureActionMapping");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        return new RkdvoZ(deviceId, featureActionMapping, mobile);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return Intrinsics.areEqual(this.deviceId, rkdvoZ.deviceId) && Intrinsics.areEqual(this.featureActionMapping, rkdvoZ.featureActionMapping) && Intrinsics.areEqual(this.mobile, rkdvoZ.mobile);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final List<GU39Hcg> getFeatureActionMapping() {
        return this.featureActionMapping;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public int hashCode() {
        return (((this.deviceId.hashCode() * 31) + this.featureActionMapping.hashCode()) * 31) + this.mobile.hashCode();
    }

    public String toString() {
        return "SmartTransferFeature(deviceId=" + this.deviceId + ", featureActionMapping=" + this.featureActionMapping + ", mobile=" + this.mobile + ")";
    }
}
