package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IWl30kg extends O4dWSEah {
    public final List aXYSYCVY;
    public final long eLbhX59K;
    public final List eszJ2B0a;
    public final int ivfTYNl;
    public final float zDWsfFRp;

    public /* synthetic */ IWl30kg(List list, List list2, long j10, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j10, f10, i10);
    }

    @Override // androidx.compose.ui.graphics.O4dWSEah
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo200createShaderuvyYCjk(long j10) {
        float fRjljd6i;
        float fDUI84;
        if (fu36n3.GU39Hcg.zDWsfFRp(this.eLbhX59K)) {
            long jAXYSYCVY = fu36n3.SFMiYa.aXYSYCVY(j10);
            fRjljd6i = fu36n3.W7Cnq5.uTIfLNK0(jAXYSYCVY);
            fDUI84 = fu36n3.W7Cnq5.uYRSwDm(jAXYSYCVY);
        } else {
            fRjljd6i = fu36n3.W7Cnq5.uTIfLNK0(this.eLbhX59K) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.rjljd6i(j10) : fu36n3.W7Cnq5.uTIfLNK0(this.eLbhX59K);
            fDUI84 = fu36n3.W7Cnq5.uYRSwDm(this.eLbhX59K) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.dUI84(j10) : fu36n3.W7Cnq5.uYRSwDm(this.eLbhX59K);
        }
        List list = this.eszJ2B0a;
        List list2 = this.aXYSYCVY;
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(fRjljd6i, fDUI84);
        float fOZ7qYn = this.zDWsfFRp;
        if (fOZ7qYn == Float.POSITIVE_INFINITY) {
            fOZ7qYn = fu36n3.VVpVRy.oZ7qYn(j10) / 2;
        }
        return SSStvurU.eLbhX59K(jEszJ2B0a, fOZ7qYn, list, list2, this.ivfTYNl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IWl30kg)) {
            return false;
        }
        IWl30kg iWl30kg = (IWl30kg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, iWl30kg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, iWl30kg.aXYSYCVY) && fu36n3.W7Cnq5.zPJpxWz(this.eLbhX59K, iWl30kg.eLbhX59K) && this.zDWsfFRp == iWl30kg.zDWsfFRp && RVhqXS.osx7Pl0E(this.ivfTYNl, iWl30kg.ivfTYNl);
    }

    @Override // androidx.compose.ui.graphics.BcXKTU
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo202getIntrinsicSizeNHjbRc() {
        float f10 = this.zDWsfFRp;
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            return fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
        }
        float f11 = this.zDWsfFRp;
        float f12 = 2;
        return fu36n3.SFMiYa.eszJ2B0a(f11 * f12, f11 * f12);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        List list = this.aXYSYCVY;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + fu36n3.W7Cnq5.yxejkub(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp)) * 31) + RVhqXS.dUI84(this.ivfTYNl);
    }

    public String toString() {
        String str;
        String str2 = "";
        if (fu36n3.GU39Hcg.eLbhX59K(this.eLbhX59K)) {
            str = "center=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.eLbhX59K)) + ", ";
        } else {
            str = "";
        }
        float f10 = this.zDWsfFRp;
        if (!Float.isInfinite(f10) && !Float.isNaN(f10)) {
            str2 = "radius=" + this.zDWsfFRp + ", ";
        }
        return "RadialGradient(colors=" + this.eszJ2B0a + ", stops=" + this.aXYSYCVY + ", " + str + str2 + "tileMode=" + ((Object) RVhqXS.oZ7qYn(this.ivfTYNl)) + ')';
    }

    public IWl30kg(List list, List list2, long j10, float f10, int i10) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
        this.eLbhX59K = j10;
        this.zDWsfFRp = f10;
        this.ivfTYNl = i10;
    }
}
