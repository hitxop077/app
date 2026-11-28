package yadzbrf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final Object aXYSYCVY;
    public final Object eszJ2B0a;

    public AAnYcst(Object obj, Object obj2) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = obj2;
    }

    public final Object aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Object obj = this.eszJ2B0a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.aXYSYCVY;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "TargetState(initial=" + this.eszJ2B0a + ", target=" + this.aXYSYCVY + ')';
    }
}
