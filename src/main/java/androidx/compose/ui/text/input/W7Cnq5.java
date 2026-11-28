package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements HicDZW {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public W7Cnq5(int i10, int i11) {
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
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.eszJ2B0a == w7Cnq5.eszJ2B0a && this.aXYSYCVY == w7Cnq5.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.input.HicDZW
    public void eszJ2B0a(Bv3FS bv3FS) {
        int iZPJpxWz = bv3FS.zPJpxWz();
        int i10 = this.aXYSYCVY;
        int iOZ7qYn = iZPJpxWz + i10;
        if (((iZPJpxWz ^ iOZ7qYn) & (i10 ^ iOZ7qYn)) < 0) {
            iOZ7qYn = bv3FS.oZ7qYn();
        }
        bv3FS.aXYSYCVY(bv3FS.zPJpxWz(), Math.min(iOZ7qYn, bv3FS.oZ7qYn()));
        int iQLLw0g = bv3FS.qLLw0g();
        int i11 = this.eszJ2B0a;
        int i12 = iQLLw0g - i11;
        if (((iQLLw0g ^ i12) & (i11 ^ iQLLw0g)) < 0) {
            i12 = 0;
        }
        bv3FS.aXYSYCVY(Math.max(0, i12), bv3FS.qLLw0g());
    }

    public int hashCode() {
        return (this.eszJ2B0a * 31) + this.aXYSYCVY;
    }

    public String toString() {
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.eszJ2B0a + ", lengthAfterCursor=" + this.aXYSYCVY + ')';
    }
}
