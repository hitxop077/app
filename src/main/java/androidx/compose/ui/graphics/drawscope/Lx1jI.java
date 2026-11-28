package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.C0PPI;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.ZCSXESq;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends W7Cnq5 {
    public final float aXYSYCVY;
    public final int eLbhX59K;
    public final float eszJ2B0a;
    public final C0PPI ivfTYNl;
    public final int zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = DVb0tc.eszJ2B0a.eszJ2B0a();
    public static final int oZ7qYn = ZCSXESq.eszJ2B0a.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            return Lx1jI.dUI84;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Lx1jI(float f10, float f11, int i10, int i11, C0PPI c0ppi, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, i10, i11, c0ppi);
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return this.eszJ2B0a == lx1jI.eszJ2B0a && this.aXYSYCVY == lx1jI.aXYSYCVY && DVb0tc.ivfTYNl(this.eLbhX59K, lx1jI.eLbhX59K) && ZCSXESq.ivfTYNl(this.zDWsfFRp, lx1jI.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lx1jI.ivfTYNl);
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + DVb0tc.osx7Pl0E(this.eLbhX59K)) * 31) + ZCSXESq.osx7Pl0E(this.zDWsfFRp)) * 31;
        C0PPI c0ppi = this.ivfTYNl;
        return iHashCode + (c0ppi != null ? c0ppi.hashCode() : 0);
    }

    public final C0PPI ivfTYNl() {
        return this.ivfTYNl;
    }

    public final float osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Stroke(width=" + this.eszJ2B0a + ", miter=" + this.aXYSYCVY + ", cap=" + ((Object) DVb0tc.dUI84(this.eLbhX59K)) + ", join=" + ((Object) ZCSXESq.dUI84(this.zDWsfFRp)) + ", pathEffect=" + this.ivfTYNl + ')';
    }

    public final float zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ Lx1jI(float f10, float f11, int i10, int i11, C0PPI c0ppi, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0.0f : f10, (i12 & 2) != 0 ? 4.0f : f11, (i12 & 4) != 0 ? dUI84 : i10, (i12 & 8) != 0 ? oZ7qYn : i11, (i12 & 16) != 0 ? null : c0ppi, null);
    }

    public Lx1jI(float f10, float f11, int i10, int i11, C0PPI c0ppi) {
        super(null);
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = c0ppi;
    }
}
