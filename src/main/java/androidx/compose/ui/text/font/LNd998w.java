package androidx.compose.ui.text.font;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements O0DWnU {
    public final int aXYSYCVY;

    public LNd998w(int i10) {
        this.aXYSYCVY = i10;
    }

    @Override // androidx.compose.ui.text.font.O0DWnU
    public ZKBAd aXYSYCVY(ZKBAd zKBAd) {
        int i10 = this.aXYSYCVY;
        return (i10 == 0 || i10 == Integer.MAX_VALUE) ? zKBAd : new ZKBAd(RangesKt.coerceIn(zKBAd.n84TFkA9() + this.aXYSYCVY, 1, 1000));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && this.aXYSYCVY == ((LNd998w) obj).aXYSYCVY;
    }

    public int hashCode() {
        return Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.aXYSYCVY + ')';
    }
}
