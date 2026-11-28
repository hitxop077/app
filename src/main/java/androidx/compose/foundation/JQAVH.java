package androidx.compose.foundation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final androidx.compose.ui.graphics.BcXKTU aXYSYCVY;
    public final float eszJ2B0a;

    public /* synthetic */ JQAVH(float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, bcXKTU);
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY);
    }

    public final androidx.compose.ui.graphics.BcXKTU eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "BorderStroke(width=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a)) + ", brush=" + this.aXYSYCVY + ')';
    }

    public JQAVH(float f10, androidx.compose.ui.graphics.BcXKTU bcXKTU) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = bcXKTU;
    }
}
