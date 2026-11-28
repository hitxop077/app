package Vf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;

    public MY3jR(String maskedText, int i10, int i11) {
        Intrinsics.checkNotNullParameter(maskedText, "maskedText");
        this.eszJ2B0a = maskedText;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "MaskedIdentifier(maskedText=" + this.eszJ2B0a + ", startIndex=" + this.aXYSYCVY + ", endIndex=" + this.eLbhX59K + ")";
    }
}
