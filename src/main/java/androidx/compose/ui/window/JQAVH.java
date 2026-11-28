package androidx.compose.ui.window;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH {
    public final boolean aXYSYCVY;
    public final O5Z56VT6 eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean zDWsfFRp;

    public JQAVH(boolean z10, boolean z11, O5Z56VT6 o5z56vt6, boolean z12, boolean z13) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = o5z56vt6;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return this.eszJ2B0a == jqavh.eszJ2B0a && this.aXYSYCVY == jqavh.aXYSYCVY && this.eLbhX59K == jqavh.eLbhX59K && this.zDWsfFRp == jqavh.zDWsfFRp && this.ivfTYNl == jqavh.ivfTYNl;
    }

    public final boolean eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl);
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final O5Z56VT6 zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ JQAVH(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? true : z12);
    }

    public JQAVH(boolean z10, boolean z11, boolean z12) {
        this(z10, z11, O5Z56VT6.Inherit, z12, true);
    }
}
