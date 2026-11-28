package E3;

import androidx.compose.animation.core.QChIE25g;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import fu36n3.GU39Hcg;
import fu36n3.VVpVRy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements AAnYcst {
    public final long aXYSYCVY;
    public final QChIE25g eLbhX59K;
    public final float zDWsfFRp;

    public /* synthetic */ MY3jR(long j10, QChIE25g qChIE25g, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, qChIE25g, f10);
    }

    @Override // E3.AAnYcst
    public QChIE25g aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // E3.AAnYcst
    public float eLbhX59K(float f10) {
        float f11 = this.zDWsfFRp;
        return f10 <= f11 ? N1vNRFSd.aXYSYCVY(0.0f, 1.0f, f10 / f11) : N1vNRFSd.aXYSYCVY(1.0f, 0.0f, (f10 - f11) / (1.0f - f11));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return ANa7XE.yxejkub(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Float.compare(this.zDWsfFRp, mY3jR.zDWsfFRp) == 0;
    }

    @Override // E3.AAnYcst
    public BcXKTU eszJ2B0a(float f10, long j10) {
        return BcXKTU.MY3jR.zPJpxWz(BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(ANa7XE.uTIfLNK0(this.aXYSYCVY, 0.0f, 0.0f, 0.0f, 0.0f, 14, null)), ANa7XE.rjljd6i(this.aXYSYCVY), ANa7XE.rjljd6i(ANa7XE.uTIfLNK0(this.aXYSYCVY, 0.0f, 0.0f, 0.0f, 0.0f, 14, null))}), GU39Hcg.eszJ2B0a(0.0f, 0.0f), RangesKt.coerceAtLeast(Math.max(VVpVRy.rjljd6i(j10), VVpVRy.dUI84(j10)) * f10 * 2, 0.01f), 0, 8, null);
    }

    public int hashCode() {
        return (((ANa7XE.n84TFkA9(this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode()) * 31) + Float.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "Shimmer(highlightColor=" + ANa7XE.bsO5Vo(this.aXYSYCVY) + ", animationSpec=" + this.eLbhX59K + ", progressForMaxAlpha=" + this.zDWsfFRp + ")";
    }

    public MY3jR(long j10, QChIE25g animationSpec, float f10) {
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        this.aXYSYCVY = j10;
        this.eLbhX59K = animationSpec;
        this.zDWsfFRp = f10;
    }
}
