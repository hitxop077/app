package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SUkpKn2 extends O4dWSEah {
    public final List aXYSYCVY;
    public final long eLbhX59K;
    public final List eszJ2B0a;
    public final int ivfTYNl;
    public final long zDWsfFRp;

    public /* synthetic */ SUkpKn2(List list, List list2, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j10, j11, i10);
    }

    @Override // androidx.compose.ui.graphics.O4dWSEah
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo200createShaderuvyYCjk(long j10) {
        return SSStvurU.eszJ2B0a(fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(this.eLbhX59K) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.rjljd6i(j10) : fu36n3.W7Cnq5.uTIfLNK0(this.eLbhX59K), fu36n3.W7Cnq5.uYRSwDm(this.eLbhX59K) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.dUI84(j10) : fu36n3.W7Cnq5.uYRSwDm(this.eLbhX59K)), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(this.zDWsfFRp) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.rjljd6i(j10) : fu36n3.W7Cnq5.uTIfLNK0(this.zDWsfFRp), fu36n3.W7Cnq5.uYRSwDm(this.zDWsfFRp) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.dUI84(j10) : fu36n3.W7Cnq5.uYRSwDm(this.zDWsfFRp)), this.eszJ2B0a, this.aXYSYCVY, this.ivfTYNl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SUkpKn2)) {
            return false;
        }
        SUkpKn2 sUkpKn2 = (SUkpKn2) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, sUkpKn2.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, sUkpKn2.aXYSYCVY) && fu36n3.W7Cnq5.zPJpxWz(this.eLbhX59K, sUkpKn2.eLbhX59K) && fu36n3.W7Cnq5.zPJpxWz(this.zDWsfFRp, sUkpKn2.zDWsfFRp) && RVhqXS.osx7Pl0E(this.ivfTYNl, sUkpKn2.ivfTYNl);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    @Override // androidx.compose.ui.graphics.BcXKTU
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo202getIntrinsicSizeNHjbRc() {
        float fAbs;
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(this.eLbhX59K);
        float fAbs2 = Float.NaN;
        if (Float.isInfinite(fUTIfLNK0) || Float.isNaN(fUTIfLNK0)) {
            fAbs = Float.NaN;
        } else {
            float fUTIfLNK1 = fu36n3.W7Cnq5.uTIfLNK0(this.zDWsfFRp);
            if (Float.isInfinite(fUTIfLNK1) || Float.isNaN(fUTIfLNK1)) {
                fAbs = Float.NaN;
            } else {
                fAbs = Math.abs(fu36n3.W7Cnq5.uTIfLNK0(this.eLbhX59K) - fu36n3.W7Cnq5.uTIfLNK0(this.zDWsfFRp));
            }
        }
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(this.eLbhX59K);
        if (!Float.isInfinite(fUYRSwDm) && !Float.isNaN(fUYRSwDm)) {
            float fUYRSwDm2 = fu36n3.W7Cnq5.uYRSwDm(this.zDWsfFRp);
            if (!Float.isInfinite(fUYRSwDm2) && !Float.isNaN(fUYRSwDm2)) {
                fAbs2 = Math.abs(fu36n3.W7Cnq5.uYRSwDm(this.eLbhX59K) - fu36n3.W7Cnq5.uYRSwDm(this.zDWsfFRp));
            }
        }
        return fu36n3.SFMiYa.eszJ2B0a(fAbs, fAbs2);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        List list = this.aXYSYCVY;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + fu36n3.W7Cnq5.yxejkub(this.eLbhX59K)) * 31) + fu36n3.W7Cnq5.yxejkub(this.zDWsfFRp)) * 31) + RVhqXS.dUI84(this.ivfTYNl);
    }

    public String toString() {
        String str;
        String str2 = "";
        if (fu36n3.GU39Hcg.aXYSYCVY(this.eLbhX59K)) {
            str = "start=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.eLbhX59K)) + ", ";
        } else {
            str = "";
        }
        if (fu36n3.GU39Hcg.aXYSYCVY(this.zDWsfFRp)) {
            str2 = "end=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.zDWsfFRp)) + ", ";
        }
        return "LinearGradient(colors=" + this.eszJ2B0a + ", stops=" + this.aXYSYCVY + ", " + str + str2 + "tileMode=" + ((Object) RVhqXS.oZ7qYn(this.ivfTYNl)) + ')';
    }

    public SUkpKn2(List list, List list2, long j10, long j11, int i10) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
        this.eLbhX59K = j10;
        this.zDWsfFRp = j11;
        this.ivfTYNl = i10;
    }
}
