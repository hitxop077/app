package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;

    public JmXmcSi(Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public final Jg4Z0Io9 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, jmXmcSi.eszJ2B0a) && this.aXYSYCVY == jmXmcSi.aXYSYCVY && this.eLbhX59K == jmXmcSi.eLbhX59K;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.eszJ2B0a + ", startIndex=" + this.aXYSYCVY + ", endIndex=" + this.eLbhX59K + ')';
    }
}
