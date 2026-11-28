package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F implements SFMiYa, Lx1jI {
    public final long aXYSYCVY;
    public final /* synthetic */ Bv3FS eLbhX59K;
    public final fxz8mb.LNd998w eszJ2B0a;

    public /* synthetic */ U080F(fxz8mb.LNd998w lNd998w, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, j10);
    }

    @Override // androidx.compose.foundation.layout.Lx1jI
    public androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        return this.eLbhX59K.dUI84(jqavh, rfq3aa8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, u080f.eszJ2B0a) && fxz8mb.AAnYcst.osx7Pl0E(this.aXYSYCVY, u080f.aXYSYCVY);
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + fxz8mb.AAnYcst.yxejkub(this.aXYSYCVY);
    }

    @Override // androidx.compose.foundation.layout.SFMiYa
    public float ivfTYNl() {
        return fxz8mb.AAnYcst.oZ7qYn(zDWsfFRp()) ? this.eszJ2B0a.n84TFkA9(fxz8mb.AAnYcst.q1ORKN(zDWsfFRp())) : fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
    }

    @Override // androidx.compose.foundation.layout.SFMiYa
    public float oZ7qYn() {
        return fxz8mb.AAnYcst.dUI84(zDWsfFRp()) ? this.eszJ2B0a.n84TFkA9(fxz8mb.AAnYcst.qLLw0g(zDWsfFRp())) : fxz8mb.GU39Hcg.vo5p9AUA.aXYSYCVY();
    }

    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.eszJ2B0a + ", constraints=" + ((Object) fxz8mb.AAnYcst.rJCQt16(this.aXYSYCVY)) + ')';
    }

    @Override // androidx.compose.foundation.layout.SFMiYa
    public long zDWsfFRp() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.foundation.layout.Lx1jI
    public androidx.compose.ui.JQAVH zPJpxWz(androidx.compose.ui.JQAVH jqavh) {
        return this.eLbhX59K.zPJpxWz(jqavh);
    }

    public U080F(fxz8mb.LNd998w lNd998w, long j10) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = j10;
        this.eLbhX59K = Bv3FS.eszJ2B0a;
    }
}
