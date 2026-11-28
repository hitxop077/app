package androidx.compose.material;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class KpPYc30 implements androidx.compose.foundation.Kuh1mAB7 {
    public final float aXYSYCVY;
    public final androidx.compose.ui.graphics.IDClkQ0 eLbhX59K;
    public final boolean eszJ2B0a;
    public final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.graphics.IDClkQ0 {
        public MY3jR() {
        }

        @Override // androidx.compose.ui.graphics.IDClkQ0
        /* JADX INFO: renamed from: invoke-0d7_KjU */
        public final long mo143invoke0d7_KjU() {
            return KpPYc30.this.zDWsfFRp;
        }
    }

    public /* synthetic */ KpPYc30(boolean z10, float f10, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, j10);
    }

    @Override // androidx.compose.foundation.Kuh1mAB7
    public androidx.compose.ui.node.JQAVH create(androidx.compose.foundation.interaction.Lx1jI lx1jI) {
        androidx.compose.ui.graphics.IDClkQ0 mY3jR = this.eLbhX59K;
        if (mY3jR == null) {
            mY3jR = new MY3jR();
        }
        return new H8UuVVi(lx1jI, this.eszJ2B0a, this.aXYSYCVY, mY3jR, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KpPYc30)) {
            return false;
        }
        KpPYc30 kpPYc30 = (KpPYc30) obj;
        if (this.eszJ2B0a == kpPYc30.eszJ2B0a && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, kpPYc30.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, kpPYc30.eLbhX59K)) {
            return androidx.compose.ui.graphics.ANa7XE.yxejkub(this.zDWsfFRp, kpPYc30.zDWsfFRp);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31;
        androidx.compose.ui.graphics.IDClkQ0 iDClkQ0 = this.eLbhX59K;
        return ((iHashCode + (iDClkQ0 != null ? iDClkQ0.hashCode() : 0)) * 31) + androidx.compose.ui.graphics.ANa7XE.n84TFkA9(this.zDWsfFRp);
    }

    public KpPYc30(boolean z10, float f10, androidx.compose.ui.graphics.IDClkQ0 iDClkQ0, long j10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = f10;
        this.eLbhX59K = iDClkQ0;
        this.zDWsfFRp = j10;
    }

    public KpPYc30(boolean z10, float f10, long j10) {
        this(z10, f10, (androidx.compose.ui.graphics.IDClkQ0) null, j10);
    }
}
