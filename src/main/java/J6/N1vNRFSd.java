package J6;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public final Rect aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final Float osx7Pl0E;
    public final AAnYcst.MY3jR zDWsfFRp;

    public N1vNRFSd(String text, Rect rect, boolean z10, AAnYcst.MY3jR metadata, int i10, Float f10) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.eszJ2B0a = text;
        this.aXYSYCVY = rect;
        this.eLbhX59K = z10;
        this.zDWsfFRp = metadata;
        this.ivfTYNl = i10;
        this.osx7Pl0E = f10;
    }

    public final int aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && this.ivfTYNl == n1vNRFSd.ivfTYNl && Intrinsics.areEqual((Object) this.osx7Pl0E, (Object) n1vNRFSd.osx7Pl0E);
    }

    public final Float eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Rect rect = this.aXYSYCVY;
        int iHashCode2 = (((((((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Integer.hashCode(this.ivfTYNl)) * 31;
        Float f10 = this.osx7Pl0E;
        return iHashCode2 + (f10 != null ? f10.hashCode() : 0);
    }

    public String toString() {
        return "TextRecognitionData(text=" + this.eszJ2B0a + ", bounds=" + this.aXYSYCVY + ", isValidAlphanumeric=" + this.eLbhX59K + ", metadata=" + this.zDWsfFRp + ", sampleCount=" + this.ivfTYNl + ", averageConfidence=" + this.osx7Pl0E + ")";
    }
}
