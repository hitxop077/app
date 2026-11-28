package androidx.compose.ui.text.input;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN implements HicDZW {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public YcaGN(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YcaGN)) {
            return false;
        }
        YcaGN ycaGN = (YcaGN) obj;
        return this.eszJ2B0a == ycaGN.eszJ2B0a && this.aXYSYCVY == ycaGN.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.HicDZW
    public void eszJ2B0a(Bv3FS bv3FS) {
        int iCoerceIn = RangesKt.coerceIn(this.eszJ2B0a, 0, bv3FS.oZ7qYn());
        int iCoerceIn2 = RangesKt.coerceIn(this.aXYSYCVY, 0, bv3FS.oZ7qYn());
        if (iCoerceIn < iCoerceIn2) {
            bv3FS.mTWLV(iCoerceIn, iCoerceIn2);
        } else {
            bv3FS.mTWLV(iCoerceIn2, iCoerceIn);
        }
    }

    public int hashCode() {
        return (this.eszJ2B0a * 31) + this.aXYSYCVY;
    }

    public String toString() {
        return "SetSelectionCommand(start=" + this.eszJ2B0a + ", end=" + this.aXYSYCVY + ')';
    }
}
