package A2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;

    public MY3jR(String fileName, String filePath, int i10) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.eszJ2B0a = fileName;
        this.aXYSYCVY = filePath;
        this.eLbhX59K = i10;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "MPCFileItem(fileName=" + this.eszJ2B0a + ", filePath=" + this.aXYSYCVY + ", fileSize=" + this.eLbhX59K + ")";
    }
}
