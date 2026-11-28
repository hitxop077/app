package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kzoay5 extends O4dWSEah {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final long eszJ2B0a;

    public /* synthetic */ Kzoay5(long j10, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, list, list2);
    }

    @Override // androidx.compose.ui.graphics.O4dWSEah
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo200createShaderuvyYCjk(long j10) {
        long jEszJ2B0a;
        if (fu36n3.GU39Hcg.zDWsfFRp(this.eszJ2B0a)) {
            jEszJ2B0a = fu36n3.SFMiYa.aXYSYCVY(j10);
        } else {
            jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(this.eszJ2B0a) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.rjljd6i(j10) : fu36n3.W7Cnq5.uTIfLNK0(this.eszJ2B0a), fu36n3.W7Cnq5.uYRSwDm(this.eszJ2B0a) == Float.POSITIVE_INFINITY ? fu36n3.VVpVRy.dUI84(j10) : fu36n3.W7Cnq5.uYRSwDm(this.eszJ2B0a));
        }
        return SSStvurU.zDWsfFRp(jEszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kzoay5)) {
            return false;
        }
        Kzoay5 kzoay5 = (Kzoay5) obj;
        return fu36n3.W7Cnq5.zPJpxWz(this.eszJ2B0a, kzoay5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, kzoay5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, kzoay5.eLbhX59K);
    }

    public int hashCode() {
        int iYxejkub = ((fu36n3.W7Cnq5.yxejkub(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31;
        List list = this.eLbhX59K;
        return iYxejkub + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str;
        if (fu36n3.GU39Hcg.eLbhX59K(this.eszJ2B0a)) {
            str = "center=" + ((Object) fu36n3.W7Cnq5.oyaOvpOs(this.eszJ2B0a)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.aXYSYCVY + ", stops=" + this.eLbhX59K + ')';
    }

    public Kzoay5(long j10, List list, List list2) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = list;
        this.eLbhX59K = list2;
    }
}
