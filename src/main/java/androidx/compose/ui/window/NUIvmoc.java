package androidx.compose.ui.window;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final int eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean osx7Pl0E;
    public final boolean zDWsfFRp;

    public NUIvmoc(int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
        this.osx7Pl0E = z14;
    }

    public final boolean aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return this.eszJ2B0a == nUIvmoc.eszJ2B0a && this.aXYSYCVY == nUIvmoc.aXYSYCVY && this.eLbhX59K == nUIvmoc.eLbhX59K && this.zDWsfFRp == nUIvmoc.zDWsfFRp && this.ivfTYNl == nUIvmoc.ivfTYNl && this.osx7Pl0E == nUIvmoc.osx7Pl0E;
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E);
    }

    public final boolean ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ NUIvmoc(boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? true : z13);
    }

    public NUIvmoc(boolean z10, boolean z11, boolean z12, boolean z13) {
        this(z10, z11, z12, O5Z56VT6.Inherit, true, z13);
    }

    public /* synthetic */ NUIvmoc(boolean z10, boolean z11, boolean z12, O5Z56VT6 o5z56vt6, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12, (i10 & 8) != 0 ? O5Z56VT6.Inherit : o5z56vt6, (i10 & 16) != 0 ? true : z13, (i10 & 32) != 0 ? true : z14);
    }

    public NUIvmoc(boolean z10, boolean z11, boolean z12, O5Z56VT6 o5z56vt6, boolean z13, boolean z14) {
        this(z10, z11, z12, o5z56vt6, z13, z14, false);
    }

    public NUIvmoc(boolean z10, boolean z11, boolean z12, O5Z56VT6 o5z56vt6, boolean z13, boolean z14, boolean z15) {
        this(RFQ3AA8.oZ7qYn(z10, o5z56vt6, z14), o5z56vt6 == O5Z56VT6.Inherit, z11, z12, z13, z15);
    }
}
