package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class KpPYc30 {
    public final r11p5ikb.MY3jR aXYSYCVY;
    public final r11p5ikb.MY3jR eLbhX59K;
    public final r11p5ikb.MY3jR eszJ2B0a;
    public final r11p5ikb.MY3jR ivfTYNl;
    public final r11p5ikb.MY3jR zDWsfFRp;

    public KpPYc30(r11p5ikb.MY3jR mY3jR, r11p5ikb.MY3jR mY3jR2, r11p5ikb.MY3jR mY3jR3, r11p5ikb.MY3jR mY3jR4, r11p5ikb.MY3jR mY3jR5) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR2;
        this.eLbhX59K = mY3jR3;
        this.zDWsfFRp = mY3jR4;
        this.ivfTYNl = mY3jR5;
    }

    public final r11p5ikb.MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final r11p5ikb.MY3jR eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KpPYc30)) {
            return false;
        }
        KpPYc30 kpPYc30 = (KpPYc30) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, kpPYc30.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, kpPYc30.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, kpPYc30.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, kpPYc30.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, kpPYc30.ivfTYNl);
    }

    public final r11p5ikb.MY3jR eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final r11p5ikb.MY3jR ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "Shapes(extraSmall=" + this.eszJ2B0a + ", small=" + this.aXYSYCVY + ", medium=" + this.eLbhX59K + ", large=" + this.zDWsfFRp + ", extraLarge=" + this.ivfTYNl + ')';
    }

    public final r11p5ikb.MY3jR zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ KpPYc30(r11p5ikb.MY3jR mY3jR, r11p5ikb.MY3jR mY3jR2, r11p5ikb.MY3jR mY3jR3, r11p5ikb.MY3jR mY3jR4, r11p5ikb.MY3jR mY3jR5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? D4KLUvX.eszJ2B0a.aXYSYCVY() : mY3jR, (i10 & 2) != 0 ? D4KLUvX.eszJ2B0a.ivfTYNl() : mY3jR2, (i10 & 4) != 0 ? D4KLUvX.eszJ2B0a.zDWsfFRp() : mY3jR3, (i10 & 8) != 0 ? D4KLUvX.eszJ2B0a.eLbhX59K() : mY3jR4, (i10 & 16) != 0 ? D4KLUvX.eszJ2B0a.eszJ2B0a() : mY3jR5);
    }
}
