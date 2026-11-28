package androidx.compose.ui.semantics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final ClosedFloatingPointRange aXYSYCVY;
    public final int eLbhX59K;
    public final float eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final XbU7b ivfTYNl = new XbU7b(0.0f, RangesKt.rangeTo(0.0f, 0.0f), 0, 4, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a() {
            return XbU7b.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    public XbU7b(float f10, ClosedFloatingPointRange closedFloatingPointRange, int i10) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = closedFloatingPointRange;
        this.eLbhX59K = i10;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final ClosedFloatingPointRange eLbhX59K() {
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
        return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K;
    }

    public int hashCode() {
        return (((Float.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K;
    }

    public String toString() {
        return "ProgressBarRangeInfo(current=" + this.eszJ2B0a + ", range=" + this.aXYSYCVY + ", steps=" + this.eLbhX59K + ')';
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ XbU7b(float f10, ClosedFloatingPointRange closedFloatingPointRange, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, closedFloatingPointRange, (i11 & 4) != 0 ? 0 : i10);
    }
}
