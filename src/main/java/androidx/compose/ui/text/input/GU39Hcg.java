package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements HicDZW {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public GU39Hcg(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.").toString());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return this.eszJ2B0a == gU39Hcg.eszJ2B0a && this.aXYSYCVY == gU39Hcg.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.HicDZW
    public void eszJ2B0a(Bv3FS bv3FS) {
        int i10 = this.eszJ2B0a;
        int iQLLw0g = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iQLLw0g + 1;
            if (bv3FS.qLLw0g() <= i12) {
                iQLLw0g = bv3FS.qLLw0g();
                break;
            }
            iQLLw0g = JQAVH.aXYSYCVY(bv3FS.eLbhX59K((bv3FS.qLLw0g() - i12) + (-1)), bv3FS.eLbhX59K(bv3FS.qLLw0g() - i12)) ? iQLLw0g + 2 : i12;
        }
        int i13 = this.aXYSYCVY;
        int iOZ7qYn = 0;
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = iOZ7qYn + 1;
            if (bv3FS.zPJpxWz() + i15 >= bv3FS.oZ7qYn()) {
                iOZ7qYn = bv3FS.oZ7qYn() - bv3FS.zPJpxWz();
                break;
            }
            iOZ7qYn = JQAVH.aXYSYCVY(bv3FS.eLbhX59K((bv3FS.zPJpxWz() + i15) + (-1)), bv3FS.eLbhX59K(bv3FS.zPJpxWz() + i15)) ? iOZ7qYn + 2 : i15;
        }
        bv3FS.aXYSYCVY(bv3FS.zPJpxWz(), bv3FS.zPJpxWz() + iOZ7qYn);
        bv3FS.aXYSYCVY(bv3FS.qLLw0g() - iQLLw0g, bv3FS.qLLw0g());
    }

    public int hashCode() {
        return (this.eszJ2B0a * 31) + this.aXYSYCVY;
    }

    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.eszJ2B0a + ", lengthAfterCursor=" + this.aXYSYCVY + ')';
    }
}
