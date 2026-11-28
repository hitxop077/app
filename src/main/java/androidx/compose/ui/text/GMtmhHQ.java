package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ {
    public final AliKj1I aXYSYCVY;
    public final ItX6BnZf eszJ2B0a;

    public GMtmhHQ(ItX6BnZf itX6BnZf, AliKj1I aliKj1I) {
        this.eszJ2B0a = itX6BnZf;
        this.aXYSYCVY = aliKj1I;
    }

    public final ItX6BnZf aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMtmhHQ)) {
            return false;
        }
        GMtmhHQ gMtmhHQ = (GMtmhHQ) obj;
        return Intrinsics.areEqual(this.aXYSYCVY, gMtmhHQ.aXYSYCVY) && Intrinsics.areEqual(this.eszJ2B0a, gMtmhHQ.eszJ2B0a);
    }

    public final AliKj1I eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        ItX6BnZf itX6BnZf = this.eszJ2B0a;
        int iHashCode = (itX6BnZf != null ? itX6BnZf.hashCode() : 0) * 31;
        AliKj1I aliKj1I = this.aXYSYCVY;
        return iHashCode + (aliKj1I != null ? aliKj1I.hashCode() : 0);
    }

    public String toString() {
        return "PlatformTextStyle(spanStyle=" + this.eszJ2B0a + ", paragraphSyle=" + this.aXYSYCVY + ')';
    }

    public GMtmhHQ(boolean z10) {
        this(null, new AliKj1I(z10));
    }
}
