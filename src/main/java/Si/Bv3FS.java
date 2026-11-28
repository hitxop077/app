package Si;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS {
    public final XbU7b aXYSYCVY;
    public final String[] eszJ2B0a;

    public Bv3FS(String[] arrayPermission, XbU7b permissionGrantedRequirement) {
        Intrinsics.checkNotNullParameter(arrayPermission, "arrayPermission");
        Intrinsics.checkNotNullParameter(permissionGrantedRequirement, "permissionGrantedRequirement");
        this.eszJ2B0a = arrayPermission;
        this.aXYSYCVY = permissionGrantedRequirement;
    }

    public final XbU7b aXYSYCVY() {
        return this.aXYSYCVY;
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

    public final String[] eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "PhoenixPermission(arrayPermission=" + Arrays.toString(this.eszJ2B0a) + ", permissionGrantedRequirement=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ Bv3FS(String[] strArr, XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr, (i10 & 2) != 0 ? XbU7b.ALL_MANDATORY : xbU7b);
    }
}
