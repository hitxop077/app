package androidx.compose.material;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya {
    public final r11p5ikb.MY3jR aXYSYCVY;
    public final r11p5ikb.MY3jR eLbhX59K;
    public final r11p5ikb.MY3jR eszJ2B0a;

    public ROakya(r11p5ikb.MY3jR mY3jR, r11p5ikb.MY3jR mY3jR2, r11p5ikb.MY3jR mY3jR3) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR2;
        this.eLbhX59K = mY3jR3;
    }

    public final r11p5ikb.MY3jR aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final r11p5ikb.MY3jR eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ROakya)) {
            return false;
        }
        ROakya rOakya = (ROakya) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rOakya.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rOakya.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rOakya.eLbhX59K);
    }

    public final r11p5ikb.MY3jR eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "Shapes(small=" + this.eszJ2B0a + ", medium=" + this.aXYSYCVY + ", large=" + this.eLbhX59K + ')';
    }

    public /* synthetic */ ROakya(r11p5ikb.MY3jR mY3jR, r11p5ikb.MY3jR mY3jR2, r11p5ikb.MY3jR mY3jR3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(4)) : mY3jR, (i10 & 2) != 0 ? r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(4)) : mY3jR2, (i10 & 4) != 0 ? r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(0)) : mY3jR3);
    }
}
