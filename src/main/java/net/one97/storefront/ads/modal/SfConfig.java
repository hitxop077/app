package net.one97.storefront.ads.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/ads/modal/SfConfig;", "", "trackingPixel", "", "<init>", "(Ljava/lang/String;)V", "getTrackingPixel", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SfConfig {
    public static final int $stable = 0;
    private final String trackingPixel;

    public SfConfig(String str) {
        this.trackingPixel = str;
    }

    public static /* synthetic */ SfConfig copy$default(SfConfig sfConfig, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sfConfig.trackingPixel;
        }
        return sfConfig.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrackingPixel() {
        return this.trackingPixel;
    }

    public final SfConfig copy(String trackingPixel) {
        return new SfConfig(trackingPixel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SfConfig) && Intrinsics.areEqual(this.trackingPixel, ((SfConfig) other).trackingPixel);
    }

    public final String getTrackingPixel() {
        return this.trackingPixel;
    }

    public int hashCode() {
        String str = this.trackingPixel;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "SfConfig(trackingPixel=" + this.trackingPixel + ")";
    }
}
