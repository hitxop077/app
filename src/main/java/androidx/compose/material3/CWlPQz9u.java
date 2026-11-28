package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u {
    public final boolean aXYSYCVY;
    public final androidx.compose.ui.window.O5Z56VT6 eszJ2B0a;

    public CWlPQz9u(androidx.compose.ui.window.O5Z56VT6 o5z56vt6, boolean z10) {
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = z10;
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CWlPQz9u) && this.eszJ2B0a == ((CWlPQz9u) obj).eszJ2B0a;
    }

    public final androidx.compose.ui.window.O5Z56VT6 eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public /* synthetic */ CWlPQz9u(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }

    public CWlPQz9u(boolean z10) {
        this(androidx.compose.ui.window.O5Z56VT6.Inherit, z10);
    }
}
