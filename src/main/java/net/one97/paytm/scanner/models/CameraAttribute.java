package net.one97.paytm.scanner.models;

import android.util.SizeF;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003Jh\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lnet/one97/paytm/scanner/models/CameraAttribute;", "", "minFocalLength", "", "maxFocalLength", "minAperture", "maxAperture", "sensorSize", "Landroid/util/SizeF;", "opticalZoom", "hdr", "", "", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Landroid/util/SizeF;Ljava/lang/Float;Ljava/util/Set;)V", "getMinFocalLength", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMaxFocalLength", "getMinAperture", "getMaxAperture", "getSensorSize", "()Landroid/util/SizeF;", "getOpticalZoom", "getHdr", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Landroid/util/SizeF;Ljava/lang/Float;Ljava/util/Set;)Lnet/one97/paytm/scanner/models/CameraAttribute;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CameraAttribute {
    private final Set<Long> hdr;
    private final Float maxAperture;
    private final Float maxFocalLength;
    private final Float minAperture;
    private final Float minFocalLength;
    private final Float opticalZoom;
    private final SizeF sensorSize;

    public CameraAttribute(Float f10, Float f11, Float f12, Float f13, SizeF sizeF, Float f14, Set<Long> set) {
        this.minFocalLength = f10;
        this.maxFocalLength = f11;
        this.minAperture = f12;
        this.maxAperture = f13;
        this.sensorSize = sizeF;
        this.opticalZoom = f14;
        this.hdr = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CameraAttribute copy$default(CameraAttribute cameraAttribute, Float f10, Float f11, Float f12, Float f13, SizeF sizeF, Float f14, Set set, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = cameraAttribute.minFocalLength;
        }
        if ((i10 & 2) != 0) {
            f11 = cameraAttribute.maxFocalLength;
        }
        if ((i10 & 4) != 0) {
            f12 = cameraAttribute.minAperture;
        }
        if ((i10 & 8) != 0) {
            f13 = cameraAttribute.maxAperture;
        }
        if ((i10 & 16) != 0) {
            sizeF = cameraAttribute.sensorSize;
        }
        if ((i10 & 32) != 0) {
            f14 = cameraAttribute.opticalZoom;
        }
        if ((i10 & 64) != 0) {
            set = cameraAttribute.hdr;
        }
        Float f15 = f14;
        Set set2 = set;
        SizeF sizeF2 = sizeF;
        Float f16 = f12;
        return cameraAttribute.copy(f10, f11, f16, f13, sizeF2, f15, set2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getMinFocalLength() {
        return this.minFocalLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getMaxFocalLength() {
        return this.maxFocalLength;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getMinAperture() {
        return this.minAperture;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getMaxAperture() {
        return this.maxAperture;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SizeF getSensorSize() {
        return this.sensorSize;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Float getOpticalZoom() {
        return this.opticalZoom;
    }

    public final Set<Long> component7() {
        return this.hdr;
    }

    public final CameraAttribute copy(Float minFocalLength, Float maxFocalLength, Float minAperture, Float maxAperture, SizeF sensorSize, Float opticalZoom, Set<Long> hdr) {
        return new CameraAttribute(minFocalLength, maxFocalLength, minAperture, maxAperture, sensorSize, opticalZoom, hdr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraAttribute)) {
            return false;
        }
        CameraAttribute cameraAttribute = (CameraAttribute) other;
        return Intrinsics.areEqual((Object) this.minFocalLength, (Object) cameraAttribute.minFocalLength) && Intrinsics.areEqual((Object) this.maxFocalLength, (Object) cameraAttribute.maxFocalLength) && Intrinsics.areEqual((Object) this.minAperture, (Object) cameraAttribute.minAperture) && Intrinsics.areEqual((Object) this.maxAperture, (Object) cameraAttribute.maxAperture) && Intrinsics.areEqual(this.sensorSize, cameraAttribute.sensorSize) && Intrinsics.areEqual((Object) this.opticalZoom, (Object) cameraAttribute.opticalZoom) && Intrinsics.areEqual(this.hdr, cameraAttribute.hdr);
    }

    public final Set<Long> getHdr() {
        return this.hdr;
    }

    public final Float getMaxAperture() {
        return this.maxAperture;
    }

    public final Float getMaxFocalLength() {
        return this.maxFocalLength;
    }

    public final Float getMinAperture() {
        return this.minAperture;
    }

    public final Float getMinFocalLength() {
        return this.minFocalLength;
    }

    public final Float getOpticalZoom() {
        return this.opticalZoom;
    }

    public final SizeF getSensorSize() {
        return this.sensorSize;
    }

    public int hashCode() {
        Float f10 = this.minFocalLength;
        int iHashCode = (f10 == null ? 0 : f10.hashCode()) * 31;
        Float f11 = this.maxFocalLength;
        int iHashCode2 = (iHashCode + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.minAperture;
        int iHashCode3 = (iHashCode2 + (f12 == null ? 0 : f12.hashCode())) * 31;
        Float f13 = this.maxAperture;
        int iHashCode4 = (iHashCode3 + (f13 == null ? 0 : f13.hashCode())) * 31;
        SizeF sizeF = this.sensorSize;
        int iHashCode5 = (iHashCode4 + (sizeF == null ? 0 : sizeF.hashCode())) * 31;
        Float f14 = this.opticalZoom;
        int iHashCode6 = (iHashCode5 + (f14 == null ? 0 : f14.hashCode())) * 31;
        Set<Long> set = this.hdr;
        return iHashCode6 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "CameraAttribute(minFocalLength=" + this.minFocalLength + ", maxFocalLength=" + this.maxFocalLength + ", minAperture=" + this.minAperture + ", maxAperture=" + this.maxAperture + ", sensorSize=" + this.sensorSize + ", opticalZoom=" + this.opticalZoom + ", hdr=" + this.hdr + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CameraAttribute(Float f10, Float f11, Float f12, Float f13, SizeF sizeF, Float f14, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int i11 = i10 & 2;
        Float fValueOf = Float.valueOf(0.0f);
        this(f10, i11 != 0 ? fValueOf : f11, f12, (i10 & 8) != 0 ? fValueOf : f13, sizeF, f14, set);
    }
}
