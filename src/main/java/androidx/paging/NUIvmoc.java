package androidx.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public final ROakya aXYSYCVY;
    public final int eszJ2B0a;

    public NUIvmoc(int i10, ROakya hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = hint;
    }

    public final ROakya aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return this.eszJ2B0a == nUIvmoc.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY);
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "GenerationalViewportHint(generationId=" + this.eszJ2B0a + ", hint=" + this.aXYSYCVY + ')';
    }
}
