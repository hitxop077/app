package androidx.camera.core.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SvaBAkIt {
    public final Map aXYSYCVY;
    public final int eLbhX59K;
    public final Map eszJ2B0a;

    public SvaBAkIt(Map useCaseStreamSpecs, Map attachedSurfaceStreamSpecs, int i10) {
        Intrinsics.checkNotNullParameter(useCaseStreamSpecs, "useCaseStreamSpecs");
        Intrinsics.checkNotNullParameter(attachedSurfaceStreamSpecs, "attachedSurfaceStreamSpecs");
        this.eszJ2B0a = useCaseStreamSpecs;
        this.aXYSYCVY = attachedSurfaceStreamSpecs;
        this.eLbhX59K = i10;
    }

    public final Map aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SvaBAkIt)) {
            return false;
        }
        SvaBAkIt svaBAkIt = (SvaBAkIt) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, svaBAkIt.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, svaBAkIt.aXYSYCVY) && this.eLbhX59K == svaBAkIt.eLbhX59K;
    }

    public final Map eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "SurfaceStreamSpecQueryResult(useCaseStreamSpecs=" + this.eszJ2B0a + ", attachedSurfaceStreamSpecs=" + this.aXYSYCVY + ", maxSupportedFrameRate=" + this.eLbhX59K + ')';
    }
}
