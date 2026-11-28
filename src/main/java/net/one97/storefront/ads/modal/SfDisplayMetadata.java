package net.one97.storefront.ads.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/ads/modal/SfDisplayMetadata;", "", "metadata", "Lnet/one97/storefront/ads/modal/SfMetadata;", "<init>", "(Lnet/one97/storefront/ads/modal/SfMetadata;)V", "getMetadata", "()Lnet/one97/storefront/ads/modal/SfMetadata;", "setMetadata", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SfDisplayMetadata {
    public static final int $stable = 8;
    private SfMetadata metadata;

    public SfDisplayMetadata(SfMetadata sfMetadata) {
        this.metadata = sfMetadata;
    }

    public static /* synthetic */ SfDisplayMetadata copy$default(SfDisplayMetadata sfDisplayMetadata, SfMetadata sfMetadata, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sfMetadata = sfDisplayMetadata.metadata;
        }
        return sfDisplayMetadata.copy(sfMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SfMetadata getMetadata() {
        return this.metadata;
    }

    public final SfDisplayMetadata copy(SfMetadata metadata) {
        return new SfDisplayMetadata(metadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SfDisplayMetadata) && Intrinsics.areEqual(this.metadata, ((SfDisplayMetadata) other).metadata);
    }

    public final SfMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        SfMetadata sfMetadata = this.metadata;
        if (sfMetadata == null) {
            return 0;
        }
        return sfMetadata.hashCode();
    }

    public final void setMetadata(SfMetadata sfMetadata) {
        this.metadata = sfMetadata;
    }

    public String toString() {
        return "SfDisplayMetadata(metadata=" + this.metadata + ")";
    }
}
