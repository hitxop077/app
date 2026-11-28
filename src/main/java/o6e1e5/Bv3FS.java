package o6e1e5;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public final int aXYSYCVY;
    public final Map eszJ2B0a;

    public Bv3FS(Map streamSpecs, int i10) {
        Intrinsics.checkNotNullParameter(streamSpecs, "streamSpecs");
        this.eszJ2B0a = streamSpecs;
        this.aXYSYCVY = i10;
    }

    public final Map aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && this.aXYSYCVY == bv3FS.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "StreamSpecQueryResult(streamSpecs=" + this.eszJ2B0a + ", maxSupportedFrameRate=" + this.aXYSYCVY + ')';
    }

    public /* synthetic */ Bv3FS(Map map, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? MapsKt.emptyMap() : map, (i11 & 2) != 0 ? IntCompanionObject.MAX_VALUE : i10);
    }
}
