package p075cc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public String eszJ2B0a;

    public MY3jR(String widgetType, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        this.eszJ2B0a = widgetType;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final void eLbhX59K(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "PulsePrefObject(widgetType=" + this.eszJ2B0a + ", isAdded=" + this.aXYSYCVY + ", isPulseEventSent=" + this.eLbhX59K + ")";
    }

    public final void zDWsfFRp(boolean z10) {
        this.eLbhX59K = z10;
    }
}
