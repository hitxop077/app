package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CkUmZ9 {
    public final int aXYSYCVY;
    public final Object eszJ2B0a;

    public CkUmZ9(Object obj, int i10) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CkUmZ9)) {
            return false;
        }
        CkUmZ9 ckUmZ9 = (CkUmZ9) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ckUmZ9.eszJ2B0a) && this.aXYSYCVY == ckUmZ9.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "SourceInformationSlotTableGroupIdentity(parentIdentity=" + this.eszJ2B0a + ", index=" + this.aXYSYCVY + ')';
    }
}
