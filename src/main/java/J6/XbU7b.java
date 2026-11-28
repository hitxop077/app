package J6;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public final Rect aXYSYCVY;
    public final long eLbhX59K;
    public final String eszJ2B0a;
    public final Float ivfTYNl;
    public final int zDWsfFRp;

    public XbU7b(String text, Rect rect, long j10, int i10, Float f10) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.eszJ2B0a = text;
        this.aXYSYCVY = rect;
        this.eLbhX59K = j10;
        this.zDWsfFRp = i10;
        this.ivfTYNl = f10;
    }

    public final Float aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final Rect eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K && this.zDWsfFRp == xbU7b.zDWsfFRp && Intrinsics.areEqual((Object) this.ivfTYNl, (Object) xbU7b.ivfTYNl);
    }

    public final long eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Rect rect = this.aXYSYCVY;
        int iHashCode2 = (((((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31;
        Float f10 = this.ivfTYNl;
        return iHashCode2 + (f10 != null ? f10.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "TextRecognitionResult(text=" + this.eszJ2B0a + ", bounds=" + this.aXYSYCVY + ", analysisDurationMillis=" + this.eLbhX59K + ", sampleCount=" + this.zDWsfFRp + ", averageConfidence=" + this.ivfTYNl + ")";
    }

    public final int zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
