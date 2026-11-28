package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public final Function1 aXYSYCVY;
    public final androidx.compose.animation.core.EY5bX eLbhX59K;
    public final androidx.compose.ui.RFQ3AA8 eszJ2B0a;
    public final boolean zDWsfFRp;

    public VI3TfJlk(androidx.compose.ui.RFQ3AA8 rfq3aa8, Function1 function1, androidx.compose.animation.core.EY5bX eY5bX, boolean z10) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = function1;
        this.eLbhX59K = eY5bX;
        this.zDWsfFRp = z10;
    }

    public final androidx.compose.animation.core.EY5bX aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vI3TfJlk.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vI3TfJlk.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, vI3TfJlk.eLbhX59K) && this.zDWsfFRp == vI3TfJlk.zDWsfFRp;
    }

    public final androidx.compose.ui.RFQ3AA8 eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "ChangeSize(alignment=" + this.eszJ2B0a + ", size=" + this.aXYSYCVY + ", animationSpec=" + this.eLbhX59K + ", clip=" + this.zDWsfFRp + ')';
    }

    public final Function1 zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
