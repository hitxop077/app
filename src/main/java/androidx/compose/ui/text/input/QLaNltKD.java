package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD implements HicDZW {
    public final int aXYSYCVY;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;

    public QLaNltKD(androidx.compose.ui.text.LNd998w lNd998w, int i10) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = i10;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a.qLLw0g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QLaNltKD)) {
            return false;
        }
        QLaNltKD qLaNltKD = (QLaNltKD) obj;
        return Intrinsics.areEqual(eLbhX59K(), qLaNltKD.eLbhX59K()) && this.aXYSYCVY == qLaNltKD.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.HicDZW
    public void eszJ2B0a(Bv3FS bv3FS) {
        if (bv3FS.q1ORKN()) {
            int iOsx7Pl0E = bv3FS.osx7Pl0E();
            bv3FS.uTIfLNK0(bv3FS.osx7Pl0E(), bv3FS.ivfTYNl(), eLbhX59K());
            if (eLbhX59K().length() > 0) {
                bv3FS.uYRSwDm(iOsx7Pl0E, eLbhX59K().length() + iOsx7Pl0E);
            }
        } else {
            int iQLLw0g = bv3FS.qLLw0g();
            bv3FS.uTIfLNK0(bv3FS.qLLw0g(), bv3FS.zPJpxWz(), eLbhX59K());
            if (eLbhX59K().length() > 0) {
                bv3FS.uYRSwDm(iQLLw0g, eLbhX59K().length() + iQLLw0g);
            }
        }
        int iDUI84 = bv3FS.dUI84();
        int i10 = this.aXYSYCVY;
        bv3FS.yxejkub(RangesKt.coerceIn(i10 > 0 ? (iDUI84 + i10) - 1 : (iDUI84 + i10) - eLbhX59K().length(), 0, bv3FS.oZ7qYn()));
    }

    public int hashCode() {
        return (eLbhX59K().hashCode() * 31) + this.aXYSYCVY;
    }

    public String toString() {
        return "SetComposingTextCommand(text='" + eLbhX59K() + "', newCursorPosition=" + this.aXYSYCVY + ')';
    }

    public QLaNltKD(String str, int i10) {
        this(new androidx.compose.ui.text.LNd998w(str, null, null, 6, null), i10);
    }
}
