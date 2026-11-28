package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PNhZ1c {
    public boolean aXYSYCVY;
    public JmXmcSi eLbhX59K;
    public float eszJ2B0a;

    public PNhZ1c(float f10, boolean z10, JmXmcSi jmXmcSi, PGzD6265 pGzD6265) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = jmXmcSi;
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void dUI84(float f10) {
        this.eszJ2B0a = f10;
    }

    public final PGzD6265 eLbhX59K() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PNhZ1c)) {
            return false;
        }
        PNhZ1c pNhZ1c = (PNhZ1c) obj;
        return Float.compare(this.eszJ2B0a, pNhZ1c.eszJ2B0a) == 0 && this.aXYSYCVY == pNhZ1c.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, pNhZ1c.eLbhX59K) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final JmXmcSi eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31;
        JmXmcSi jmXmcSi = this.eLbhX59K;
        return (iHashCode + (jmXmcSi == null ? 0 : jmXmcSi.hashCode())) * 31;
    }

    public final void ivfTYNl(JmXmcSi jmXmcSi) {
        this.eLbhX59K = jmXmcSi;
    }

    public final void osx7Pl0E(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public String toString() {
        return "RowColumnParentData(weight=" + this.eszJ2B0a + ", fill=" + this.aXYSYCVY + ", crossAxisAlignment=" + this.eLbhX59K + ", flowLayoutData=" + ((Object) null) + ')';
    }

    public final float zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ PNhZ1c(float f10, boolean z10, JmXmcSi jmXmcSi, PGzD6265 pGzD6265, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : jmXmcSi, (i10 & 8) != 0 ? null : pGzD6265);
    }
}
