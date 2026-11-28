package p537ri;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public Bv3FS(String str, String str2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, bv3FS.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PostpaidBalance(availableLimit=" + this.eszJ2B0a + ", outstandingBalance=" + this.aXYSYCVY + ")";
    }
}
