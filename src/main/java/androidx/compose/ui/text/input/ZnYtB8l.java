package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l {
    public final AfGFIA aXYSYCVY;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;

    public ZnYtB8l(androidx.compose.ui.text.LNd998w lNd998w, AfGFIA afGFIA) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = afGFIA;
    }

    public final androidx.compose.ui.text.LNd998w aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZnYtB8l)) {
            return false;
        }
        ZnYtB8l znYtB8l = (ZnYtB8l) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, znYtB8l.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, znYtB8l.aXYSYCVY);
    }

    public final AfGFIA eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "TransformedText(text=" + ((Object) this.eszJ2B0a) + ", offsetMapping=" + this.aXYSYCVY + ')';
    }
}
