package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements HicDZW {
    public final int aXYSYCVY;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;

    public MY3jR(androidx.compose.ui.text.LNd998w lNd998w, int i10) {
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
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(eLbhX59K(), mY3jR.eLbhX59K()) && this.aXYSYCVY == mY3jR.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.HicDZW
    public void eszJ2B0a(Bv3FS bv3FS) {
        if (bv3FS.q1ORKN()) {
            bv3FS.uTIfLNK0(bv3FS.osx7Pl0E(), bv3FS.ivfTYNl(), eLbhX59K());
        } else {
            bv3FS.uTIfLNK0(bv3FS.qLLw0g(), bv3FS.zPJpxWz(), eLbhX59K());
        }
        int iDUI84 = bv3FS.dUI84();
        int i10 = this.aXYSYCVY;
        bv3FS.yxejkub(RangesKt.coerceIn(i10 > 0 ? (iDUI84 + i10) - 1 : (iDUI84 + i10) - eLbhX59K().length(), 0, bv3FS.oZ7qYn()));
    }

    public int hashCode() {
        return (eLbhX59K().hashCode() * 31) + this.aXYSYCVY;
    }

    public String toString() {
        return "CommitTextCommand(text='" + eLbhX59K() + "', newCursorPosition=" + this.aXYSYCVY + ')';
    }

    public MY3jR(String str, int i10) {
        this(new androidx.compose.ui.text.LNd998w(str, null, null, 6, null), i10);
    }
}
