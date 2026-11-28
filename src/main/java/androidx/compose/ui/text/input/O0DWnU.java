package androidx.compose.ui.text.input;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU implements HicDZW {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public O0DWnU(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O0DWnU)) {
            return false;
        }
        O0DWnU o0DWnU = (O0DWnU) obj;
        return this.eszJ2B0a == o0DWnU.eszJ2B0a && this.aXYSYCVY == o0DWnU.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.HicDZW
    public void eszJ2B0a(Bv3FS bv3FS) {
        if (bv3FS.q1ORKN()) {
            bv3FS.eszJ2B0a();
        }
        int iCoerceIn = RangesKt.coerceIn(this.eszJ2B0a, 0, bv3FS.oZ7qYn());
        int iCoerceIn2 = RangesKt.coerceIn(this.aXYSYCVY, 0, bv3FS.oZ7qYn());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                bv3FS.uYRSwDm(iCoerceIn, iCoerceIn2);
            } else {
                bv3FS.uYRSwDm(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public int hashCode() {
        return (this.eszJ2B0a * 31) + this.aXYSYCVY;
    }

    public String toString() {
        return "SetComposingRegionCommand(start=" + this.eszJ2B0a + ", end=" + this.aXYSYCVY + ')';
    }
}
